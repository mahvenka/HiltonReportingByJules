package com.hilton.reporting.dto;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 2814408
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Standard Error Response")
public class ErrorDetailResponse {

	private String correlationId;

	@Schema(description = "Timestamp of the error", example = "2025-12-25T10:00:00Z")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

	private String service;

	@Schema(description = "HTTP status code", example = "404")
	private int status; // Make sure this field name matches

	@Schema(description = "Error type", example = "Not Found")
	private String error;

    private String endpoint;
    private String errorCode;

	@Schema(description = "Error message", example = "Resource not found")
	private String message;

	@Schema(description = "Request path", example = "/api/v1/resources/123")
	private String path;

	private Map<String, String> details;

    public ErrorDetailResponse(String correlationId, LocalDateTime timestamp, int status, String error, String message, String path) {
        this.correlationId = correlationId;
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }
}
