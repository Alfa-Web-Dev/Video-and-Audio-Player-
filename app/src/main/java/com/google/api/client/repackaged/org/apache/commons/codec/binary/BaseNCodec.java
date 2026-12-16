package com.google.api.client.repackaged.org.apache.commons.codec.binary;

import com.google.api.client.repackaged.org.apache.commons.codec.BinaryDecoder;
import com.google.api.client.repackaged.org.apache.commons.codec.BinaryEncoder;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseNCodec implements BinaryEncoder, BinaryDecoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte f35446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f35449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected byte[] f35451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f35452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f35454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f35455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f35456k;

    protected BaseNCodec(int r3, int r4, int r5, int r6) {
        this.f35446a = 61;
        this.f35447b = r3;
        this.f35448c = r4;
        if (r5 <= 0) goto L6;
        if (r6 <= 0) goto L6;
        int r7 = (r5 / r4) * r4;
    L7:
        this.f35449d = r7;
        this.f35450e = r6;
        return;
    L6:
        r7 = 0;
        goto L7
    }

    private void m() {
        this.f35451f = null;
        this.f35452g = 0;
        this.f35453h = 0;
        this.f35455j = 0;
        this.f35456k = 0;
        this.f35454i = false;
    }

    private void n() {
        byte[] r3 = this.f35451f;
        if (r3 != null) goto L6;
        this.f35451f = new byte[i()];
        this.f35452g = 0;
        this.f35453h = 0;
        return;
    L6:
        byte[] r4 = new byte[r3.length * 2];
        System.arraycopy(r3, 0, r4, 0, r3.length);
        this.f35451f = r4;
    }

    int a() {
        if (this.f35451f != null) goto L5;
        return 0;
    L5:
        return this.f35452g - this.f35453h;
    }

    protected boolean b(byte[] r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        int r3 = r6.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L15;
        byte r5 = r6[r4];
        if (61 == r5) goto L13;
        if (k(r5) == true) goto L19;
        r4 = r4 + 1;
        goto L6
    L19:
        return true;
    L13:
        return true;
    L15:
        return false;
    }

    abstract void c(byte[] r3, int r4, int r5);

    public byte[] d(String r3) {
        return e(StringUtils.b(r3));
    }

    public byte[] e(byte[] r3) {
        m();
        if (r3 != null) goto L5;
    L9:
        return r3;
    L5:
        if (r3.length == 0) goto L9;
        c(r3, 0, r3.length);
        c(r3, 0, -1);
        int r4 = this.f35452g;
        byte[] r5 = new byte[r4];
        l(r5, 0, r4);
        return r5;
    }

    abstract void f(byte[] r3, int r4, int r5);

    public byte[] g(byte[] r3) {
        m();
        if (r3 != null) goto L5;
    L9:
        return r3;
    L5:
        if (r3.length == 0) goto L9;
        f(r3, 0, r3.length);
        f(r3, 0, -1);
        int r4 = this.f35452g - this.f35453h;
        byte[] r5 = new byte[r4];
        l(r5, 0, r4);
        return r5;
    }

    protected void h(int r3) {
        byte[] r4 = this.f35451f;
        if (r4 != null) goto L5;
    L8:
        n();
        return;
    L5:
        if (r4.length < (this.f35452g + r3)) goto L8;
    }

    protected int i() {
        return 8192;
    }

    public long j(byte[] r7) {
        int r8 = r7.length;
        int r3 = this.f35447b;
        long r4 = ((long) (((r8 + r3) - 1) / r3)) * ((long) this.f35448c);
        int r9 = this.f35449d;
        if (r9 > 0) goto L5;
        return r4;
    L5:
        return r4 + ((((((long) r9) + r4) - 1) / ((long) r9)) * ((long) this.f35450e));
    }

    protected abstract boolean k(byte r3);

    int l(byte[] r3, int r4, int r5) {
        if (this.f35451f == null) goto L9;
        int r6 = Math.min(a(), r5);
        System.arraycopy(this.f35451f, this.f35453h, r3, r4, r6);
        int r7 = this.f35453h + r6;
        this.f35453h = r7;
        if (r7 < this.f35452g) goto L7;
        this.f35451f = null;
    L7:
        return r6;
    L9:
        if (this.f35454i == false) goto L12;
        return -1;
    L12:
        return 0;
    }
}
