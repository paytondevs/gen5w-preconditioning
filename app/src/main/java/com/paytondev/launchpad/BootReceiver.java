package com.paytondev.launchpad;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/**
 * Restores an armed preconditioning schedule or resumes idle background temperature logging
 * after the head unit restarts. Never starts preconditioning itself.
 */
public final class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        if (!Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) return;
        SharedPreferences servicePrefs = context.getSharedPreferences(PreconditioningService.PREFS, Context.MODE_PRIVATE);
        String stored = servicePrefs.getString(PreconditioningService.SCHEDULE_KEY, null);
        if (PreconditioningSchedule.decode(stored) != null) {
            context.startService(new Intent(context, PreconditioningService.class)
                .setAction(PreconditioningService.SCHEDULE_RESTORE));
            return;
        }
        SharedPreferences appPrefs = context.getSharedPreferences("launchpad", Context.MODE_PRIVATE);
        boolean idleEnabled = appPrefs.getBoolean(PreconditioningService.BACKGROUND_LOGGING_KEY, true);
        if (idleEnabled) {
            context.startService(new Intent(context, PreconditioningService.class)
                .setAction(PreconditioningService.IDLE_START));
        }
    }
}
