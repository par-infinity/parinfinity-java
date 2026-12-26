package com.parinfinity.sdk;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.Authenticator;
import java.net.ConnectException;
import java.net.CookieHandler;
import java.net.ProxySelector;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpConnectTimeoutException;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Flow;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLParameters;

/** Adds the timeout, 429 retries, signature checks and "not found" errors to every generated method. */
class Transport extends HttpClient {
  /** GET paths for one item. The API answers an unknown ID with 200 and empty data. */
  private static final Pattern SINGLE_ITEM = Pattern.compile(
      ".*/(?:kyc/(?!types/|documents/)[^/]+"
          + "|inbound/(?:countries|destinations|packages|orders|numbers|trunks)/[^/]+"
          + "|whatsapp/(?:business|number|template|interactive)/[^/]+)/");

  private final HttpClient http;
  private final String key;
  private final Client.Options options;

  Transport(HttpClient http, String key, Client.Options options) {
    this.http = http;
    this.key = key;
    this.options = options;
  }

  @Override
  public <T> HttpResponse<T> send(HttpRequest original, HttpResponse.BodyHandler<T> handler) throws IOException, InterruptedException {
    HttpRequest request = repeatable(original);
    for (int attempt = 0; ; attempt++) {
      HttpResponse<byte[]> response = once(request);
      byte[] content = response.body();
      // The API sends 429 before it processes anything, so a retry never repeats a send.
      if (response.statusCode() == 429 && attempt < options.maxRetries) {
        String reset = response.headers().firstValue("X-RateLimit-Reset").orElse("");
        long wait = reset.matches("[1-9][0-9]{0,8}") ? Long.parseLong(reset) : 1L << Math.min(attempt, 10);
        if (Duration.ofSeconds(wait).compareTo(options.maxWait) <= 0) {
          Thread.sleep(wait * 1000);
          continue;
        }
      }
      // Not every answer is signed: refused keys and streamed recordings are not.
      Optional<String> signature = response.headers().firstValue("X-Signature-SHA256");
      if (signature.isPresent() && !Webhooks.same(Webhooks.hmac(key, content), signature.get().trim().toLowerCase())) {
        throw new InvalidSignatureException("The response signature is wrong: the response was changed on the way.", null);
      }
      int status = response.statusCode();
      if (status == 200 && "GET".equals(request.method()) && isEmptyItem(request.uri(), content)) {
        status = 404;
        content = "{\"error\":{\"code\":404,\"message\":\"Not Found\",\"reason\":\"No item has this ID\"}}".getBytes(StandardCharsets.UTF_8);
      }
      return new Answer<>(response, status, convert(handler, response, status, content));
    }
  }

