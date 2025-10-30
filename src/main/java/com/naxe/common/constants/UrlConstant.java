package com.naxe.common.constants;

public interface UrlConstant {

    String HEALTH_CHECK_URL = "/actuator/health";

    String API_JOB_RESCHEDULE = "/api/v1/job/reschedule";

    String RECONCILE_MANUAL = "/api/v1/reconcile/manual";

    String GCS_MANUAL = "/api/v1/gcs/manual";
}