package com.scotiabank.bcs.currencycatalog.exception;

import com.scotiabank.bcs.currencycatalog.dto.ErrorResponse;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;

/**
 * Manejador global de excepciones.
 * Produce respuestas con el esquema empty_data_response del contrato OpenAPI.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // --------------------------------------------------------------- 400

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex) {
        log.warn("Constraint violation: {}", ex.getMessage());
        return buildError(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", ex.getMessage(), "ERROR");
    }

    @ExceptionHandler({
            MissingServletRequestParameterException.class,
            MethodArgumentTypeMismatchException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<ErrorResponse> handleBadRequest(Exception ex) {
        log.warn("Bad request: {}", ex.getMessage());
        return buildError(HttpStatus.BAD_REQUEST, "BAD_REQUEST", ex.getMessage(), "ERROR");
    }

    // --------------------------------------------------------------- 500

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        log.error("Unexpected error", ex);
        return buildError(HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_SERVER_ERROR", "Error interno del servidor", "FATAL");
    }

    // --------------------------------------------------------------- helpers

    private ResponseEntity<ErrorResponse> buildError(HttpStatus status,
                                                      String code,
                                                      String message,
                                                      String severity) {
        ErrorResponse body = ErrorResponse.builder()
                .notifications(List.of(ErrorResponse.Notification.of(code, message, severity)))
                .build();
        return ResponseEntity.status(status).body(body);
    }
}
