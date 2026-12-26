package com.parinfinity.sdk;

/** The connection broke or timed out after the request was sent: the API may have processed it. Check before repeating a send, a call or an order, or you can be charged twice. */
public class ResultUnknownException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public ResultUnknownException(String message, Throwable cause) {
    super(message, cause);
  }
}
