package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.firebase.crashlytics.internal.Logger;

/* JADX INFO: loaded from: classes4.dex */
class BatteryState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Float f42023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f42024b;

    private BatteryState(Float r3, boolean r4) {
        this.f42024b = r4;
        this.f42023a = r3;
    }

    public static BatteryState a(Context r4) {
        boolean r3 = false;
        Float r5 = null;
        Intent r6 = r4.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));     // Catch: IllegalStateException -> L7
        if (r6 == null) goto L10;
        r3 = e(r6);     // Catch: IllegalStateException -> L7
        r5 = d(r6);     // Catch: IllegalStateException -> L7
    L10:
        return new BatteryState(r5, r3);
    L7:
        e = move-exception;
        Logger.f().e("An error occurred getting battery state.", e);
        goto L10
    }

    private static Float d(Intent r3) {
        int r4 = r3.getIntExtra("level", -1);
        int r5 = r3.getIntExtra("scale", -1);
        if (r4 == (-1)) goto L8;
        if (r5 != (-1)) goto L7;
        return null;
    L7:
        return Float.valueOf(r4 / r5);
    L8:
        return null;
    }

    private static boolean e(Intent r3) {
        int r4 = r3.getIntExtra("status", -1);
        if (r4 != (-1)) goto L6;
        return false;
    L6:
        if (r4 != 2) goto L8;
        return true;
    L8:
        if (r4 == 5) goto L13;
        return false;
    L13:
        return true;
    }

    public Float b() {
        return this.f42023a;
    }

    public int c() {
        if (this.f42024b == false) goto L13;
        Float r3 = this.f42023a;
        if (r3 != null) goto L8;
        return 1;
    L8:
        if (r3.floatValue() >= 0.99d) goto L11;
        return 2;
    L11:
        return 3;
    L13:
        return 1;
    }
}
