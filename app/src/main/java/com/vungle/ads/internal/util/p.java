package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f81472a;

    public p() {
        this.f81472a = new Handler(Looper.getMainLooper());
    }

    public final void a(Runnable r4, long r5) {
        Intrinsics.h(r4, "runnable");
        this.f81472a.postAtTime(r4, SystemClock.uptimeMillis() + r5);
    }
}
