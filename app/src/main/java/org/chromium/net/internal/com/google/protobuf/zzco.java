package org.chromium.net.internal.com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class zzco {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final zzco f98474f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f98475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f98476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f98477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f98478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f98479e;

    static {
        f98474f = new zzco(0, new int[0], new Object[0], false);
    }

    private zzco(int r3, int[] r4, Object[] r5, boolean r6) {
        this.f98478d = -1;
        this.f98475a = r3;
        this.f98476b = r4;
        this.f98477c = r5;
        this.f98479e = r6;
    }

    public static zzco c() {
        return f98474f;
    }

    static zzco e(zzco r6, zzco r7) {
        int r3 = r6.f98475a + r7.f98475a;
        int[] r4 = Arrays.copyOf(r6.f98476b, r3);
        System.arraycopy(r7.f98476b, 0, r4, r6.f98475a, r7.f98475a);
        Object[] r5 = Arrays.copyOf(r6.f98477c, r3);
        System.arraycopy(r7.f98477c, 0, r5, r6.f98475a, r7.f98475a);
        return new zzco(r3, r4, r5, true);
    }

    static zzco f() {
        return new zzco(0, new int[8], new Object[8], true);
    }

    private final void m(int r4) {
        int[] r3 = this.f98476b;
        if (r4 <= r3.length) goto L12;
        int r5 = this.f98475a;
        int r6 = r5 + (r5 / 2);
        if (r6 < r4) goto L8;
        r4 = r6;
    L8:
        if (r4 >= 8) goto L10;
        r4 = 8;
    L10:
        this.f98476b = Arrays.copyOf(r3, r4);
        this.f98477c = Arrays.copyOf(this.f98477c, r4);
        return;
    }

    public final int a() {
        int r3 = this.f98478d;
        if (r3 != (-1)) goto L29;
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= this.f98475a) goto L27;
        int r6 = this.f98476b[r4];
        int r7 = r6 >>> 3;
        int r8 = r6 & 7;
        if (r8 != 0) goto L10;
        int r9 = r7 << 3;
        long r10 = ((Long) this.f98477c[r4]).longValue();
        int r11 = (352 - (Integer.numberOfLeadingZeros(r9) * 9)) >>> 6;
        int r12 = (640 - (Long.numberOfLeadingZeros(r10) * 9)) >>> 6;
    L22:
        int r13 = r11 + r12;
    L18:
        r5 = r5 + r13;
        r4 = r4 + 1;
        goto L6
    L10:
        if (r8 != 1) goto L12;
        ((Long) this.f98477c[r4]).getClass();
        r13 = ((352 - (Integer.numberOfLeadingZeros(r7 << 3) * 9)) >>> 6) + 8;
        goto L18
    L12:
        if (r8 != 2) goto L14;
        int r14 = r7 << 3;
        zzp r15 = (zzp) this.f98477c[r4];
        int r16 = Integer.numberOfLeadingZeros(r14) * 9;
        int r17 = r15.g();
        r13 = ((352 - r16) >>> 6) + (((352 - (Integer.numberOfLeadingZeros(r17) * 9)) >>> 6) + r17);
        goto L18
    L14:
        if (r8 != 3) goto L16;
        int r18 = Integer.numberOfLeadingZeros(r7 << 3) * 9;
        r12 = ((zzco) this.f98477c[r4]).a();
        int r19 = (352 - r18) >>> 6;
        r11 = r19 + r19;
        goto L22
    L16:
        if (r8 != 5) goto L20;
        ((Integer) this.f98477c[r4]).getClass();
        r13 = ((352 - (Integer.numberOfLeadingZeros(r7 << 3) * 9)) >>> 6) + 4;
        goto L18
    L20:
        throw new IllegalStateException(new zzbd("Protocol message tag had invalid wire type."));
    L27:
        this.f98478d = r5;
        return r5;
    L29:
        return r3;
    }

    public final int b() {
        int r3 = this.f98478d;
        if (r3 != (-1)) goto L10;
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= this.f98475a) goto L8;
        int r6 = this.f98476b[r4] >>> 3;
        zzp r7 = (zzp) this.f98477c[r4];
        int r8 = Integer.numberOfLeadingZeros(8) * 9;
        int r9 = Integer.numberOfLeadingZeros(16) * 9;
        int r10 = Integer.numberOfLeadingZeros(r6) * 9;
        int r11 = Integer.numberOfLeadingZeros(24) * 9;
        int r12 = r7.g();
        int r13 = ((352 - (Integer.numberOfLeadingZeros(r12) * 9)) >>> 6) + r12;
        int r14 = (352 - r8) >>> 6;
        r5 = r5 + (((r14 + r14) + (((352 - r9) >>> 6) + ((352 - r10) >>> 6))) + (((352 - r11) >>> 6) + r13));
        r4 = r4 + 1;
        goto L6
    L8:
        this.f98478d = r5;
        return r5;
    L10:
        return r3;
    }

    final zzco d(zzco r7) {
        if (r7.equals(f98474f) == false) goto L5;
        return this;
    L5:
        g();
        int r3 = this.f98475a + r7.f98475a;
        m(r3);
        System.arraycopy(r7.f98476b, 0, this.f98476b, this.f98475a, r7.f98475a);
        System.arraycopy(r7.f98477c, 0, this.f98477c, this.f98475a, r7.f98475a);
        this.f98475a = r3;
        return this;
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof zzco) == true) goto L11;
        return false;
    L11:
        zzco r10 = (zzco) r9;
        int r3 = this.f98475a;
        if (r3 != r10.f98475a) goto L25;
        int[] r4 = this.f98476b;
        int[] r5 = r10.f98476b;
        int r6 = 0;
    L14:
        if (r6 >= r3) goto L19;
        if (r4[r6] != r5[r6]) goto L25;
        r6 = r6 + 1;
        goto L14
    L19:
        Object[] r7 = this.f98477c;
        Object[] r11 = r10.f98477c;
        int r8 = this.f98475a;
        int r12 = 0;
    L20:
        if (r12 >= r8) goto L24;
        if (r7[r12].equals(r11[r12]) == false) goto L25;
        r12 = r12 + 1;
        goto L20
    L24:
        return true;
    L25:
        return false;
    }

    final void g() {
        if (this.f98479e == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final void h() {
        if (this.f98479e == false) goto L6;
        this.f98479e = false;
        return;
    }

    public final int hashCode() {
        int r3 = this.f98475a;
        int r4 = r3 + 527;
        int[] r5 = this.f98476b;
        int r6 = 0;
        int r7 = 17;
        int r8 = 0;
        int r9 = 17;
    L3:
        if (r8 >= r3) goto L5;
        r9 = (r9 * 31) + r5[r8];
        r8 = r8 + 1;
        goto L3
    L5:
        int r10 = ((r4 * 31) + r9) * 31;
        Object[] r11 = this.f98477c;
        int r12 = this.f98475a;
    L6:
        if (r6 >= r12) goto L9;
        r7 = (r7 * 31) + r11[r6].hashCode();
        r6 = r6 + 1;
        goto L6
    L9:
        return r10 + r7;
    }

    final void i(StringBuilder r4, int r5) {
        int r3 = 0;
    L4:
        if (r3 >= this.f98475a) goto L6;
        zzbu.b(r4, r5, String.valueOf(this.f98476b[r3] >>> 3), this.f98477c[r3]);
        r3 = r3 + 1;
        goto L4
    }

    final void j(int r3, Object r4) {
        g();
        m(this.f98475a + 1);
        int[] r5 = this.f98476b;
        int r6 = this.f98475a;
        r5[r6] = r3;
        this.f98477c[r6] = r4;
        this.f98475a = r6 + 1;
    }

    final void k(zzab r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.f98475a) goto L6;
        r4.K(this.f98476b[r3] >>> 3, this.f98477c[r3]);
        r3 = r3 + 1;
        goto L4
    }

    public final void l(zzab r6) {
        if (this.f98475a == 0) goto L25;
        int r3 = 0;
    L6:
        if (r3 >= this.f98475a) goto L33;
        int r4 = this.f98476b[r3];
        Object r5 = this.f98477c[r3];
        int r7 = r4 >>> 3;
        int r8 = r4 & 7;
        if (r8 != 0) goto L10;
        r6.G(r7, ((Long) r5).longValue());
    L24:
        r3 = r3 + 1;
        goto L6
    L10:
        if (r8 != 1) goto L12;
        r6.z(r7, ((Long) r5).longValue());
        goto L24
    L12:
        if (r8 != 2) goto L14;
        r6.q(r7, (zzp) r5);
        goto L24
    L14:
        if (r8 != 3) goto L16;
        r6.g(r7);
        ((zzco) r5).l(r6);
        r6.u(r7);
        goto L24
    L16:
        if (r8 != 5) goto L19;
        r6.x(r7, ((Integer) r5).intValue());
        goto L24
    L19:
        throw new RuntimeException(new zzbd("Protocol message tag had invalid wire type."));
    L33:
        return;
    }
}
