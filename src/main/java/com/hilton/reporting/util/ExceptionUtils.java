package com.hilton.reporting.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.ResourceAccessException;

import com.hilton.reporting.exceptions.HotelServiceException;
import com.hilton.reporting.exceptions.PaymentServiceException;
import com.hilton.reporting.exceptions.ServiceException;

/**
 * @author 2814408
 */
public class ExceptionUtils {

    public static ServiceException handleHttpException(HttpStatusCodeException ex,
                                                     String serviceName,
                                                     String endpoint,
                                                     String correlationId) {
        ServiceException.ErrorCode errorCode;
        String message;

        switch (HttpStatus.valueOf(ex.getRawStatusCode())) {
            case NOT_FOUND:
                errorCode = ServiceException.ErrorCode.RESOURCE_NOT_FOUND;
                message = String.format("%s resource not found", serviceName);
                break;
            case UNAUTHORIZED:
                errorCode = ServiceException.ErrorCode.AUTHENTICATION_FAILED;
                message = String.format("%s authentication failed", serviceName);
                break;
            case FORBIDDEN:
                errorCode = ServiceException.ErrorCode.AUTHORIZATION_FAILED;
                message = String.format("%s authorization failed", serviceName);
                break;
            case BAD_REQUEST:
                errorCode = ServiceException.ErrorCode.VALIDATION_FAILED;
                message = String.format("%s validation failed", serviceName);
                break;
            default:
                errorCode = ServiceException.ErrorCode.INTERNAL_ERROR;
                message = String.format("%s internal error", serviceName);
        }

        if (serviceName.equals("HotelService")) {
            return new HotelServiceException(message, endpoint, correlationId, errorCode, ex);
        } else if (serviceName.equals("PaymentService")) {
            return new PaymentServiceException(message, endpoint, correlationId, errorCode, ex);
        }

        throw new IllegalArgumentException("Unknown service: " + serviceName);
    }

    public static ServiceException handleConnectionException(ResourceAccessException ex,
                                                          String serviceName,
                                                          String endpoint,
                                                          String correlationId) {
        String message = String.format("%s is currently unavailable", serviceName);

        if (serviceName.equals("HotelService")) {
            return HotelServiceException.serviceUnavailable(endpoint, correlationId, ex);
        } else if (serviceName.equals("PaymentService")) {
            return PaymentServiceException.serviceUnavailable(endpoint, correlationId, ex);
        }

        throw new IllegalArgumentException("Unknown service: " + serviceName);
    }
}
