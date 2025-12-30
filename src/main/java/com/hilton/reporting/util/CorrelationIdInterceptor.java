package com.hilton.reporting.util;

import java.io.IOException;

import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;

import com.hilton.reporting.dto.CorrelationId;

/**
 * @author 2814408
 */
@Component
public class CorrelationIdInterceptor implements ClientHttpRequestInterceptor {

    private static final String CORRELATION_ID_HEADER = "X-Correlation-ID";

    @Override
    public ClientHttpResponse intercept(HttpRequest request, byte[] body,
                                      ClientHttpRequestExecution execution) throws IOException {
        CorrelationId correlationId = CorrelationIdHolder.getCorrelationId();
        if (correlationId != null) {
            request.getHeaders().add(CORRELATION_ID_HEADER, correlationId.toString());
        }
        return execution.execute(request, body);
    }
}
