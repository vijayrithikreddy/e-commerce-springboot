package com.example.ecommerce.exception;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus
public class GlobalExceptionHandler {
  @ExceptionHandler(ProductExistsException.class)
    public ResponseEntity<String> handleProductExistsException(ProductExistsException ex){
      return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
  }
  @ExceptionHandler(ProductNotFoundException.class)
  public ResponseEntity<String> handleProductNotFoundException(ProductNotFoundException ex){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
  }
  @ExceptionHandler(InvalidCredentialsException.class)
  public ResponseEntity<String> handleInvalidCrendetialsException(InvalidCredentialsException ex){
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ex.getMessage());
  }
  @ExceptionHandler(BadRequestException.class)
  public ResponseEntity<String> handleBadRequestException(BadRequestException ex){
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
  }
  @ExceptionHandler(Exception.class)
  public ResponseEntity<String> handleException(Exception ex){
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
  }
  @ExceptionHandler(OrderAlreadyExistsException.class)
  public ResponseEntity<?> handleOrderAlreadyExistsException(OrderAlreadyExistsException ex) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
  }
  @ExceptionHandler(OrderNotFoundException.class)
  public ResponseEntity<?> handleOrderNotFoundException(OrderNotFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
  }
  @ExceptionHandler(PaymentAlreadyExistsException.class)
  public ResponseEntity<?> handlePaymentAlreadyExistsException(PaymentAlreadyExistsException ex) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
  }
  @ExceptionHandler(PaymentNotFoundException.class)
  public ResponseEntity<?> handlePaymentNotFoundException(PaymentNotFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
  }

}
