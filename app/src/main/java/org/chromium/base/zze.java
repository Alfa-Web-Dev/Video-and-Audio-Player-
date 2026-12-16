package org.chromium.base;

import ads_mobile_sdk.qn4;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.preference.PreferenceManager;
import androidx.mediarouter.media.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class zze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f97670a;

    public static Context a() {
        return f97670a;
    }

    public static Intent b(Context r6, BroadcastReceiver r7, IntentFilter r8) {
        return g(r6, r7, r8, null, null, 4);
    }

    public static Intent c(Context r6, BroadcastReceiver r7, IntentFilter r8) {
        return g(r6, r7, r8, null, null, 0);
    }

    static /* bridge */ /* synthetic */ SharedPreferences d() {
        zzv r3 = zzv.k();
        SharedPreferences r4 = PreferenceManager.getDefaultSharedPreferences(f97670a);     // Catch: Throwable -> L6
        r3.close();
        return r4;
    L6:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    public static void e(Context r3) {
        f97670a = r3;
    }

    public static boolean f() {
        if (Build.VERSION.SDK_INT >= 33) goto L5;
        return false;
    L5:
        return qn4.a();
    }

    private static Intent g(Context r6, BroadcastReceiver r7, IntentFilter r8, String r9, Handler r10, int r11) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return u1.a(r6, r7, r8, null, null, r11);
    L7:
        return r6.registerReceiver(r7, r8, null, null);
    }
}
