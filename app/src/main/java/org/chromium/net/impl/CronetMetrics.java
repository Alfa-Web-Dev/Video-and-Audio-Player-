package org.chromium.net.impl;

import androidx.annotation.VisibleForTesting;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.chromium.net.RequestFinishedInfo;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
public final class CronetMetrics extends RequestFinishedInfo.Metrics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f97860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f97861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f97862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f97863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f97864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f97865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f97866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f97867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f97868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f97869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f97870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f97871l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f97872m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f97873n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Long f97874o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Long f97875p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Long f97876q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Long f97877r;

    public CronetMetrics(long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26, long r28, long r30, long r32, boolean r34, long r35, long r37) {
        this.f97860a = r8;
        this.f97861b = r10;
        this.f97862c = r12;
        this.f97863d = r14;
        this.f97864e = r16;
        this.f97865f = r18;
        this.f97866g = r20;
        this.f97867h = r22;
        this.f97868i = r24;
        this.f97869j = r26;
        this.f97870k = r28;
        this.f97871l = r30;
        this.f97872m = r32;
        this.f97873n = r34;
        this.f97876q = Long.valueOf(r35);
        this.f97877r = Long.valueOf(r37);
        if (r8 != (-1)) goto L5;
    L7:
        this.f97874o = null;
    L8:
        if (r8 != (-1)) goto L10;
    L13:
        this.f97875p = null;
        return;
    L10:
        if (r32 == (-1)) goto L13;
        this.f97875p = Long.valueOf(r32 - r8);
        return;
    L5:
        if (r30 == (-1)) goto L7;
        this.f97874o = Long.valueOf(r30 - r8);
        goto L8
    }

    static long c(long r3, long r5) {
        if (r3 != (-1)) goto L5;
    L9:
        return -1;
    L5:
        if (r5 == (-1)) goto L9;
        return r5 - r3;
    }

    private static Date g(long r3) {
        if (r3 != (-1)) goto L5;
        return null;
    L5:
        return new Date(TimeUnit.MICROSECONDS.toMillis(r3));
    }

    final long a() {
        return c(this.f97863d, this.f97864e);
    }

    final long b() {
        return c(this.f97861b, this.f97862c);
    }

    final long d() {
        return c(this.f97865f, this.f97866g);
    }

    final long e() {
        return c(this.f97860a, this.f97871l);
    }

    final long f() {
        return c(this.f97860a, this.f97867h);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getConnectEnd() {
        return g(this.f97864e);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getConnectStart() {
        return g(this.f97863d);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getDnsEnd() {
        return g(this.f97862c);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getDnsStart() {
        return g(this.f97861b);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getPushEnd() {
        return g(this.f97870k);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getPushStart() {
        return g(this.f97869j);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Long getReceivedByteCount() {
        return this.f97877r;
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getRequestEnd() {
        return g(this.f97872m);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getRequestStart() {
        return g(this.f97860a);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getResponseStart() {
        return g(this.f97871l);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getSendingEnd() {
        return g(this.f97868i);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getSendingStart() {
        return g(this.f97867h);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Long getSentByteCount() {
        return this.f97876q;
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final boolean getSocketReused() {
        return this.f97873n;
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getSslEnd() {
        return g(this.f97866g);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Date getSslStart() {
        return g(this.f97865f);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Long getTotalTimeMs() {
        Long r3 = this.f97875p;
        if (r3 != null) goto L7;
        return null;
    L7:
        return Long.valueOf(TimeUnit.MICROSECONDS.toMillis(r3.longValue()));
    }

    @Override // org.chromium.net.RequestFinishedInfo.Metrics
    public final Long getTtfbMs() {
        Long r3 = this.f97874o;
        if (r3 != null) goto L7;
        return null;
    L7:
        return Long.valueOf(TimeUnit.MICROSECONDS.toMillis(r3.longValue()));
    }
}
