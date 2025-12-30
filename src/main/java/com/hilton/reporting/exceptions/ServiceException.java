package com.hilton.reporting.exceptions;

import lombok.Getter;

@Getter
public abstract class ServiceException extends RuntimeException {

	private static final long serialVersionUID = 3868447348500236442L;

	private final String serviceName;
    private final String endpoint;
    private final String correlationId;
    private final ErrorCode errorCode;

    protected ServiceException(String message, String serviceName,
                             String endpoint, String correlationId,
                             ErrorCode errorCode, Throwable cause) {
        super(message, cause);
        this.serviceName = serviceName;
        this.endpoint = endpoint;
        this.correlationId = correlationId;
        this.errorCode = errorCode;
    }

    // Enum for standard error codes
    public enum ErrorCode {
        SERVICE_UNAVAILABLE("SVC-001"),
        INVALID_RESPONSE("SVC-002"),
        TIMEOUT("SVC-003"),
        AUTHENTICATION_FAILED("SVC-004"),
        AUTHORIZATION_FAILED("SVC-005"),
        VALIDATION_FAILED("SVC-006"),
        RESOURCE_NOT_FOUND("SVC-007"),
        INTERNAL_ERROR("SVC-008");

        @Getter
        private final String code;

        ErrorCode(String code) {
            this.code = code;
        }
    }
}
