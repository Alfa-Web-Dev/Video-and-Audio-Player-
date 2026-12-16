package com.rocks.music.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.themelibrary.FirebaseAnalyticsUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class NotificationEvents {
    public static void a(Context r3, String r4) {
        f(r3, "notif_clicked_", r4);
    }

    public static PendingIntent b(Context r3, String r4) {
        Intent r5 = new Intent(r3, NotificationDismissReceiver.class);
        g(r5, r4);
        return PendingIntent.getBroadcast(r3, ("dismiss_" + r4).hashCode(), r5, 201326592);
    }

    public static void c(Context r3, String r4) {
        f(r3, "notif_dismiss_", r4);
    }

    static String d(String r3, String r4) {
        if (r4 != null) goto L4;
        String r5 = "";
    L6:
        if (r5.isEmpty() == false) goto L8;
        r5 = "unknown";
    L8:
        String r6 = r3 + r5;
        if (r6.length() > 40) goto L11;
        return r6;
    L11:
        return r6.substring(0, 40);
    L4:
        r5 = r4.trim().toLowerCase(Locale.US).replaceAll("[^a-z0-9_]", "_");
        goto L6
    }

    public static void e(Context r3, String r4) {
        f(r3, "notif_received_", r4);
    }

    private static void f(Context r3, String r4, String r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        String r6 = d(r4, r5);
        if (TextUtils.isEmpty(r5) == false) goto L7;
        r5 = "unknown";
    L7:
        Log.d("notif_events", r6 + " landing_type=" + r5);
        FirebaseAnalyticsUtils.v(r3.getApplicationContext(), r6, new String[]{CampaignEx.JSON_KEY_LANDING_TYPE}, new String[]{r5});
    }

    public static Intent g(Intent r3, String r4) {
        if (r3 != null) goto L4;
    L7:
        return r3;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L6;
        r4 = "unknown";
    L6:
        r3.putExtra("notif_landing_type", r4);
        goto L7
    }

    public static Intent h(Intent r3, String r4, String r5) {
        g(r3, r4);
        if (r3 != null) goto L5;
    L7:
        return r3;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L7;
        r3.putExtra("notif_inbox_key", r5);
        goto L7
    }
}
