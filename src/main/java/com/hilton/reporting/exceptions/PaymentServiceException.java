package com.hilton.reporting.exceptions;

/**
 * @author 2814408
 */
public class PaymentServiceException extends ServiceException {

    private static final String SERVICE_NAME = "PaymentService";

    public PaymentServiceException(String message, String endpoint,
                                 String correlationId, ErrorCode errorCode,
                                 Throwable cause) {
        super(message, SERVICE_NAME, endpoint, correlationId, errorCode, cause);
    }

    // Convenience constructors
    public static PaymentServiceException serviceUnavailable(String endpoint,
                                                           String correlationId,
                                                           Throwable cause) {
        return new PaymentServiceException(
            "Payment service is currently unavailable",
            endpoint,
            correlationId,
            ErrorCode.SERVICE_UNAVAILABLE,
            cause
        );
    }

    public static PaymentServiceException invalidPayment(String paymentId,
                                                       String endpoint,
                                                       String correlationId) {
        return new PaymentServiceException(
            String.format("Invalid payment: %s", paymentId),
            endpoint,
            correlationId,
            ErrorCode.VALIDATION_FAILED,
            null
        );
    }
}
