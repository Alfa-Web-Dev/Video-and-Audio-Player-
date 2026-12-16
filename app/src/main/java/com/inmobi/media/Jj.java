package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Jj extends BroadcastReceiver {
    public Jj() {
    }

    public static final void a(Intent r3, Context r4) {
        Lj.a(r4, r3);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context r3, final Intent r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "intent");
        Runnable r5 = new i0.f2(r4, r3);
        Context r6 = Ji.f46860a;
        Intrinsics.h(r5, "runnable");
        Ji.f46866g.submit(r5);
    }
}
