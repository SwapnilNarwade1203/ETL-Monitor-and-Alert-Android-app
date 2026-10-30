package com.etlmonitor.app.utils;

import android.content.Context;
import android.widget.TextView;
import com.etlmonitor.app.R;
import java.text.NumberFormat;
import java.util.Locale;

public class StatusUtils {

    public static int getStatusColor(Context ctx, String status) {
        if (status == null) return ctx.getColor(R.color.status_pending);
        switch (status.toUpperCase()) {
            case "SUCCESS": return ctx.getColor(R.color.status_success);
            case "FAILED":  return ctx.getColor(R.color.status_failed);
            case "RUNNING": return ctx.getColor(R.color.status_running);
            default:        return ctx.getColor(R.color.status_pending);
        }
    }

    public static int getStatusBgColor(Context ctx, String status) {
        if (status == null) return ctx.getColor(R.color.status_pending_light);
        switch (status.toUpperCase()) {
            case "SUCCESS": return ctx.getColor(R.color.status_success_light);
            case "FAILED":  return ctx.getColor(R.color.status_failed_light);
            case "RUNNING": return ctx.getColor(R.color.status_running_light);
            default:        return ctx.getColor(R.color.status_pending_light);
        }
    }

    public static int getSeverityColor(Context ctx, String severity) {
        if (severity == null) return ctx.getColor(R.color.severity_low);
        switch (severity.toUpperCase()) {
            case "CRITICAL": return ctx.getColor(R.color.severity_critical);
            case "HIGH":     return ctx.getColor(R.color.severity_high);
            case "MEDIUM":   return ctx.getColor(R.color.severity_medium);
            default:         return ctx.getColor(R.color.severity_low);
        }
    }

    public static void applyStatusChip(TextView tv, String status) {
        Context ctx = tv.getContext();
        tv.setText(status != null ? status : "UNKNOWN");
        tv.setTextColor(getStatusColor(ctx, status));
        tv.setBackgroundColor(getStatusBgColor(ctx, status));
    }

    public static String formatNumber(long number) {
        return NumberFormat.getNumberInstance(Locale.US).format(number);
    }
}