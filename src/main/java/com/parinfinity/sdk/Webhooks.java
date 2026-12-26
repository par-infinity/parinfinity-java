package com.parinfinity.sdk;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/** Handwritten; not changed by regenerating. */
public final class Webhooks {
  private Webhooks() {}

  /** {@link #verify(String, Map, byte[], long)} with a tolerance of 5 minutes. */
  public static boolean verify(String secret, Map<String, String> headers, byte[] rawBody) {
    return verify(secret, headers, rawBody, 300);
  }

  /**
   * True when a webhook request really comes from PAR Infinity and is at most {@code tolerance} seconds old. {@code
   * rawBody} is the body as received, before parsing JSON. Events can arrive more than once: ignore an event_id you
   * already processed.
   */
  public static boolean verify(String secret, Map<String, String> headers, byte[] rawBody, long tolerance) {
    if (secret == null || secret.isEmpty()) {
      throw new IllegalArgumentException("secret is required");
    }
    String timestamp = "";
    String signature = "";
    for (Map.Entry<String, String> h : headers.entrySet()) {
      if ("X-Webhook-Timestamp".equalsIgnoreCase(h.getKey()) && h.getValue() != null) timestamp = h.getValue();
      if ("X-Webhook-Signature".equalsIgnoreCase(h.getKey()) && h.getValue() != null) signature = h.getValue();
    }
    if (!timestamp.matches("[0-9]{1,12}")
        || Math.abs(System.currentTimeMillis() / 1000 - Long.parseLong(timestamp)) > tolerance) {
      return false;
    }
    byte[] prefix = (timestamp + ".").getBytes(StandardCharsets.UTF_8);
    byte[] signed = new byte[prefix.length + rawBody.length];
    System.arraycopy(prefix, 0, signed, 0, prefix.length);
    System.arraycopy(rawBody, 0, signed, prefix.length, rawBody.length);
    return same("sha256=" + hmac(secret, signed), signature);
  }

  static boolean same(String a, String b) {
    return MessageDigest.isEqual(a.getBytes(StandardCharsets.UTF_8), b.getBytes(StandardCharsets.UTF_8));
  }

  static String hmac(String key, byte[] content) {
    try {
      Mac mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
      StringBuilder hex = new StringBuilder();
      for (byte b : mac.doFinal(content)) hex.append(String.format("%02x", b));
      return hex.toString();
    } catch (java.security.GeneralSecurityException e) {
      throw new IllegalStateException(e);
    }
  }
}
