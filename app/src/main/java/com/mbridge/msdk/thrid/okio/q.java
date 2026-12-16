package com.mbridge.msdk.thrid.okio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class q extends f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient byte[][] f56931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final transient int[] f56932g;

    q(c r8, int r9) {
        super(null);
        u.a(r8.f56890b, 0, r9);
        o r3 = r8.f56889a;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r9) goto L9;
        int r7 = r3.f56924c;
        int r10 = r3.f56923b;
        if (r7 == r10) goto L8;
        r5 = r5 + (r7 - r10);
        r6 = r6 + 1;
        r3 = r3.f56927f;
        goto L3
    L8:
        throw new AssertionError("s.limit == s.pos");
    L9:
        this.f56931f = new byte[r6][];
        this.f56932g = new int[r6 * 2];
        o r11 = r8.f56889a;
        int r12 = 0;
    L10:
        if (r4 >= r9) goto L15;
        byte[][] r13 = this.f56931f;
        r13[r12] = r11.f56922a;
        int r14 = r11.f56924c;
        int r15 = r11.f56923b;
        r4 = r4 + (r14 - r15);
        if (r4 <= r9) goto L14;
        r4 = r9;
    L14:
        int[] r16 = this.f56932g;
        r16[r12] = r4;
        r16[r13.length + r12] = r15;
        r11.f56925d = true;
        r12 = r12 + 1;
        r11 = r11.f56927f;
        goto L10
    }

    private int b(int r4) {
        int r5 = Arrays.binarySearch(this.f56932g, 0, this.f56931f.length, r4 + 1);
        if (r5 < 0) goto L6;
        return r5;
    L6:
        return ~r5;
    }

    private f n() {
        return new f(l());
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f a(int r3, int r4) {
        return n().a(r3, r4);
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String d() {
        return n().d();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == false) goto L12;
        f r6 = (f) r5;
        if (r6.j() != j()) goto L12;
        if (a(0, r6, 0, j()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String g() {
        return n().g();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f h() {
        return n().h();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public int hashCode() {
        int r3 = this.f56895b;
        if (r3 == 0) goto L5;
        return r3;
    L5:
        int r4 = this.f56931f.length;
        int r5 = 0;
        int r6 = 1;
        int r7 = 0;
    L6:
        if (r5 >= r4) goto L11;
        byte[] r8 = this.f56931f[r5];
        int[] r9 = this.f56932g;
        int r10 = r9[r4 + r5];
        int r11 = r9[r5];
        int r12 = (r11 - r7) + r10;
    L8:
        if (r10 >= r12) goto L10;
        r6 = (r6 * 31) + r8[r10];
        r10 = r10 + 1;
        goto L8
    L10:
        r5 = r5 + 1;
        r7 = r11;
        goto L6
    L11:
        this.f56895b = r6;
        return r6;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f i() {
        return n().i();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public int j() {
        return this.f56932g[this.f56931f.length - 1];
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f k() {
        return n().k();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public byte[] l() {
        int[] r3 = this.f56932g;
        byte[][] r4 = this.f56931f;
        byte[] r5 = new byte[r3[r4.length - 1]];
        int r6 = r4.length;
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r7 >= r6) goto L5;
        int[] r9 = this.f56932g;
        int r10 = r9[r6 + r7];
        int r11 = r9[r7];
        System.arraycopy(this.f56931f[r7], r10, r5, r8, r11 - r8);
        r7 = r7 + 1;
        r8 = r11;
        goto L3
    L5:
        return r5;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String m() {
        return n().m();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String toString() {
        return n().toString();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public byte a(int r8) {
        u.a(this.f56932g[this.f56931f.length - 1], r8, 1);
        int r3 = b(r8);
        if (r3 != 0) goto L5;
        int r4 = 0;
    L6:
        int[] r5 = this.f56932g;
        byte[][] r6 = this.f56931f;
        return r6[r3][(r8 - r4) + r5[r6.length + r3]];
    L5:
        r4 = this.f56932g[r3 - 1];
        goto L6
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    void a(c r12) {
        int r3 = this.f56931f.length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L9;
        int[] r6 = this.f56932g;
        int r7 = r6[r3 + r4];
        int r8 = r6[r4];
        o r9 = new o(this.f56931f[r4], r7, (r7 + r8) - r5, true, false);
        o r10 = r12.f56889a;
        if (r10 != null) goto L7;
        r9.f56928g = r9;
        r9.f56927f = r9;
        r12.f56889a = r9;
    L8:
        r4 = r4 + 1;
        r5 = r8;
        goto L3
    L7:
        r10.f56928g.a(r9);
        goto L8
    L9:
        r12.f56890b += (long) r5;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean a(int r8, f r9, int r10, int r11) {
        if (r8 >= 0) goto L5;
    L18:
        return false;
    L5:
        if (r8 > (j() - r11)) goto L18;
        int r3 = b(r8);
    L8:
        if (r11 <= 0) goto L16;
        if (r3 != 0) goto L11;
        int r4 = 0;
    L12:
        int r5 = Math.min(r11, ((this.f56932g[r3] - r4) + r4) - r8);
        int[] r6 = this.f56932g;
        byte[][] r7 = this.f56931f;
        if (r9.a(r10, r7[r3], (r8 - r4) + r6[r7.length + r3], r5) == false) goto L14;
        r8 = r8 + r5;
        r10 = r10 + r5;
        r11 = r11 - r5;
        r3 = r3 + 1;
        goto L8
    L14:
        return false;
    L11:
        r4 = this.f56932g[r3 - 1];
        goto L12
    L16:
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean a(int r8, byte[] r9, int r10, int r11) {
        if (r8 >= 0) goto L5;
    L21:
        return false;
    L5:
        if (r8 > (j() - r11)) goto L21;
        if (r10 < 0) goto L21;
        if (r10 > (r9.length - r11)) goto L21;
        int r3 = b(r8);
    L11:
        if (r11 <= 0) goto L19;
        if (r3 != 0) goto L14;
        int r4 = 0;
    L15:
        int r5 = Math.min(r11, ((this.f56932g[r3] - r4) + r4) - r8);
        int[] r6 = this.f56932g;
        byte[][] r7 = this.f56931f;
        if (u.a(r7[r3], (r8 - r4) + r6[r7.length + r3], r9, r10, r5) == false) goto L17;
        r8 = r8 + r5;
        r10 = r10 + r5;
        r11 = r11 - r5;
        r3 = r3 + 1;
        goto L11
    L17:
        return false;
    L14:
        r4 = this.f56932g[r3 - 1];
        goto L15
    L19:
        return true;
    }
}