  /** The time limit covers the whole answer: HttpRequest.timeout ends when the headers arrive. */
  private HttpResponse<byte[]> once(HttpRequest request) throws InterruptedException {
    CompletableFuture<HttpResponse<byte[]>> answer = http.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray());
    try {
      return answer.get(options.timeout.toMillis(), TimeUnit.MILLISECONDS);
    } catch (TimeoutException e) {
      answer.cancel(true);
      throw new ResultUnknownException("No answer from the API in time; the request may have been processed.", e);
    } catch (InterruptedException e) {
      answer.cancel(true);
      throw e;
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof ConnectException || cause instanceof HttpConnectTimeoutException || cause instanceof SSLHandshakeException) {
        throw new ConnectionFailedException("Could not connect to the API", cause);
      }
      throw new ResultUnknownException("No complete answer from the API; the request may have been processed.", cause);
    }
  }

  /** Uploads come as a stream that can be read only once: read it now, so that a retry sends the whole file. */
  private static HttpRequest repeatable(HttpRequest request) {
    HttpRequest.BodyPublisher body = request.bodyPublisher().isPresent()
        ? HttpRequest.BodyPublishers.ofByteArray(read(request.bodyPublisher().get()))
        : HttpRequest.BodyPublishers.noBody();
    HttpRequest.Builder copy = HttpRequest.newBuilder(request.uri()).method(request.method(), body);
    request.headers().map().forEach((name, values) -> values.forEach(v -> copy.header(name, v)));
    return copy.build();
  }

  private static byte[] read(HttpRequest.BodyPublisher publisher) {
    CompletableFuture<byte[]> done = new CompletableFuture<>();
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    publisher.subscribe(new Flow.Subscriber<>() {
      @Override
      public void onSubscribe(Flow.Subscription s) {
        s.request(Long.MAX_VALUE);
      }

      @Override
      public void onNext(ByteBuffer b) {
        byte[] part = new byte[b.remaining()];
        b.get(part);
        out.write(part, 0, part.length);
      }

      @Override
      public void onError(Throwable t) {
        done.completeExceptionally(t);
      }

      @Override
      public void onComplete() {
        done.complete(out.toByteArray());
      }
    });
    return done.join();
  }

  private static boolean isEmptyItem(URI uri, byte[] content) {
    if (!SINGLE_ITEM.matcher(uri.getPath()).matches()) {
      return false;
    }
    try {
      JsonNode data = new ObjectMapper().readTree(content).get("data");
      return data != null && (data.isNull() || (data.isContainerNode() && data.isEmpty()));
    } catch (IOException e) {
      return false;
    }
  }

  private static <T> T convert(HttpResponse.BodyHandler<T> handler, HttpResponse<?> response, int status, byte[] content) {
    HttpResponse.BodySubscriber<T> subscriber = handler.apply(new HttpResponse.ResponseInfo() {
      @Override
      public int statusCode() {
        return status;
      }

      @Override
      public HttpHeaders headers() {
        return response.headers();
      }

      @Override
      public HttpClient.Version version() {
        return response.version();
      }
    });
    subscriber.onSubscribe(new Flow.Subscription() {
      @Override
      public void request(long n) {}

      @Override
      public void cancel() {}
    });
    subscriber.onNext(List.of(ByteBuffer.wrap(content)));
    subscriber.onComplete();
    return subscriber.getBody().toCompletableFuture().join();
  }

  @Override
  public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest request, HttpResponse.BodyHandler<T> handler) {
    return CompletableFuture.supplyAsync(() -> {
      try {
        return send(request, handler);
      } catch (IOException | InterruptedException e) {
        throw new CompletionException(e);
      }
    });
  }

  @Override
  public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest request, HttpResponse.BodyHandler<T> handler, HttpResponse.PushPromiseHandler<T> push) {
    return sendAsync(request, handler);
  }

  @Override
  public Optional<CookieHandler> cookieHandler() {
    return http.cookieHandler();
  }

  @Override
  public Optional<Duration> connectTimeout() {
    return http.connectTimeout();
  }

  @Override
  public Redirect followRedirects() {
    return http.followRedirects();
  }

  @Override
  public Optional<ProxySelector> proxy() {
    return http.proxy();
  }

  @Override
  public SSLContext sslContext() {
    return http.sslContext();
  }

  @Override
  public SSLParameters sslParameters() {
    return http.sslParameters();
  }

  @Override
  public Optional<Authenticator> authenticator() {
    return http.authenticator();
  }

  @Override
  public Version version() {
    return http.version();
  }

  @Override
  public Optional<Executor> executor() {
    return http.executor();
  }

  private static class Answer<T> implements HttpResponse<T> {
    private final HttpResponse<?> original;
    private final int status;
    private final T body;

    Answer(HttpResponse<?> original, int status, T body) {
      this.original = original;
      this.status = status;
      this.body = body;
    }

    @Override
    public int statusCode() {
      return status;
    }

    @Override
    public HttpRequest request() {
      return original.request();
    }

    @Override
    public Optional<HttpResponse<T>> previousResponse() {
      return Optional.empty();
    }

    @Override
    public HttpHeaders headers() {
      return original.headers();
    }

    @Override
    public T body() {
      return body;
    }

    @Override
    public Optional<javax.net.ssl.SSLSession> sslSession() {
      return original.sslSession();
    }

    @Override
    public URI uri() {
      return original.uri();
    }

    @Override
    public HttpClient.Version version() {
      return original.version();
    }
  }
}
