package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f56675b;

    public m() {
        this.f56675b = new int[10];
    }

    void a() {
        this.f56674a = 0;
        Arrays.fill(this.f56675b, 0);
    }

    int b() {
        if ((this.f56674a & 2) != 0) goto L5;
        return -1;
    L5:
        return this.f56675b[1];
    }

    int c(int r3) {
        if ((this.f56674a & 32) != 0) goto L5;
        return r3;
    L5:
        return this.f56675b[5];
    }

    boolean d(int r3) {
        if (((1 << r3) & this.f56674a) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    int b(int r3) {
        if ((this.f56674a & 16) != 0) goto L5;
        return r3;
    L5:
        return this.f56675b[4];
    }

    int c() {
        if ((this.f56674a & 128) != 0) goto L5;
        return 65535;
    L5:
        return this.f56675b[7];
    }

    int d() {
        return Integer.bitCount(this.f56674a);
    }

    m a(int r4, int r5) {
        if (r4 < 0) goto L7;
        int[] r3 = this.f56675b;
        if (r4 >= r3.length) goto L7;
        this.f56674a = (1 << r4) | this.f56674a;
        r3[r4] = r5;
    L7:
        return this;
    }

    int a(int r3) {
        return this.f56675b[r3];
    }

    void a(m r3) {
        int r4 = 0;
    L4:
        if (r4 >= 10) goto L10;
        if (r3.d(r4) == false) goto L9;
        a(r4, r3.a(r4));
    L9:
        r4 = r4 + 1;
        goto L4
    }
}
