package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@J2ktIncompatible
public abstract class RateLimiter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f38282a;

    static abstract class SleepingStopwatch {

        /* JADX INFO: renamed from: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch$1, reason: invalid class name */
        class AnonymousClass1 extends SleepingStopwatch {
        }
    }

    private Object c() {
        Object r3 = this.f38282a;
        if (r3 != null) goto L14;
        monitor-enter(this);
        Object r4 = this.f38282a;     // Catch: Throwable -> L8
        if (r4 != null) goto L10;
        r4 = new Object();     // Catch: Throwable -> L8
        this.f38282a = r4;     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r4;
    L8:
        th = move-exception;
        throw th;
    L14:
        return r3;
    }

    abstract double a();

    public final double b() {
        Object r3 = c();
        monitor-enter(r3);
        double r4 = a();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", new Object[]{Double.valueOf(b())});
    }
}
