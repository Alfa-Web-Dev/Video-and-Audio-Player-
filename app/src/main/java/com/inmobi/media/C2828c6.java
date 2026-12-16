package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2828c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f48023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f48024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f48025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f48026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f48027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f48028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f48029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f48030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f48031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f48032k;

    public C2828c6(int r3, long r4, long r5, long r6, int r8, int r9, int r10, int r11, long r12, long r14) {
        this.f48022a = r3;
        this.f48023b = r4;
        this.f48024c = r5;
        this.f48025d = r6;
        this.f48026e = r8;
        this.f48027f = r9;
        this.f48028g = r10;
        this.f48029h = r11;
        this.f48030i = r12;
        this.f48031j = r14;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C2828c6) == true) goto L8;
        return false;
    L8:
        C2828c6 r9 = (C2828c6) r8;
        if (this.f48022a == r9.f48022a) goto L12;
        return false;
    L12:
        if (this.f48023b == r9.f48023b) goto L15;
        return false;
    L15:
        if (this.f48024c == r9.f48024c) goto L18;
        return false;
    L18:
        if (this.f48025d == r9.f48025d) goto L21;
        return false;
    L21:
        if (this.f48026e == r9.f48026e) goto L24;
        return false;
    L24:
        if (this.f48027f == r9.f48027f) goto L27;
        return false;
    L27:
        if (this.f48028g == r9.f48028g) goto L30;
        return false;
    L30:
        if (this.f48029h == r9.f48029h) goto L33;
        return false;
    L33:
        if (this.f48030i == r9.f48030i) goto L36;
        return false;
    L36:
        if (this.f48031j == r9.f48031j) goto L38;
        return false;
    L38:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f48022a) * 31;
        int r4 = (Long.hashCode(this.f48023b) + r3) * 31;
        int r5 = (Long.hashCode(this.f48024c) + r4) * 31;
        int r6 = (Long.hashCode(this.f48025d) + r5) * 31;
        int r7 = AbstractC2917fi.a(this.f48026e, r6, 31);
        int r8 = AbstractC2917fi.a(this.f48027f, r7, 31);
        int r9 = AbstractC2917fi.a(this.f48028g, r8, 31);
        int r10 = AbstractC2917fi.a(this.f48029h, r9, 31);
        int r11 = (Long.hashCode(this.f48030i) + r10) * 31;
        return Long.hashCode(this.f48031j) + r11;
    }

    public final String toString() {
        return "EventConfig(maxRetryCount=" + this.f48022a + ", timeToLiveInSec=" + this.f48023b + ", processingInterval=" + this.f48024c + ", ingestionLatencyInSec=" + this.f48025d + ", minBatchSizeWifi=" + this.f48026e + ", maxBatchSizeWifi=" + this.f48027f + ", minBatchSizeMobile=" + this.f48028g + ", maxBatchSizeMobile=" + this.f48029h + ", retryIntervalWifi=" + this.f48030i + ", retryIntervalMobile=" + this.f48031j + ")";
    }
}
