package com.hilton.reporting.exceptions;

/**
 * @author 2814408
 */
public class HotelServiceException extends ServiceException {

	private static final long serialVersionUID = 1229684687183452584L;

	private static final String SERVICE_NAME = "HotelService";

    public HotelServiceException(String message, String endpoint,
                               String correlationId, ErrorCode errorCode,
                               Throwable cause) {
        super(message, SERVICE_NAME, endpoint, correlationId, errorCode, cause);
    }

    // Convenience constructors
    public static HotelServiceException serviceUnavailable(String endpoint,
                                                         String correlationId,
                                                         Throwable cause) {
        return new HotelServiceException(
            "Hotel service is currently unavailable",
            endpoint,
            correlationId,
            ErrorCode.SERVICE_UNAVAILABLE,
            cause
        );
    }

    public static HotelServiceException resourceNotFound(String resourceId,
                                                       String endpoint,
                                                       String correlationId) {
        return new HotelServiceException(
            String.format("Hotel resource not found: %s", resourceId),
            endpoint,
            correlationId,
            ErrorCode.RESOURCE_NOT_FOUND,
            null
        );
    }
}
