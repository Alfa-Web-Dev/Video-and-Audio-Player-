package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.browser.trusted.d;
import androidx.browser.trusted.f;
import androidx.media3.common.util.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"InlinedApi"})
public final class NotificationUtil {
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Importance {
    }

    private NotificationUtil() {
    }

    public static void createNotificationChannel(Context r3, String r4, @StringRes int r5, int r6) {
        if (Util.SDK_INT < 26) goto L6;
        NotificationManager r7 = (NotificationManager) r3.getSystemService("notification");
        n.a();
        d.a(r7, f.a(r4, r3.getString(r5), r6));
        return;
    }

    public static void setNotification(Context r3, int r4, @Nullable Notification r5) {
        NotificationManager r6 = (NotificationManager) r3.getSystemService("notification");
        if (r5 == null) goto L6;
        r6.notify(r4, r5);
        return;
    L6:
        r6.cancel(r4);
    }
}
