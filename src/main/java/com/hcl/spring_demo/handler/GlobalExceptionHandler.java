
package com.hcl.spring_demo.handler;

import com.hcl.spring_demo.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;

import java.time.LocalDateTime;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

 private static final Logger logger =
         LoggerFactory.getLogger(GlobalExceptionHandler.class);

 @ExceptionHandler(ProductNotFoundException.class)
 public ResponseEntity<ApiErrorResponse> notFound(
         ProductNotFoundException ex,
         HttpServletRequest req) {

  return build(HttpStatus.NOT_FOUND,
          ex.getMessage(), req, null);
 }

 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<ApiErrorResponse> invalidBody(
         MethodArgumentNotValidException ex,
         HttpServletRequest req) {

  Map<String, String> errors = new LinkedHashMap<>();

  ex.getBindingResult().getFieldErrors().forEach(
          error -> errors.putIfAbsent(
                  error.getField(),
                  error.getDefaultMessage()
          )
  );

  return build(HttpStatus.BAD_REQUEST,
          "Request validation failed", req, errors);
 }

 @ExceptionHandler(ConstraintViolationException.class)
 public ResponseEntity<ApiErrorResponse> invalidParameter(
         ConstraintViolationException ex,
         HttpServletRequest req) {

  return build(HttpStatus.BAD_REQUEST,
          ex.getMessage(), req, null);
 }

 @ExceptionHandler({
         FakeStoreServiceException.class,
         RestClientException.class
 })
 public ResponseEntity<ApiErrorResponse> upstream(
         RuntimeException ex,
         HttpServletRequest req) {

  logger.error("FakeStore API error", ex);

  return build(HttpStatus.BAD_GATEWAY,
          "FakeStore API is currently unavailable", req, null);
 }

 @ExceptionHandler(IllegalArgumentException.class)
 public ResponseEntity<ApiErrorResponse> badArgument(
         IllegalArgumentException ex,
         HttpServletRequest req) {

  return build(HttpStatus.BAD_REQUEST,
          ex.getMessage(), req, null);
 }

 @ExceptionHandler(Exception.class)
 public ResponseEntity<ApiErrorResponse> unexpected(
         Exception ex,
         HttpServletRequest req) {

  logger.error("Unexpected error at {}",
          req.getRequestURI(), ex);

  return build(HttpStatus.INTERNAL_SERVER_ERROR,
          "An unexpected server error occurred", req, null);
 }

 private ResponseEntity<ApiErrorResponse> build(
         HttpStatus status,
         String message,
         HttpServletRequest req,
         Map<String, String> errors) {

  ApiErrorResponse response = new ApiErrorResponse(
          LocalDateTime.now(),
          status.value(),
          status.getReasonPhrase(),
          message,
          req.getRequestURI(),
          errors
  );

  return ResponseEntity.status(status).body(response);
 }
}
