package com.vungle.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f81490a;

    public x() {
    }

    public final void a(w r3) {
        this.f81490a = r3;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        if (r4 != null) goto L32;
        String r5 = null;
    L9:
        if (Intrinsics.c(r5, "android.media.RINGER_MODE_CHANGED") == false) goto L33;
        int r6 = r4.getIntExtra("android.media.EXTRA_RINGER_MODE", -1);     // Catch: Exception -> L5
        boolean r7 = v.f81488a;     // Catch: Exception -> L5
        u.a("RingerModeReceiver", "receive ringermode: " + r6);     // Catch: Exception -> L5
        if (r6 == 0) goto L24;
        if (r6 != 1) goto L14;
        w r8 = this.f81490a;     // Catch: Exception -> L5
        if (r8 == null) goto L36;
        r8.a(true);     // Catch: Exception -> L5
        return;
    L36:
        return;
    L14:
        if (r6 != 2) goto L34;
        w r9 = this.f81490a;     // Catch: Exception -> L5
        if (r9 == null) goto L35;
        r9.a(false);     // Catch: Exception -> L5
        return;
    L35:
        return;
    L34:
        return;
    L24:
        w r10 = this.f81490a;     // Catch: Exception -> L5
        if (r10 == null) goto L37;
        r10.a(true);     // Catch: Exception -> L5
        return;
    L37:
        return;
    L33:
        return;
    L32:
        r5 = r4.getAction();     // Catch: Exception -> L5
    L5:
        e = move-exception;
        String r11 = e.getLocalizedMessage();
        if (r11 == null) goto L38;
        boolean r12 = v.f81488a;
        u.b("RingerModeReceiver", r11);
        return;
    }
}
