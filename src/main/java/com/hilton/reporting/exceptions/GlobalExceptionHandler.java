package com.hilton.reporting.exceptions;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import com.hilton.reporting.dto.ErrorDetailResponse;
import com.hilton.reporting.util.CorrelationIdHolder;
import lombok.extern.slf4j.Slf4j;

/**
 * @author 2814408
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetailResponse> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {
	log.error("Resource not found: {}", ex.getMessage());
	ErrorDetailResponse errorResponse = new ErrorDetailResponse(
                CorrelationIdHolder.getCorrelationId().toString(),
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Not Found",
                ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

}
