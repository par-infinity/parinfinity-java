package com.parinfinity.sdk;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.model.*;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.Duration;
import java.util.*;
import java.util.stream.Stream;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

class ClientTest {
  static final String API = System.getenv().getOrDefault("FAKE_API", "http://127.0.0.1:8099");
  static final String RUN = "java" + System.nanoTime();
  static final ObjectMapper JSON = ApiClient.createDefaultObjectMapper();

  static Client.Options at(String scenario) { return new Client.Options().host(API + "/" + RUN + "/" + scenario + "/api/v1"); }
  static Client make(String scenario) { return new Client("test-key", at(scenario)); }
  static JsonNode get(String path) throws Exception { return JSON.readTree(new URL(API + path)); }
  static JsonNode calls(String scenario) throws Exception { return get("/" + RUN + "/" + scenario + "/_calls"); }
  static SmsSendResponse send(Client c) throws ApiException { return c.sendSms("12025550123", "Hi", "b"); }
  static ApiException refused(int code, org.junit.jupiter.api.function.Executable f) {
    ApiException e = assertThrows(ApiException.class, f); assertEquals(code, e.getCode()); return e;
  }
  static File file() throws Exception { File f = File.createTempFile("sdk", ".mp3"); f.deleteOnExit(); Files.writeString(f.toPath(), "file-content"); return f; }

  @Test void sendThenADeadReusedConnection() throws Exception {
    Client c = make("reused-drop");
    assertEquals("acba1293an", send(c).getOriginationMessageId());
    assertThrows(ResultUnknownException.class, () -> send(c));
    JsonNode got = calls("reused-drop"); assertEquals(2, got.size());
    assertEquals("POST /api/v1/sms/send/ test-key parinfinity-java/0.2.0", String.join(" ", got.at("/0/method").asText(), got.at("/0/path").asText(), got.at("/0/auth").asText(), got.at("/0/agent").asText()));
    assertEquals(JSON.readTree("{\"to\":\"12025550123\",\"message\":\"Hi\",\"bind_name\":\"b\"}"), JSON.readTree(got.at("/0/body").asText()));
  }

  static String low(String s) { return s.toLowerCase().replaceAll("[_-]", ""); }

  @TestFactory Stream<DynamicTest> everyEndpoint() throws Exception {
    Client c = make("ok");
    Object[] areas = {c.sms, c.account, c.numbers, c.voice, c.email, c.whatsapp, c.rcs, c.media, c.flow, c.ai};
    List<DynamicTest> tests = new ArrayList<>();
    for (JsonNode op : get("/_ops")) tests.add(DynamicTest.dynamicTest(op.get("id").asText(), () -> {
      for (Object area : areas) for (Method m : area.getClass().getMethods()) {
        List<Class<?>> types = Arrays.asList(m.getParameterTypes());
        if (!low(m.getName()).equals(low(op.get("id").asText())) || (!types.isEmpty() && types.get(types.size() - 1) == Map.class && !(op.at("/schema").asText().equals("ExecuteFlowRequest") && types.size() == 2))) continue;
        Deque<Object> given = new ArrayDeque<>();
        for (JsonNode p : op.get("params")) given.add(p.get("value").asText());
        if (op.get("form").isArray()) for (JsonNode f : op.get("form")) given.add(f.get("file").asBoolean() ? file() : f.get("value"));
        if (!op.get("body").isNull()) given.add(op.get("body"));
        Object[] args = new Object[types.size()];
        for (int i = 0; i < args.length && !given.isEmpty(); i++) {
          Object v = given.poll();
          if (op.get("id").asText().equals("voiceReports")) { args[i] = null; continue; }
          args[i] = v instanceof JsonNode ? JSON.treeToValue((JsonNode) v, types.get(i)) : v;
        }
        if (op.get("id").asText().equals("voiceReports")) {
          for (int i = 0, n = 0; i < args.length; i++) if (types.get(i) == String.class && n < 2) args[i] = op.at("/params/" + n++ + "/value").asText();
        }
        try { assertNotNull(m.invoke(area, args)); } catch (InvocationTargetException e) { throw e.getCause(); }
        return;
      }
      fail("no SDK method");
    }));
    assertEquals(61, tests.size());
    return tests.stream();
  }

  @Test void rateLimit() throws Exception {
    send(make("limited")); assertEquals(2, calls("limited").size());
    refused(429, () -> send(new Client("test-key", at("limited-always").maxRetries(1)))); assertEquals(2, calls("limited-always").size());
    refused(429, () -> send(make("limited-long"))); assertEquals(1, calls("limited-long").size());
    new Client("test-key", new Client.Options().host(API + "/" + RUN + "u/limited/api/v1")).ai.createTranscription(file(), "your-model", "order-1042-summary", null, null);
  }

  static OpenAIChatRequest chat(Object content) {
    return new OpenAIChatRequest().model("m").addMessagesItem(new ChatMessage().role(ChatMessage.RoleEnum.USER).content(content));
  }

