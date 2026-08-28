package com.etlmonitor.app.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateUtils {
    private static final SimpleDateFormat sdfDate    = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private static final SimpleDateFormat sdfDisplay = new SimpleDateFormat("MMM dd, HH:mm", Locale.US);
    private static final SimpleDateFormat sdfFull    = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public static String today() { return sdfDate.format(new Date()); }
    public static String now()   { return sdfFull.format(new Date()); }

    public static String formatDuration(long seconds) {
        if (seconds < 60) return seconds + "s";
        long mins = seconds / 60; long secs = seconds % 60;
        if (mins < 60) return mins + "m " + secs + "s";
        long hrs = mins / 60; mins = mins % 60;
        return hrs + "h " + mins + "m";
    }

    public static String formatNumber(long n) {
        if (n >= 1_000_000) return String.format(Locale.US, "%.1fM", n / 1_000_000.0);
        if (n >= 1_000)     return String.format(Locale.US, "%.1fK", n / 1_000.0);
        return String.valueOf(n);
    }

    public static String dateOffset(int daysBack) {
        long ms = System.currentTimeMillis() - (long) daysBack * 86_400_000L;
        return sdfDate.format(new Date(ms));
    }
}