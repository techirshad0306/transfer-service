package com.sbi.sbibank.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<?> handleNotFound(
            AccountNotFoundException ex) {

        return ResponseEntity.status(
                        HttpStatus.NOT_FOUND)
                .body(Map.of("error",
                        ex.getMessage()));
    }
    @ExceptionHandler(
            InsufficientFundsException.class)
    public ResponseEntity<?> handleFunds(
            InsufficientFundsException ex) {

        return ResponseEntity.status(
                        HttpStatus.UNPROCESSABLE_ENTITY)
                .body(Map.of("error",
                        "INSUFFICIENT_FUNDS"));
    }

    @ExceptionHandler(
            IllegalArgumentException.class)
    public ResponseEntity<?> handleBadRequest(
            IllegalArgumentException ex) {

        return ResponseEntity.badRequest()
                .body(Map.of("error bad request",
                        ex.getMessage()));
    }
}
