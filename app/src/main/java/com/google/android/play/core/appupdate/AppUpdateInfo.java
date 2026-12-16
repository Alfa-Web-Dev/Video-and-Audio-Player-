package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AppUpdateInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f34184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f34185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f34186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f34187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f34188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f34189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f34190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PendingIntent f34191k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PendingIntent f34192l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final PendingIntent f34193m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final PendingIntent f34194n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f34195o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f34196p;

    private AppUpdateInfo(String r3, int r4, int r5, int r6, Integer r7, int r8, long r9, long r10, long r12, long r14, PendingIntent r16, PendingIntent r17, PendingIntent r18, PendingIntent r19, Map r20) {
        this.f34196p = false;
        this.f34181a = r3;
        this.f34182b = r4;
        this.f34183c = r5;
        this.f34184d = r6;
        this.f34185e = r7;
        this.f34186f = r8;
        this.f34187g = r9;
        this.f34188h = r10;
        this.f34189i = r12;
        this.f34190j = r14;
        this.f34191k = r16;
        this.f34192l = r17;
        this.f34193m = r18;
        this.f34194n = r19;
        this.f34195o = r20;
    }

    public static AppUpdateInfo f(String r20, int r21, int r22, int r23, Integer r24, int r25, long r26, long r28, long r30, long r32, PendingIntent r34, PendingIntent r35, PendingIntent r36, PendingIntent r37, Map r38) {
        return new AppUpdateInfo(r20, r21, r22, r23, r24, r25, r26, r28, r30, r32, r34, r35, r36, r37, r38);
    }

    private final boolean i(AppUpdateOptions r5) {
        if (r5.a() == true) goto L5;
        return false;
    L5:
        if (this.f34189i > this.f34190j) goto L10;
        return true;
    L10:
        return false;
    }

    public int a() {
        return this.f34184d;
    }

    public boolean b(int r3) {
        if (e(AppUpdateOptions.c(r3)) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean c(AppUpdateOptions r3) {
        if (e(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public int d() {
        return this.f34183c;
    }

    final PendingIntent e(AppUpdateOptions r4) {
        if (r4.b() != 0) goto L13;
        PendingIntent r3 = this.f34192l;
        if (r3 == null) goto L8;
        return r3;
    L8:
        if (i(r4) == true) goto L10;
        return null;
    L10:
        return this.f34194n;
    L13:
        if (r4.b() != 1) goto L21;
        PendingIntent r5 = this.f34191k;
        if (r5 == null) goto L18;
        return r5;
    L18:
        if (i(r4) == false) goto L21;
        return this.f34193m;
    L21:
        return null;
    }

    final void g() {
        this.f34196p = true;
    }

    final boolean h() {
        return this.f34196p;
    }
}
