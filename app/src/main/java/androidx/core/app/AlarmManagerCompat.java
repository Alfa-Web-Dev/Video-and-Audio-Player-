package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class AlarmManagerCompat {

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static AlarmManager.AlarmClockInfo createAlarmClockInfo(long r3, PendingIntent r4) {
            return new AlarmManager.AlarmClockInfo(r3, r4);
        }

        static void setAlarmClock(AlarmManager r3, Object r4, PendingIntent r5) {
            r3.setAlarmClock((AlarmManager.AlarmClockInfo) r4, r5);
        }
    }

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static void setAndAllowWhileIdle(AlarmManager r3, int r4, long r5, PendingIntent r6) {
            r3.setAndAllowWhileIdle(r4, r5, r6);
        }

        static void setExactAndAllowWhileIdle(AlarmManager r3, int r4, long r5, PendingIntent r6) {
            r3.setExactAndAllowWhileIdle(r4, r5, r6);
        }
    }

    @RequiresApi(31)
    static class Api31Impl {
        private Api31Impl() {
        }

        static boolean canScheduleExactAlarms(AlarmManager r3) {
            return r3.canScheduleExactAlarms();
        }
    }

    private AlarmManagerCompat() {
    }

    public static boolean canScheduleExactAlarms(@NonNull AlarmManager r3) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        return true;
    L5:
        return Api31Impl.canScheduleExactAlarms(r3);
    }

    @SuppressLint({"MissingPermission"})
    public static void setAlarmClock(@NonNull AlarmManager r3, long r4, @NonNull PendingIntent r5, @NonNull PendingIntent r6) {
        Api21Impl.setAlarmClock(r3, Api21Impl.createAlarmClockInfo(r4, r5), r6);
    }

    public static void setAndAllowWhileIdle(@NonNull AlarmManager r3, int r4, long r5, @NonNull PendingIntent r6) {
        Api23Impl.setAndAllowWhileIdle(r3, r4, r5, r6);
    }

    @ReplaceWith(expression = "alarmManager.setExact(type, triggerAtMillis, operation)")
    @Deprecated
    public static void setExact(@NonNull AlarmManager r3, int r4, long r5, @NonNull PendingIntent r6) {
        r3.setExact(r4, r5, r6);
    }

    public static void setExactAndAllowWhileIdle(@NonNull AlarmManager r3, int r4, long r5, @NonNull PendingIntent r6) {
        Api23Impl.setExactAndAllowWhileIdle(r3, r4, r5, r6);
    }
}