  @Test void chatTextImagesAndErrors() throws Exception {
    Client c = make("chat");
    c.ai.createOpenAIChatCompletion(chat("Hello"), null);
    c.ai.createOpenAIChatCompletion(chat(List.of(new ChatContentPart().type(ChatContentPart.TypeEnum.TEXT).text("What is this?"),
        new ChatContentPart().type(ChatContentPart.TypeEnum.IMAGE_URL).imageUrl(new ChatContentPartImageUrl().url("https://example.com/a.png")))), null);
    JsonNode got = calls("chat");
    assertEquals("Hello", JSON.readTree(got.at("/0/body").asText()).at("/messages/0/content").asText());
    assertEquals(JSON.readTree("[{\"type\": \"text\", \"text\": \"What is this?\"}, {\"type\": \"image_url\", \"image_url\": {\"url\": \"https://example.com/a.png\"}}]"),
        JSON.readTree(got.at("/1/body").asText()).at("/messages/0/content"));
    assertEquals("This model does not exist", Client.reason(refused(404, () -> make("ai-error").ai.createOpenAIChatCompletion(chat("Hello"), null))));
    // The README says that these do not work. When this fails, they do: change the README.
    assertThrows(ApiException.class, () -> make("stream").ai.createOpenAIChatCompletion(chat("Hello").stream(true), null));
    ChatCompletionRequest own = new ChatCompletionRequest().model("m").stream(true).messages(chat("Hello").getMessages());
    assertThrows(ApiException.class, () -> make("stream").ai.createChatCompletion(own, null));
    assertThrows(ApiException.class, () -> make("text").ai.createOpenAITranscription(file(), "m", null, null, null, null, "text"));
  }

  @Test void neverRepeatsASend() throws Exception {
    for (String s : List.of("slow", "drop")) {
      assertThrows(ResultUnknownException.class, () -> send(new Client("test-key", at(s).timeout(Duration.ofMillis(700))))); assertEquals(1, calls(s).size(), s);
    }
    refused(500, () -> send(make("e500"))); assertEquals(1, calls("e500").size());
  }

  @Test void errors() throws Exception {
    ApiException e = refused(401, () -> make("e401").balance());
    assertEquals("Invalid token", Client.reason(e)); assertFalse(e.toString().contains("test-key"));
    assertThrows(InvalidSignatureException.class, () -> make("bad-signature").balance());
    refused(302, () -> make("redirect").balance()); assertEquals(0, calls("stolen").size());
    assertThrows(ConnectionFailedException.class, () -> new Client("k", new Client.Options().host("http://127.0.0.1:1")).balance());
    assertThrows(IllegalArgumentException.class, () -> new Client(" "));
    assertThrows(IllegalArgumentException.class, () -> new Client("k", new Client.Options().host("http://api.par-infinity.com/api/v1")));
  }

  @Test void notFound() throws Exception {
    Client c = make("empty");
    refused(404, () -> c.numbers.inboundOrder("x")); refused(404, () -> c.whatsapp.whatsappTemplate("x"));
    assertTrue(c.numbers.inboundOrders(null, null).getData().isEmpty()); assertTrue(c.account.kycTypes().getData().isEmpty());
  }

  @Test void trunkUpdateSendsOnlyWhatWasSet() throws Exception {
    Client c = make("update");
    c.numbers.inboundTrunkUpdate("t", new UpdateInboundTrunkRequest().label("New"));
    c.numbers.inboundTrunkUpdate("t", new UpdateInboundTrunkRequest().strip(0).prefix(""));
    assertEquals(JSON.readTree("{\"label\":\"New\"}"), JSON.readTree(calls("update").at("/0/body").asText()));
    assertEquals(JSON.readTree("{\"strip\":0,\"prefix\":\"\"}"), JSON.readTree(calls("update").at("/1/body").asText()));
  }

  @Test void recording() throws Exception {
    assertArrayEquals(new byte[] {73, 68, 51, 0, -1, 13, 10}, Files.readAllBytes(make("recording").voice.getCallRecording("call-123", null).toPath()));
  }

  @Test void webhook() {
    byte[] body = "{\"event_id\":\"1\"}".getBytes(StandardCharsets.UTF_8); long now = System.currentTimeMillis() / 1000;
    assertTrue(Webhooks.verify("s", signed(now, body), body));
    assertFalse(Webhooks.verify("x", signed(now, body), body)); assertFalse(Webhooks.verify("s", signed(now, body), "{}".getBytes()));
    assertFalse(Webhooks.verify("s", signed(now - 400, body), body)); assertFalse(Webhooks.verify("s", Map.of(), body));
  }
  static Map<String, String> signed(long ts, byte[] body) {
    return Map.of("x-webhook-timestamp", "" + ts, "X-Webhook-Signature", "sha256=" + Webhooks.hmac("s", (ts + "." + new String(body)).getBytes()));
  }
}
