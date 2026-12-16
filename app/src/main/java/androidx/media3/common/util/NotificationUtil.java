package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.google.common.base.Preconditions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"InlinedApi"})
@UnstableApi
public final class NotificationUtil {
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Importance {
    }

    private NotificationUtil() {
    }

    public static void createNotificationChannel(Context r3, String r4, @StringRes int r5, @StringRes int r6, int r7) {
        if (Build.VERSION.SDK_INT < 26) goto L9;
        NotificationManager r8 = (NotificationManager) Preconditions.t((NotificationManager) r3.getSystemService("notification"));
        n.a();
        NotificationChannel r9 = androidx.browser.trusted.f.a(r4, r3.getString(r5), r7);
        if (r6 == 0) goto L7;
        m.a(r9, r3.getString(r6));
    L7:
        androidx.browser.trusted.d.a(r8, r9);
        return;
    }

    public static void setNotification(Context r3, int r4, @Nullable Notification r5) {
        NotificationManager r6 = (NotificationManager) Preconditions.t((NotificationManager) r3.getSystemService("notification"));
        if (r5 == null) goto L6;
        r6.notify(r4, r5);
        return;
    L6:
        r6.cancel(r4);
    }
}
