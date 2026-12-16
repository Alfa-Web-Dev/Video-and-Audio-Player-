package org.chromium.net.internal.com.google.protobuf;

import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
final class zzx extends zzaa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f98559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f98560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f98561d;

    zzx(byte[] r3, int r4, int r5, zzy r6) {
        super(null);
        int r7 = r3.length;
        if (((r7 - r5) | r5) < 0) goto L7;
        this.f98559b = r3;
        this.f98561d = 0;
        this.f98560c = r5;
        return;
    L7:
        throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r7), 0, Integer.valueOf(r5)}));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final int a() {
        return this.f98560c - this.f98561d;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void b(byte r10) {
        int r3 = this.f98561d;
        int r4 = r3 + 1;
        this.f98559b[r3] = r10;     // Catch: IndexOutOfBoundsException -> L8
        this.f98561d = r4;
        return;
    L8:
        e = e;
        r3 = r4;
    L14:
        throw new zzz(r3, this.f98560c, 1, e);
    L11:
        e = e;
        goto L14
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void c(int r3, boolean r4) {
        t(r3 << 3);
        b(r4 ? 1 : 0);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void d(byte[] r3, int r4, int r5) {
        t(r5);
        y(r3, 0, r5);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void e(int r3, zzp r4) {
        t((r3 << 3) | 2);
        f(r4);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void f(zzp r3) {
        t(r3.g());
        r3.o(this);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void g(int r3, int r4) {
        t((r3 << 3) | 5);
        h(r4);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void h(int r10) {
        int r3 = this.f98561d;
        byte[] r4 = this.f98559b;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 1] = (byte) (r10 >> 8);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 2] = (byte) (r10 >> 16);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 3] = (byte) (r10 >> 24);     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r3 + 4;
        return;
    L6:
        e = move-exception;
        throw new zzz(r3, this.f98560c, 4, e);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void i(int r3, long r4) {
        t((r3 << 3) | 1);
        j(r4);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void j(long r10) {
        int r3 = this.f98561d;
        byte[] r4 = this.f98559b;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 1] = (byte) (r10 >> 8);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 2] = (byte) (r10 >> 16);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 3] = (byte) (r10 >> 24);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 4] = (byte) (r10 >> 32);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 5] = (byte) (r10 >> 40);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 6] = (byte) (r10 >> 48);     // Catch: IndexOutOfBoundsException -> L6
        r4[r3 + 7] = (byte) (r10 >> 56);     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r3 + 8;
        return;
    L6:
        e = move-exception;
        throw new zzz(r3, this.f98560c, 8, e);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void k(int r3, int r4) {
        t(r3 << 3);
        l(r4);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void l(int r10) {
        if (r10 < 0) goto L5;
        t(r10);
        return;
    L5:
        int r3 = this.f98561d;
        byte[] r4 = this.f98559b;     // Catch: IndexOutOfBoundsException -> L29
        long r5 = r10;
        int r11 = r3 + 1;
        r4[r3] = (byte) (((int) r5) | 128);     // Catch: IndexOutOfBoundsException -> L31
        int r6 = r3 + 2;
        r4[r11] = (byte) (((int) (r5 >>> 7)) | 128);     // Catch: IndexOutOfBoundsException -> L35
        int r12 = r3 + 3;
        r4[r6] = (byte) (((int) (r5 >>> 14)) | 128);     // Catch: IndexOutOfBoundsException -> L31
        r6 = r3 + 4;
        r4[r12] = (byte) (((int) (r5 >>> 21)) | 128);     // Catch: IndexOutOfBoundsException -> L35
        int r13 = r3 + 5;
        r4[r6] = (byte) (((int) (r5 >>> 28)) | 128);     // Catch: IndexOutOfBoundsException -> L31
        int r7 = r3 + 6;
        r4[r13] = -1;     // Catch: IndexOutOfBoundsException -> L33
        int r14 = r3 + 7;
        r4[r7] = -1;     // Catch: IndexOutOfBoundsException -> L31
        r7 = r3 + 8;
        r4[r14] = -1;     // Catch: IndexOutOfBoundsException -> L33
        r11 = r3 + 9;
        r4[r7] = -1;     // Catch: IndexOutOfBoundsException -> L31
        r3 = r3 + 10;
        r4[r11] = 1;     // Catch: IndexOutOfBoundsException -> L29
        this.f98561d = r3;
        return;
    L33:
        e = move-exception;
        IndexOutOfBoundsException r8 = e;
        r3 = r7;
    L38:
        throw new zzz(r3, this.f98560c, 10, r8);
    L35:
        e = move-exception;
        r8 = e;
        r3 = r6;
    L31:
        e = move-exception;
        r3 = r11;
        r8 = e;
    L29:
        e = move-exception;
        r8 = e;
        goto L38
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void m(zzbs r3) {
        t(r3.zzx());
        r3.b(this);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void n(int r3, zzbs r4) {
        t(11);
        s(2, r3);
        t(26);
        m(r4);
        t(12);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void o(int r3, zzp r4) {
        t(11);
        s(2, r3);
        e(3, r4);
        t(12);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void p(int r3, String r4) {
        t((r3 << 3) | 2);
        q(r4);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void q(String r6) {
        int r3 = this.f98561d;
        int r4 = Integer.numberOfLeadingZeros(r6.length() * 3) * 9;     // Catch: IndexOutOfBoundsException -> L7
        int r5 = (352 - (Integer.numberOfLeadingZeros(r6.length()) * 9)) >>> 6;     // Catch: IndexOutOfBoundsException -> L7
        if (r5 != ((352 - r4) >>> 6)) goto L9;
        int r7 = r3 + r5;     // Catch: IndexOutOfBoundsException -> L7
        this.f98561d = r7;     // Catch: IndexOutOfBoundsException -> L7
        byte[] r8 = this.f98559b;     // Catch: IndexOutOfBoundsException -> L7
        int r9 = zzcz.a(r6, r8, r7, r8.length - r7);     // Catch: IndexOutOfBoundsException -> L7
        this.f98561d = r3;     // Catch: IndexOutOfBoundsException -> L7
        t((r9 - r3) - r5);     // Catch: IndexOutOfBoundsException -> L7
        this.f98561d = r9;     // Catch: IndexOutOfBoundsException -> L7
        return;
    L9:
        t(zzcz.b(r6));     // Catch: IndexOutOfBoundsException -> L7
        byte[] r10 = this.f98559b;     // Catch: IndexOutOfBoundsException -> L7
        int r11 = this.f98561d;     // Catch: IndexOutOfBoundsException -> L7
        this.f98561d = zzcz.a(r6, r10, r11, r10.length - r11);     // Catch: IndexOutOfBoundsException -> L7
        return;
    L7:
        e = move-exception;
        throw new zzz(e);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void r(int r3, int r4) {
        t((r3 << 3) | r4);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void s(int r3, int r4) {
        t(r3 << 3);
        t(r4);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0011: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:18), block:B:8:0x0010 */
    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void t(int r10) {
        int r3 = this.f98561d;
        if ((r10 & (-128)) == 0) goto L5;
        byte[] r4 = this.f98559b;     // Catch: IndexOutOfBoundsException -> L17
        int r5 = r3 + 1;
        r4[r3] = (byte) (r10 | 128);     // Catch: IndexOutOfBoundsException -> L42
        int r6 = r10 >>> 7;
        if ((r6 & (-128)) != 0) goto L19;
        int r7 = r3 + 2;
        r4[r5] = (byte) r6;     // Catch: IndexOutOfBoundsException -> L17
        this.f98561d = r7;     // Catch: IndexOutOfBoundsException -> L17
        return;
    L19:
        int r8 = r3 + 2;
        r4[r5] = (byte) (r6 | 128);     // Catch: IndexOutOfBoundsException -> L38
        int r9 = r10 >>> 14;
        if ((r9 & (-128)) != 0) goto L26;
        int r11 = r3 + 3;
        r4[r8] = (byte) r9;     // Catch: IndexOutOfBoundsException -> L17
        this.f98561d = r11;     // Catch: IndexOutOfBoundsException -> L17
        return;
    L26:
        int r12 = r3 + 3;
        r4[r8] = (byte) (r9 | 128);     // Catch: IndexOutOfBoundsException -> L40
        int r13 = r10 >>> 21;
        if ((r13 & (-128)) != 0) goto L33;
        int r14 = r3 + 4;
        r4[r12] = (byte) r13;     // Catch: IndexOutOfBoundsException -> L17
        this.f98561d = r14;     // Catch: IndexOutOfBoundsException -> L17
        return;
    L33:
        r8 = r3 + 4;
        r4[r12] = (byte) (r13 | 128);     // Catch: IndexOutOfBoundsException -> L38
        int r15 = r3 + 5;
        r4[r8] = (byte) (r10 >>> 28);     // Catch: IndexOutOfBoundsException -> L17
        this.f98561d = r15;     // Catch: IndexOutOfBoundsException -> L17
        return;
    L40:
        e = move-exception;
        IndexOutOfBoundsException r16 = e;
        r3 = r12;
    L45:
        throw new zzz(r3, this.f98560c, 1, r16);
    L38:
        e = move-exception;
        r16 = e;
        r3 = r8;
        goto L45
    L5:
        int r17 = r3 + 1;
        this.f98559b[r3] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L42
        this.f98561d = r17;     // Catch: IndexOutOfBoundsException -> L42
        return;
    L17:
        e = move-exception;
        r16 = e;
    L42:
        e = move-exception;
        r16 = e;
        r3 = r2;
        goto L45
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void u(int r3, long r4) {
        t(r3 << 3);
        v(r4);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzaa
    public final void v(long r13) {
        long r3 = r13 & (-128);
        int r4 = this.f98561d;
        if (r3 != 0) goto L8;
        this.f98559b[r4] = (byte) r13;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 1;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L8:
        byte[] r5 = this.f98559b;     // Catch: IndexOutOfBoundsException -> L6
        r5[r4] = (byte) (((int) r13) | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r6 = r4 + 1;     // Catch: IndexOutOfBoundsException -> L6
        long r7 = r13 >>> 7;     // Catch: IndexOutOfBoundsException -> L6
        long r9 = r7 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r8 = (int) r7;     // Catch: IndexOutOfBoundsException -> L6
        if (r9 != 0) goto L12;
        r5[r6] = (byte) r8;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 2;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L12:
        r5[r6] = (byte) (r8 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r10 = r4 + 2;     // Catch: IndexOutOfBoundsException -> L6
        long r11 = r13 >>> 14;     // Catch: IndexOutOfBoundsException -> L6
        long r12 = r11 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r14 = (int) r11;     // Catch: IndexOutOfBoundsException -> L6
        if (r12 != 0) goto L16;
        r5[r10] = (byte) r14;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 3;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L16:
        r5[r10] = (byte) (r14 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r15 = r4 + 3;     // Catch: IndexOutOfBoundsException -> L6
        long r16 = r13 >>> 21;     // Catch: IndexOutOfBoundsException -> L6
        long r17 = r16 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r18 = (int) r16;     // Catch: IndexOutOfBoundsException -> L6
        if (r17 != 0) goto L20;
        r5[r15] = (byte) r18;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 4;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L20:
        r5[r15] = (byte) (r18 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r19 = r4 + 4;     // Catch: IndexOutOfBoundsException -> L6
        long r20 = r13 >>> 28;     // Catch: IndexOutOfBoundsException -> L6
        long r21 = r20 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r22 = (int) r20;     // Catch: IndexOutOfBoundsException -> L6
        if (r21 != 0) goto L24;
        r5[r19] = (byte) r22;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 5;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L24:
        r5[r19] = (byte) (r22 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r23 = r4 + 5;     // Catch: IndexOutOfBoundsException -> L6
        long r24 = r13 >>> 35;     // Catch: IndexOutOfBoundsException -> L6
        long r25 = r24 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r26 = (int) r24;     // Catch: IndexOutOfBoundsException -> L6
        if (r25 != 0) goto L28;
        r5[r23] = (byte) r26;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 6;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L28:
        r5[r23] = (byte) (r26 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r27 = r4 + 6;     // Catch: IndexOutOfBoundsException -> L6
        long r28 = r13 >>> 42;     // Catch: IndexOutOfBoundsException -> L6
        long r29 = r28 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r30 = (int) r28;     // Catch: IndexOutOfBoundsException -> L6
        if (r29 != 0) goto L32;
        r5[r27] = (byte) r30;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 7;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L32:
        r5[r27] = (byte) (r30 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r31 = r4 + 7;     // Catch: IndexOutOfBoundsException -> L6
        long r32 = r13 >>> 49;     // Catch: IndexOutOfBoundsException -> L6
        long r33 = r32 & (-128);     // Catch: IndexOutOfBoundsException -> L6
        int r34 = (int) r32;     // Catch: IndexOutOfBoundsException -> L6
        if (r33 != 0) goto L36;
        r5[r31] = (byte) r34;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 8;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L36:
        r5[r31] = (byte) (r34 | 128);     // Catch: IndexOutOfBoundsException -> L6
        int r35 = r4 + 8;     // Catch: IndexOutOfBoundsException -> L6
        long r36 = r13 >>> 56;     // Catch: IndexOutOfBoundsException -> L6
        int r37 = (int) r36;     // Catch: IndexOutOfBoundsException -> L6
        if (((-128) & r36) != 0) goto L40;
        r5[r35] = (byte) r37;     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 9;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L40:
        r5[r35] = (byte) (r37 | 128);     // Catch: IndexOutOfBoundsException -> L6
        r5[r4 + 9] = (byte) (r13 >>> 63);     // Catch: IndexOutOfBoundsException -> L6
        this.f98561d = r4 + 10;     // Catch: IndexOutOfBoundsException -> L6
        return;
    L6:
        e = move-exception;
        throw new zzz(r4, this.f98560c, 1, e);
    }

    public final void y(byte[] r8, int r9, int r10) {
        System.arraycopy(r8, r9, this.f98559b, this.f98561d, r10);     // Catch: IndexOutOfBoundsException -> L5
        this.f98561d += r10;
        return;
    L5:
        e = move-exception;
        throw new zzz(this.f98561d, this.f98560c, r10, e);
    }
}
