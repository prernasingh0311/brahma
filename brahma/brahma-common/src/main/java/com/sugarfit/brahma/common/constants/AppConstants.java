package com.sugarfit.brahma.common.constants;

public final class AppConstants {

    private AppConstants() {
    }

    public static final String STATUS_SUCCESS = "SUCCESS";
    public static final String STATUS_FAILED = "FAILED";
    public static final String STATUS_HEALTHY = "HEALTHY";
    public static final String STATUS_UNHEALTHY = "UNHEALTHY";

    public static final String REQUEST_ID_HEADER = "X-Request-ID";
    public static final String MDC_REQUEST_ID = "requestId";
}
