package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f56922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f56923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f56924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f56925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f56926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    o f56927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    o f56928g;

    o() {
        this.f56922a = new byte[8192];
        this.f56926e = true;
        this.f56925d = false;
    }

    public final o a(o r3) {
        r3.f56928g = this;
        r3.f56927f = this.f56927f;
        this.f56927f.f56928g = r3;
        this.f56927f = r3;
        return r3;
    }

    @Nullable
    public final o b() {
        o r3 = this.f56927f;
        if (r3 == this) goto L5;
        o r4 = r3;
    L6:
        o r5 = this.f56928g;
        r5.f56927f = r3;
        this.f56927f.f56928g = r5;
        this.f56927f = null;
        this.f56928g = null;
        return r4;
    L5:
        r4 = null;
        goto L6
    }

    final o c() {
        this.f56925d = true;
        return new o(this.f56922a, this.f56923b, this.f56924c, true, false);
    }

    o(byte[] r3, int r4, int r5, boolean r6, boolean r7) {
        this.f56922a = r3;
        this.f56923b = r4;
        this.f56924c = r5;
        this.f56925d = r6;
        this.f56926e = r7;
    }

    public final o a(int r6) {
        if (r6 <= 0) goto L12;
        if (r6 > (this.f56924c - this.f56923b)) goto L12;
        if (r6 < 1024) goto L8;
        o r3 = c();
    L9:
        r3.f56924c = r3.f56923b + r6;
        this.f56923b += r6;
        this.f56928g.a(r3);
        return r3;
    L8:
        r3 = p.a();
        System.arraycopy(this.f56922a, this.f56923b, r3.f56922a, 0, r6);
    L12:
        throw new IllegalArgumentException();
    }

    public final void a() {
        o r3 = this.f56928g;
        if (r3 == this) goto L17;
        if (r3.f56926e == false) goto L18;
        int r4 = this.f56924c - this.f56923b;
        int r5 = 8192 - r3.f56924c;
        if (r3.f56925d == false) goto L10;
        int r6 = 0;
    L12:
        if (r4 <= (r5 + r6)) goto L14;
        return;
    L14:
        a(r3, r4);
        b();
        p.a(this);
        return;
    L10:
        r6 = r3.f56923b;
        goto L12
    L18:
        return;
    L17:
        throw new IllegalStateException();
    }

    public final void a(o r5, int r6) {
        if (r5.f56926e == false) goto L18;
        int r3 = r5.f56924c;
        int r4 = r3 + r6;
        if (r4 > 8192) goto L7;
    L15:
        System.arraycopy(this.f56922a, this.f56923b, r5.f56922a, r5.f56924c, r6);
        r5.f56924c += r6;
        this.f56923b += r6;
        return;
    L7:
        if (r5.f56925d == true) goto L14;
        int r7 = r5.f56923b;
        if ((r4 - r7) > 8192) goto L12;
        byte[] r8 = r5.f56922a;
        System.arraycopy(r8, r7, r8, 0, r3 - r7);
        r5.f56924c -= r5.f56923b;
        r5.f56923b = 0;
        goto L15
    L12:
        throw new IllegalArgumentException();
    L14:
        throw new IllegalArgumentException();
    L18:
        throw new IllegalArgumentException();
    }
}
