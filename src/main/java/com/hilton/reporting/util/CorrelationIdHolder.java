package com.hilton.reporting.util;

import com.hilton.reporting.dto.CorrelationId;

/**
 * @author 2814408
 */
public class CorrelationIdHolder {

    private static final ThreadLocal<CorrelationId> id = new ThreadLocal<>();

    public static void setCorrelationId(CorrelationId correlationId) {
        id.set(correlationId);
    }

    public static CorrelationId getCorrelationId() {
        return id.get();
    }

    public static void clear() {
        id.remove();
    }
}
