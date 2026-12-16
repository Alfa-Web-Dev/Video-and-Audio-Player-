package com.google.firebase.installations.remote;

import com.google.firebase.installations.Utils;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class RequestLimiter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f44160d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f44161e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Utils f44162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f44163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44164c;

    static {
        f44160d = TimeUnit.HOURS.toMillis(24);
        f44161e = TimeUnit.MINUTES.toMillis(30);
    }

    RequestLimiter() {
        this.f44162a = Utils.c();
    }

    private synchronized long a(int r5) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (c(r5) == true) goto L11;
        long r3 = f44160d;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r3;
    L11:
        long r4 = (long) Math.min(Math.pow(2.0d, this.f44164c) + this.f44162a.e(), f44161e);
        monitor-exit(this);
        return r4;
    }

    private static boolean c(int r3) {
        if (r3 != 429) goto L5;
        return true;
    L5:
        if (r3 >= 500) goto L7;
        return false;
    L7:
        if (r3 < 600) goto L14;
        return false;
    L14:
        return true;
    }

    private static boolean d(int r3) {
        if (r3 < 200) goto L7;
        if (r3 >= 300) goto L7;
        return true;
    L7:
        if (r3 != 401) goto L9;
        return true;
    L9:
        if (r3 == 404) goto L16;
        return false;
    L16:
        return true;
    }

    private synchronized void e() {
        monitor-enter(this);
        this.f44164c = 0;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized boolean b() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f44164c == 0) goto L12;
        if (this.f44162a.a() > this.f44163b) goto L12;
        boolean r3 = false;
    L13:
        monitor-exit(this);
        return r3;
    L12:
        r3 = true;
        goto L13
    }

    public synchronized void f(int r5) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (d(r5) == false) goto L10;
        e();     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        this.f44164c++;     // Catch: Throwable -> L8
        this.f44163b = this.f44162a.a() + a(r5);     // Catch: Throwable -> L8
        monitor-exit(this);
    }
}
