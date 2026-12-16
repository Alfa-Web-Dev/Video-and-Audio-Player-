package com.bumptech.glide.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class LogTime {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f25590a = 0.0d;

    static {
        f25590a = 1.0d / Math.pow(10.0d, 6.0d);
    }

    public static double a(long r3) {
        return (b() - r3) * f25590a;
    }

    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
