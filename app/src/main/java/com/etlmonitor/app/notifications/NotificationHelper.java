package com.etlmonitor.app.notifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.etlmonitor.app.R;
import com.etlmonitor.app.activities.MainActivity;

public class NotificationHelper {

    public static final String CHANNEL_ETL_ALERTS  = "etl_alerts";
    public static final String CHANNEL_ETL_INFO    = "etl_info";
    private static final String CHANNEL_ALERT_NAME = "ETL Alerts";
    private static final String CHANNEL_INFO_NAME  = "ETL Info";
    private static int notifId = 1000;

    public static void createNotificationChannels(Context ctx) {
        NotificationManager mgr = ctx.getSystemService(NotificationManager.class);
        NotificationChannel alertCh = new NotificationChannel(
                CHANNEL_ETL_ALERTS, CHANNEL_ALERT_NAME, NotificationManager.IMPORTANCE_HIGH);
        alertCh.setDescription("Critical ETL job failures and errors");
        mgr.createNotificationChannel(alertCh);

        NotificationChannel infoCh = new NotificationChannel(
                CHANNEL_ETL_INFO, CHANNEL_INFO_NAME, NotificationManager.IMPORTANCE_DEFAULT);
        infoCh.setDescription("ETL job completions and status updates");
        mgr.createNotificationChannel(infoCh);
    }

    public static void sendJobFailedNotification(Context ctx, String jobName, String errorMsg) {
        Intent intent = new Intent(ctx, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pi = PendingIntent.getActivity(ctx, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(ctx, CHANNEL_ETL_ALERTS)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("ETL Job Failed")
                .setContentText(jobName + " failed: " + errorMsg)
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText(jobName + " failed.\n\nError: " + errorMsg))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pi)
                .setAutoCancel(true);

        try {
            NotificationManagerCompat.from(ctx).notify(notifId++, builder.build());
        } catch (SecurityException e) {
            // POST_NOTIFICATIONS permission not granted on API 33+
        }
    }

    public static void sendJobCompletedNotification(Context ctx, String jobName, long records) {
        Intent intent = new Intent(ctx, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pi = PendingIntent.getActivity(ctx, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(ctx, CHANNEL_ETL_INFO)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("ETL Job Completed")
                .setContentText(jobName + " processed " + records + " records successfully.")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pi)
                .setAutoCancel(true);

        try {
            NotificationManagerCompat.from(ctx).notify(notifId++, builder.build());
        } catch (SecurityException e) {
            // POST_NOTIFICATIONS permission not granted
        }
    }

    public static void sendCriticalAlertNotification(Context ctx, String message) {
        Intent intent = new Intent(ctx, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pi = PendingIntent.getActivity(ctx, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(ctx, CHANNEL_ETL_ALERTS)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("CRITICAL ETL Alert")
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setContentIntent(pi)
                .setAutoCancel(true);

        try {
            NotificationManagerCompat.from(ctx).notify(notifId++, builder.build());
        } catch (SecurityException e) {
            // POST_NOTIFICATIONS permission not granted
        }
    }
}