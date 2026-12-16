package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceCompat {
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_Q = 255;
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_U = 1073745919;
    public static final int START_STICKY = 1;
    public static final int STOP_FOREGROUND_DETACH = 2;
    public static final int STOP_FOREGROUND_REMOVE = 1;

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static void stopForeground(Service r3, int r4) {
            r3.stopForeground(r4);
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static void startForeground(Service r3, int r4, Notification r5, int r6) {
            if (r6 != 0) goto L4;
        L8:
            r3.startForeground(r4, r5, r6);
            return;
        L4:
            if (r6 == (-1)) goto L8;
            r3.startForeground(r4, r5, r6 & 255);
        }
    }

    @RequiresApi(34)
    static class Api34Impl {
        private Api34Impl() {
        }

        static void startForeground(Service r3, int r4, Notification r5, int r6) {
            if (r6 != 0) goto L4;
        L8:
            r3.startForeground(r4, r5, r6);
            return;
        L4:
            if (r6 == (-1)) goto L8;
            r3.startForeground(r4, r5, r6 & ServiceCompat.FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_U);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface StopForegroundFlags {
    }

    private ServiceCompat() {
    }

    public static void startForeground(@NonNull Service r3, int r4, @NonNull Notification r5, int r6) {
        int r7 = Build.VERSION.SDK_INT;
        if (r7 < 34) goto L7;
        Api34Impl.startForeground(r3, r4, r5, r6);
        return;
    L7:
        if (r7 < 29) goto L10;
        Api29Impl.startForeground(r3, r4, r5, r6);
        return;
    L10:
        r3.startForeground(r4, r5);
    }

    public static void stopForeground(@NonNull Service r3, int r4) {
        Api24Impl.stopForeground(r3, r4);
    }
}
