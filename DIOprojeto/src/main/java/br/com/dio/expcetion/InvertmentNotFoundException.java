package br.com.dio.expcetion;

public class InvertmentNotFoundException extends RuntimeException {
  public InvertmentNotFoundException(String message) {
    super(message);
  }
}
