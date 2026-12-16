package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: loaded from: classes4.dex */
final class ProxyNotificationPreferences {
    public static /* synthetic */ void a(Context r3, boolean r4, Void r5) {
        g(r3, r4);
    }

    private static SharedPreferences b(Context r3) {
        Context r4 = r3.getApplicationContext();
        if (r4 == null) goto L7;
        r3 = r4;
    L7:
        return r3.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    static boolean c(Context r3) {
        return b(r3).getBoolean("proxy_notification_initialized", false);
    }

    static boolean d(SharedPreferences r3, boolean r4) {
        if (r3.contains("proxy_retention") == true) goto L5;
    L8:
        return false;
    L5:
        if (r3.getBoolean("proxy_retention", false) != r4) goto L8;
        return true;
    }

    static void e(Context r3, boolean r4) {
        SharedPreferences.Editor r5 = b(r3).edit();
        r5.putBoolean("proxy_notification_initialized", r4);
        r5.apply();
    }

    static void f(final Context r3, GmsRpc r4, final boolean r5) {
        if (PlatformVersion.isAtLeastQ() == true) goto L6;
        return;
    L6:
        if (d(b(r3), r5) == true) goto L9;
        r4.j(r5).addOnSuccessListener(new androidx.media3.exoplayer.dash.offline.b(), new a0(r3, r5));
        return;
    }

    static void g(Context r3, boolean r4) {
        SharedPreferences.Editor r5 = b(r3).edit();
        r5.putBoolean("proxy_retention", r4);
        r5.apply();
    }
}
