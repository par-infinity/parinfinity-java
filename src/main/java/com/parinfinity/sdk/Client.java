package com.parinfinity.sdk;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.api.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.SmsSend;
import com.parinfinity.model.SmsSendResponse;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.List;

/**
 * All API areas with one API key (portal: System &gt; API Keys). Handwritten; not changed by regenerating.
 *
 * <pre>{@code
 * Client client = new Client(System.getenv("PARINFINITY_API_KEY"));
 * client.sendSms("12025550123", "Hello", "my-sms-account");
 * }</pre>
 */
public class Client {
  public static final String DEFAULT_HOST = "https://api.par-infinity.com/api/v1";

  public final SmsApi sms;
  public final AccountApi account;
  public final NumbersApi numbers;
  public final VoiceApi voice;
  public final EmailApi email;
  public final WhatsAppApi whatsapp;
  public final RcsApi rcs;
  public final MediaApi media;
  public final FlowApi flow;
  public final AiApi ai;

  public Client(String apiKey) {
    this(apiKey, new Options());
  }

  public Client(String apiKey, Options options) {
    String key = apiKey == null ? "" : apiKey.trim();
    if (key.isEmpty()) {
      throw new IllegalArgumentException("apiKey is required");
    }
    URI uri = URI.create(options.host);
    if (!"https".equals(uri.getScheme()) && !List.of("localhost", "127.0.0.1", "[::1]").contains(String.valueOf(uri.getHost()))) {
      throw new IllegalArgumentException("host must start with https://, or the API key would be sent unencrypted");
    }
    HttpClient http = HttpClient.newBuilder().connectTimeout(options.timeout).followRedirects(HttpClient.Redirect.NEVER).build();
    HttpClient safe = new Transport(http, key, options);
    ApiClient api = new ApiClient() {
      @Override
      public HttpClient getHttpClient() {
        return safe;
      }
    };
    api.updateBaseUri(options.host.replaceAll("/+$", ""));
    api.setRequestInterceptor(r -> r.setHeader("Authorization", key).setHeader("User-Agent", "parinfinity-java/0.2.1"));
    sms = new SmsApi(api);
    account = new AccountApi(api);
    numbers = new NumbersApi(api);
    voice = new VoiceApi(api);
    email = new EmailApi(api);
    whatsapp = new WhatsAppApi(api);
    rcs = new RcsApi(api);
    media = new MediaApi(api);
    flow = new FlowApi(api);
    ai = new AiApi(api);
  }

  /** Send one SMS from the sender ID saved in the portal. {@code bindName} is your SMS account. */
  public SmsSendResponse sendSms(String to, String message, String bindName) throws ApiException {
    return sms.sendSMS(new SmsSend().to(to).message(message).bindName(bindName));
  }

  /** Balance, overdraft and currency of the account. */
  public Balance balance() throws ApiException {
    return account.clientBalance();
  }

  /** Why the API refused the request, or null. The HTTP status is {@code e.getCode()}; 404: no item has this ID. */
  public static String reason(ApiException e) {
    try {
      JsonNode error = new ObjectMapper().readTree(String.valueOf(e.getResponseBody())).path("error");
      JsonNode reason = error.has("reason") ? error.get("reason") : error.path("message"); // AI errors have only a message
      return reason.isTextual() ? reason.asText() : null;
    } catch (IOException notJson) {
      return null;
    }
  }

  /** Settings of a {@link Client}. */
  public static class Options {
    String host = DEFAULT_HOST;
    Duration timeout = Duration.ofSeconds(30);
    int maxRetries = 3;
    Duration maxWait = Duration.ofSeconds(60);

    public Options host(String host) {
      this.host = host;
      return this;
    }

    /** Per request. Default 30 seconds. */
    public Options timeout(Duration timeout) {
      this.timeout = timeout;
      return this;
    }

    /** Retries after 429 only. Default 3. */
    public Options maxRetries(int maxRetries) {
      this.maxRetries = maxRetries;
      return this;
    }

    /** Longest wait for the rate limit; a longer one is raised as the 429. Default 60 seconds. */
    public Options maxWait(Duration maxWait) {
      this.maxWait = maxWait;
      return this;
    }
  }
}
