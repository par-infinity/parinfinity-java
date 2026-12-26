package com.parinfinity.sdk;

/** X-Signature-SHA256 does not match the response. */
public class InvalidSignatureException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public InvalidSignatureException(String message, Throwable cause) {
    super(message, cause);
  }
}
