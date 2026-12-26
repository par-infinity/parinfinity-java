package com.parinfinity.sdk;

/** The API could not be reached. The request was not sent, so it is safe to try again. */
public class ConnectionFailedException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public ConnectionFailedException(String message, Throwable cause) {
    super(message, cause);
  }
}
