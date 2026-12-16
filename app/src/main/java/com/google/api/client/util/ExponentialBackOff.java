package com.google.api.client.util;

/* JADX INFO: loaded from: classes4.dex */
public class ExponentialBackOff implements BackOff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f35565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f35567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f35568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f35570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f35571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final NanoClock f35572h;

    public static class Builder {
    }

    static int c(double r4, double r6, int r8) {
        double r3 = r8;
        double r5 = r4 * r3;
        double r7 = r3 - r5;
        return (int) (r7 + (r6 * (((r3 + r5) - r7) + 1.0d)));
    }

    private void d() {
        int r3 = this.f35565a;
        double r4 = r3;
        int r5 = this.f35569e;
        double r6 = this.f35568d;
        if (r4 < (((double) r5) / r6)) goto L6;
        this.f35565a = r5;
        return;
    L6:
        this.f35565a = (int) (((double) r3) * r6);
    }

    @Override // com.google.api.client.util.BackOff
    public long a() {
        if (b() <= this.f35571g) goto L6;
        return -1;
    L6:
        int r3 = c(this.f35567c, Math.random(), this.f35565a);
        d();
        return r3;
    }

    public final long b() {
        return (this.f35572h.nanoTime() - this.f35570f) / 1000000;
    }

    @Override // com.google.api.client.util.BackOff
    public final void reset() {
        this.f35565a = this.f35566b;
        this.f35570f = this.f35572h.nanoTime();
    }
}
