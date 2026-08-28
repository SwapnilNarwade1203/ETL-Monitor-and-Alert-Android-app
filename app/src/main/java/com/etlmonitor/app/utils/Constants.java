package com.etlmonitor.app.utils;

public class Constants {

    // Job Statuses
    public static final String STATUS_SUCCESS = "SUCCESS";
    public static final String STATUS_FAILED  = "FAILED";
    public static final String STATUS_RUNNING = "RUNNING";
    public static final String STATUS_PENDING = "PENDING";

    // Log Levels
    public static final String LOG_INFO    = "INFO";
    public static final String LOG_WARNING = "WARNING";
    public static final String LOG_ERROR   = "ERROR";
    public static final String LOG_DEBUG   = "DEBUG";

    // Severities
    public static final String SEVERITY_LOW      = "LOW";
    public static final String SEVERITY_MEDIUM   = "MEDIUM";
    public static final String SEVERITY_HIGH     = "HIGH";
    public static final String SEVERITY_CRITICAL = "CRITICAL";

    // Notification
    public static final String NOTIFICATION_CHANNEL_ID   = "etl_monitor_channel";
    public static final String NOTIFICATION_CHANNEL_NAME = "ETL Monitor Alerts";
    public static final int    NOTIFICATION_ID_FAILURE   = 1001;
    public static final int    NOTIFICATION_ID_SUCCESS   = 1002;
    public static final int    NOTIFICATION_ID_CRITICAL  = 1003;

    // Preferences
    public static final String PREF_FILE          = "etl_monitor_prefs";
    public static final String PREF_IS_LOGGED_IN  = "is_logged_in";
    public static final String PREF_USERNAME      = "username";
    public static final String PREF_REMEMBER_ME   = "remember_me";

    // Extras
    public static final String EXTRA_JOB_ID   = "extra_job_id";
    public static final String EXTRA_JOB_NAME = "extra_job_name";

    // Default credentials (mock)
    public static final String DEFAULT_USERNAME = "admin";
    public static final String DEFAULT_PASSWORD = "admin123";

    // Fragment tags
    public static final String TAG_DASHBOARD  = "dashboard";
    public static final String TAG_JOBS       = "jobs";
    public static final String TAG_JOB_DETAIL = "job_detail";
    public static final String TAG_HISTORY    = "history";
    public static final String TAG_ALERTS     = "alerts";
    public static final String TAG_LOGS       = "logs";
}
