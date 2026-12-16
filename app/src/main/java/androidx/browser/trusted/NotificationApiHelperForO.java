package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(26)
@RestrictTo({RestrictTo.Scope.LIBRARY})
class NotificationApiHelperForO {
    private NotificationApiHelperForO() {
    }

    static Notification copyNotificationOntoChannel(Context r3, NotificationManager r4, Notification r5, String r6, String r7) {
        d.a(r4, f.a(r6, r7, 3));
        if (c.a(b.a(r4, r6)) != 0) goto L6;
        return null;
    L6:
        Notification.Builder r8 = Notification.Builder.recoverBuilder(r3, r5);
        e.a(r8, r6);
        return r8.build();
    }

    static boolean isChannelEnabled(NotificationManager r3, String r4) {
        NotificationChannel r5 = b.a(r3, r4);
        if (r5 != null) goto L5;
        return true;
    L5:
        if (c.a(r5) != 0) goto L11;
        return false;
    L11:
        return true;
    }
}
