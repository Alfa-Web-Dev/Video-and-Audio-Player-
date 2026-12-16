package org.chromium.net.internal.com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzaa f98340a;

    private zzab(zzaa r3) {
        byte[] r4 = zzay.f98393a;
        this.f98340a = r3;
        r3.f98339a = this;
    }

    public static zzab n(zzaa r3) {
        Object r4 = r3.f98339a;
        if (r4 == null) goto L7;
        return (zzab) r4;
    L7:
        return new zzab(r3);
    }

    public final void A(int r4, List r5, boolean r6) {
        int r3 = 0;
        if ((r5 instanceof zzbk) == false) goto L17;
        zzbk r7 = (zzbk) r5;
        if (r6 == false) goto L15;
        zzaa r8 = this.f98340a;
        r8.r(r4, 2);
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= r7.size()) goto L10;
        r7.e(r9);
        r10 = r10 + 8;
        r9 = r9 + 1;
        goto L8
    L10:
        r8.t(r10);
    L12:
        if (r3 >= r7.size()) goto L29;
        r8.j(r7.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r7.size()) goto L36;
        this.f98340a.i(r4, r7.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        zzaa r11 = this.f98340a;
        r11.r(r4, 2);
        int r12 = 0;
        int r13 = 0;
    L20:
        if (r12 >= r5.size()) goto L22;
        ((Long) r5.get(r12)).getClass();
        r13 = r13 + 8;
        r12 = r12 + 1;
        goto L20
    L22:
        r11.t(r13);
    L24:
        if (r3 >= r5.size()) goto L37;
        r11.j(((Long) r5.get(r3)).longValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r5.size()) goto L38;
        this.f98340a.i(r4, ((Long) r5.get(r3)).longValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void B(int r3, float r4) {
        this.f98340a.g(r3, Float.floatToRawIntBits(r4));
    }

    public final void C(int r4, List r5, boolean r6) {
        int r3 = 0;
        if ((r5 instanceof zzan) == false) goto L17;
        zzan r7 = (zzan) r5;
        if (r6 == false) goto L15;
        zzaa r8 = this.f98340a;
        r8.r(r4, 2);
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= r7.size()) goto L10;
        r7.e(r9);
        r10 = r10 + 4;
        r9 = r9 + 1;
        goto L8
    L10:
        r8.t(r10);
    L12:
        if (r3 >= r7.size()) goto L29;
        r8.h(Float.floatToRawIntBits(r7.e(r3)));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r7.size()) goto L36;
        this.f98340a.g(r4, Float.floatToRawIntBits(r7.e(r3)));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        zzaa r11 = this.f98340a;
        r11.r(r4, 2);
        int r12 = 0;
        int r13 = 0;
    L20:
        if (r12 >= r5.size()) goto L22;
        ((Float) r5.get(r12)).getClass();
        r13 = r13 + 4;
        r12 = r12 + 1;
        goto L20
    L22:
        r11.t(r13);
    L24:
        if (r3 >= r5.size()) goto L37;
        r11.h(Float.floatToRawIntBits(((Float) r5.get(r3)).floatValue()));
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r5.size()) goto L38;
        this.f98340a.g(r4, Float.floatToRawIntBits(((Float) r5.get(r3)).floatValue()));
        r3 = r3 + 1;
        goto L27
    }

    public final void D(int r3, Object r4, zzcd r5) {
        zzaa r6 = this.f98340a;
        r6.r(r3, 3);
        r5.b((zzc) r4, this);
        r6.r(r3, 4);
    }

    public final void E(int r3, int r4) {
        this.f98340a.k(r3, r4);
    }

    public final void F(int r6, List r7, boolean r8) {
        int r3 = 0;
        if ((r7 instanceof zzau) == false) goto L17;
        zzau r9 = (zzau) r7;
        if (r8 == false) goto L15;
        zzaa r10 = this.f98340a;
        r10.r(r6, 2);
        int r11 = 0;
        int r4 = 0;
    L8:
        if (r11 >= r9.size()) goto L10;
        r4 = r4 + ((640 - (Long.numberOfLeadingZeros(r9.e(r11)) * 9)) >>> 6);
        r11 = r11 + 1;
        goto L8
    L10:
        r10.t(r4);
    L12:
        if (r3 >= r9.size()) goto L29;
        r10.l(r9.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r9.size()) goto L36;
        this.f98340a.k(r6, r9.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r8 == false) goto L27;
        zzaa r12 = this.f98340a;
        r12.r(r6, 2);
        int r13 = 0;
        int r5 = 0;
    L20:
        if (r13 >= r7.size()) goto L22;
        r5 = r5 + ((640 - (Long.numberOfLeadingZeros(((Integer) r7.get(r13)).intValue()) * 9)) >>> 6);
        r13 = r13 + 1;
        goto L20
    L22:
        r12.t(r5);
    L24:
        if (r3 >= r7.size()) goto L37;
        r12.l(((Integer) r7.get(r3)).intValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r7.size()) goto L38;
        this.f98340a.k(r6, ((Integer) r7.get(r3)).intValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void G(int r3, long r4) {
        this.f98340a.u(r3, r4);
    }

    public final void H(int r6, List r7, boolean r8) {
        int r3 = 0;
        if ((r7 instanceof zzbk) == false) goto L17;
        zzbk r9 = (zzbk) r7;
        if (r8 == false) goto L15;
        zzaa r10 = this.f98340a;
        r10.r(r6, 2);
        int r11 = 0;
        int r4 = 0;
    L8:
        if (r11 >= r9.size()) goto L10;
        r4 = r4 + ((640 - (Long.numberOfLeadingZeros(r9.e(r11)) * 9)) >>> 6);
        r11 = r11 + 1;
        goto L8
    L10:
        r10.t(r4);
    L12:
        if (r3 >= r9.size()) goto L29;
        r10.v(r9.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r9.size()) goto L36;
        this.f98340a.u(r6, r9.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r8 == false) goto L27;
        zzaa r12 = this.f98340a;
        r12.r(r6, 2);
        int r13 = 0;
        int r5 = 0;
    L20:
        if (r13 >= r7.size()) goto L22;
        r5 = r5 + ((640 - (Long.numberOfLeadingZeros(((Long) r7.get(r13)).longValue()) * 9)) >>> 6);
        r13 = r13 + 1;
        goto L20
    L22:
        r12.t(r5);
    L24:
        if (r3 >= r7.size()) goto L37;
        r12.v(((Long) r7.get(r3)).longValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r7.size()) goto L38;
        this.f98340a.u(r6, ((Long) r7.get(r3)).longValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void I(int r5, zzbl r6, Map r7) {
        Iterator r8 = r7.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        Map.Entry r3 = (Map.Entry) r8.next();
        zzaa r4 = this.f98340a;
        r4.r(r5, 2);
        r4.t(zzbm.b(r6, r3.getKey(), r3.getValue()));
        zzbm.e(r4, r6, r3.getKey(), r3.getValue());
        goto L4
    }

    public final void J(int r3, Object r4, zzcd r5) {
        zzaa r6 = this.f98340a;
        zzc r7 = (zzc) r4;
        r6.r(r3, 2);
        r6.t(r7.d(r5));
        r5.b(r7, this);
    }

    public final void K(int r3, Object r4) {
        if ((r4 instanceof zzp) == false) goto L6;
        this.f98340a.o(r3, (zzp) r4);
        return;
    L6:
        this.f98340a.n(r3, (zzbs) r4);
    }

    public final void L(int r3, int r4) {
        this.f98340a.g(r3, r4);
    }

    public final void M(int r4, List r5, boolean r6) {
        int r3 = 0;
        if ((r5 instanceof zzau) == false) goto L17;
        zzau r7 = (zzau) r5;
        if (r6 == false) goto L15;
        zzaa r8 = this.f98340a;
        r8.r(r4, 2);
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= r7.size()) goto L10;
        r7.e(r9);
        r10 = r10 + 4;
        r9 = r9 + 1;
        goto L8
    L10:
        r8.t(r10);
    L12:
        if (r3 >= r7.size()) goto L29;
        r8.h(r7.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r7.size()) goto L36;
        this.f98340a.g(r4, r7.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        zzaa r11 = this.f98340a;
        r11.r(r4, 2);
        int r12 = 0;
        int r13 = 0;
    L20:
        if (r12 >= r5.size()) goto L22;
        ((Integer) r5.get(r12)).getClass();
        r13 = r13 + 4;
        r12 = r12 + 1;
        goto L20
    L22:
        r11.t(r13);
    L24:
        if (r3 >= r5.size()) goto L37;
        r11.h(((Integer) r5.get(r3)).intValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r5.size()) goto L38;
        this.f98340a.g(r4, ((Integer) r5.get(r3)).intValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void a(int r3, long r4) {
        this.f98340a.i(r3, r4);
    }

    public final void b(int r4, List r5, boolean r6) {
        int r3 = 0;
        if ((r5 instanceof zzbk) == false) goto L17;
        zzbk r7 = (zzbk) r5;
        if (r6 == false) goto L15;
        zzaa r8 = this.f98340a;
        r8.r(r4, 2);
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= r7.size()) goto L10;
        r7.e(r9);
        r10 = r10 + 8;
        r9 = r9 + 1;
        goto L8
    L10:
        r8.t(r10);
    L12:
        if (r3 >= r7.size()) goto L29;
        r8.j(r7.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r7.size()) goto L36;
        this.f98340a.i(r4, r7.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        zzaa r11 = this.f98340a;
        r11.r(r4, 2);
        int r12 = 0;
        int r13 = 0;
    L20:
        if (r12 >= r5.size()) goto L22;
        ((Long) r5.get(r12)).getClass();
        r13 = r13 + 8;
        r12 = r12 + 1;
        goto L20
    L22:
        r11.t(r13);
    L24:
        if (r3 >= r5.size()) goto L37;
        r11.j(((Long) r5.get(r3)).longValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r5.size()) goto L38;
        this.f98340a.i(r4, ((Long) r5.get(r3)).longValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void c(int r3, int r4) {
        int r5 = r4 + r4;
        int r6 = (r4 >> 31) ^ r5;
        this.f98340a.s(r3, r6);
    }

    public final void d(int r5, List r6, boolean r7) {
        int r3 = 0;
        if ((r6 instanceof zzau) == false) goto L17;
        zzau r8 = (zzau) r6;
        if (r7 == false) goto L15;
        zzaa r9 = this.f98340a;
        r9.r(r5, 2);
        int r10 = 0;
        int r4 = 0;
    L8:
        if (r10 >= r8.size()) goto L10;
        int r11 = r8.e(r10);
        r4 = r4 + ((352 - (Integer.numberOfLeadingZeros((r11 >> 31) ^ (r11 + r11)) * 9)) >>> 6);
        r10 = r10 + 1;
        goto L8
    L10:
        r9.t(r4);
    L12:
        if (r3 >= r8.size()) goto L29;
        int r12 = r8.e(r3);
        r9.t((r12 >> 31) ^ (r12 + r12));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r8.size()) goto L36;
        zzaa r13 = this.f98340a;
        int r14 = r8.e(r3);
        r13.s(r5, (r14 >> 31) ^ (r14 + r14));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r7 == false) goto L27;
        zzaa r15 = this.f98340a;
        r15.r(r5, 2);
        int r16 = 0;
        int r17 = 0;
    L20:
        if (r16 >= r6.size()) goto L22;
        int r18 = ((Integer) r6.get(r16)).intValue();
        r17 = r17 + ((352 - (Integer.numberOfLeadingZeros((r18 >> 31) ^ (r18 + r18)) * 9)) >>> 6);
        r16 = r16 + 1;
        goto L20
    L22:
        r15.t(r17);
    L24:
        if (r3 >= r6.size()) goto L37;
        int r19 = ((Integer) r6.get(r3)).intValue();
        r15.t((r19 >> 31) ^ (r19 + r19));
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r6.size()) goto L38;
        zzaa r20 = this.f98340a;
        int r21 = ((Integer) r6.get(r3)).intValue();
        r20.s(r5, (r21 >> 31) ^ (r21 + r21));
        r3 = r3 + 1;
        goto L27
    }

    public final void e(int r4, long r5) {
        long r3 = r5 + r5;
        long r6 = (r5 >> 63) ^ r3;
        this.f98340a.u(r4, r6);
    }

    public final void f(int r9, List r10, boolean r11) {
        int r3 = 0;
        if ((r10 instanceof zzbk) == false) goto L17;
        zzbk r12 = (zzbk) r10;
        if (r11 == false) goto L15;
        zzaa r13 = this.f98340a;
        r13.r(r9, 2);
        int r14 = 0;
        int r4 = 0;
    L8:
        if (r14 >= r12.size()) goto L10;
        long r5 = r12.e(r14);
        r4 = r4 + ((640 - (Long.numberOfLeadingZeros((r5 >> 63) ^ (r5 + r5)) * 9)) >>> 6);
        r14 = r14 + 1;
        goto L8
    L10:
        r13.t(r4);
    L12:
        if (r3 >= r12.size()) goto L29;
        long r6 = r12.e(r3);
        r13.v((r6 >> 63) ^ (r6 + r6));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r12.size()) goto L36;
        zzaa r15 = this.f98340a;
        long r7 = r12.e(r3);
        r15.u(r9, (r7 >> 63) ^ (r7 + r7));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r11 == false) goto L27;
        zzaa r16 = this.f98340a;
        r16.r(r9, 2);
        int r17 = 0;
        int r8 = 0;
    L20:
        if (r17 >= r10.size()) goto L22;
        long r18 = ((Long) r10.get(r17)).longValue();
        r8 = r8 + ((640 - (Long.numberOfLeadingZeros((r18 >> 63) ^ (r18 + r18)) * 9)) >>> 6);
        r17 = r17 + 1;
        goto L20
    L22:
        r16.t(r8);
    L24:
        if (r3 >= r10.size()) goto L37;
        long r19 = ((Long) r10.get(r3)).longValue();
        r16.v((r19 >> 63) ^ (r19 + r19));
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r10.size()) goto L38;
        zzaa r110 = this.f98340a;
        long r20 = ((Long) r10.get(r3)).longValue();
        r110.u(r9, (r20 >> 63) ^ (r20 + r20));
        r3 = r3 + 1;
        goto L27
    }

    public final void g(int r3) {
        this.f98340a.r(r3, 3);
    }

    public final void h(int r3, String r4) {
        this.f98340a.p(r3, r4);
    }

    public final void i(int r5, List r6) {
        int r3 = 0;
        if ((r6 instanceof zzbh) == false) goto L13;
        zzbh r4 = (zzbh) r6;
    L6:
        if (r3 >= r6.size()) goto L15;
        Object r7 = r4.zzb();
        if ((r7 instanceof String) == false) goto L10;
        this.f98340a.p(r5, (String) r7);
    L11:
        r3 = r3 + 1;
        goto L6
    L10:
        this.f98340a.e(r5, (zzp) r7);
        goto L11
    L15:
        return;
    L13:
        if (r3 >= r6.size()) goto L20;
        this.f98340a.p(r5, (String) r6.get(r3));
        r3 = r3 + 1;
        goto L13
    }

    public final void j(int r3, int r4) {
        this.f98340a.s(r3, r4);
    }

    public final void k(int r4, List r5, boolean r6) {
        int r3 = 0;
        if ((r5 instanceof zzau) == false) goto L17;
        zzau r7 = (zzau) r5;
        if (r6 == false) goto L15;
        zzaa r8 = this.f98340a;
        r8.r(r4, 2);
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= r7.size()) goto L10;
        r10 = r10 + ((352 - (Integer.numberOfLeadingZeros(r7.e(r9)) * 9)) >>> 6);
        r9 = r9 + 1;
        goto L8
    L10:
        r8.t(r10);
    L12:
        if (r3 >= r7.size()) goto L29;
        r8.t(r7.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r7.size()) goto L36;
        this.f98340a.s(r4, r7.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        zzaa r11 = this.f98340a;
        r11.r(r4, 2);
        int r12 = 0;
        int r13 = 0;
    L20:
        if (r12 >= r5.size()) goto L22;
        r13 = r13 + ((352 - (Integer.numberOfLeadingZeros(((Integer) r5.get(r12)).intValue()) * 9)) >>> 6);
        r12 = r12 + 1;
        goto L20
    L22:
        r11.t(r13);
    L24:
        if (r3 >= r5.size()) goto L37;
        r11.t(((Integer) r5.get(r3)).intValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r5.size()) goto L38;
        this.f98340a.s(r4, ((Integer) r5.get(r3)).intValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void l(int r3, long r4) {
        this.f98340a.u(r3, r4);
    }

    public final void m(int r6, List r7, boolean r8) {
        int r3 = 0;
        if ((r7 instanceof zzbk) == false) goto L17;
        zzbk r9 = (zzbk) r7;
        if (r8 == false) goto L15;
        zzaa r10 = this.f98340a;
        r10.r(r6, 2);
        int r11 = 0;
        int r4 = 0;
    L8:
        if (r11 >= r9.size()) goto L10;
        r4 = r4 + ((640 - (Long.numberOfLeadingZeros(r9.e(r11)) * 9)) >>> 6);
        r11 = r11 + 1;
        goto L8
    L10:
        r10.t(r4);
    L12:
        if (r3 >= r9.size()) goto L29;
        r10.v(r9.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r9.size()) goto L36;
        this.f98340a.u(r6, r9.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r8 == false) goto L27;
        zzaa r12 = this.f98340a;
        r12.r(r6, 2);
        int r13 = 0;
        int r5 = 0;
    L20:
        if (r13 >= r7.size()) goto L22;
        r5 = r5 + ((640 - (Long.numberOfLeadingZeros(((Long) r7.get(r13)).longValue()) * 9)) >>> 6);
        r13 = r13 + 1;
        goto L20
    L22:
        r12.t(r5);
    L24:
        if (r3 >= r7.size()) goto L37;
        r12.v(((Long) r7.get(r3)).longValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r7.size()) goto L38;
        this.f98340a.u(r6, ((Long) r7.get(r3)).longValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void o(int r3, boolean r4) {
        this.f98340a.c(r3, r4);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void p(int r4, List r5, boolean r6) {
        int r3 = 0;
        if ((r5 instanceof zzg) == false) goto L17;
        zzg r7 = (zzg) r5;
        if (r6 == false) goto L15;
        zzaa r8 = this.f98340a;
        r8.r(r4, 2);
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= r7.size()) goto L10;
        r7.f(r9);
        r10 = r10 + 1;
        r9 = r9 + 1;
        goto L8
    L10:
        r8.t(r10);
    L12:
        if (r3 >= r7.size()) goto L29;
        r8.b(r7.f(r3) ? 1 : 0);
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r7.size()) goto L36;
        this.f98340a.c(r4, r7.f(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        zzaa r11 = this.f98340a;
        r11.r(r4, 2);
        int r12 = 0;
        int r13 = 0;
    L20:
        if (r12 >= r5.size()) goto L22;
        ((Boolean) r5.get(r12)).getClass();
        r13 = r13 + 1;
        r12 = r12 + 1;
        goto L20
    L22:
        r11.t(r13);
    L24:
        if (r3 >= r5.size()) goto L37;
        r11.b(((Boolean) r5.get(r3)).booleanValue() ? 1 : 0);
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r5.size()) goto L38;
        this.f98340a.c(r4, ((Boolean) r5.get(r3)).booleanValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void q(int r3, zzp r4) {
        this.f98340a.e(r3, r4);
    }

    public final void r(int r4, List r5) {
        int r3 = 0;
    L4:
        if (r3 >= r5.size()) goto L6;
        this.f98340a.e(r4, (zzp) r5.get(r3));
        r3 = r3 + 1;
        goto L4
    }

    public final void s(int r3, double r4) {
        this.f98340a.i(r3, Double.doubleToRawLongBits(r4));
    }

    public final void t(int r4, List r5, boolean r6) {
        int r3 = 0;
        if ((r5 instanceof zzac) == false) goto L17;
        zzac r7 = (zzac) r5;
        if (r6 == false) goto L15;
        zzaa r8 = this.f98340a;
        r8.r(r4, 2);
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= r7.size()) goto L10;
        r7.e(r9);
        r10 = r10 + 8;
        r9 = r9 + 1;
        goto L8
    L10:
        r8.t(r10);
    L12:
        if (r3 >= r7.size()) goto L29;
        r8.j(Double.doubleToRawLongBits(r7.e(r3)));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r7.size()) goto L36;
        this.f98340a.i(r4, Double.doubleToRawLongBits(r7.e(r3)));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        zzaa r11 = this.f98340a;
        r11.r(r4, 2);
        int r12 = 0;
        int r13 = 0;
    L20:
        if (r12 >= r5.size()) goto L22;
        ((Double) r5.get(r12)).getClass();
        r13 = r13 + 8;
        r12 = r12 + 1;
        goto L20
    L22:
        r11.t(r13);
    L24:
        if (r3 >= r5.size()) goto L37;
        r11.j(Double.doubleToRawLongBits(((Double) r5.get(r3)).doubleValue()));
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r5.size()) goto L38;
        this.f98340a.i(r4, Double.doubleToRawLongBits(((Double) r5.get(r3)).doubleValue()));
        r3 = r3 + 1;
        goto L27
    }

    public final void u(int r3) {
        this.f98340a.r(r3, 4);
    }

    public final void v(int r3, int r4) {
        this.f98340a.k(r3, r4);
    }

    public final void w(int r6, List r7, boolean r8) {
        int r3 = 0;
        if ((r7 instanceof zzau) == false) goto L17;
        zzau r9 = (zzau) r7;
        if (r8 == false) goto L15;
        zzaa r10 = this.f98340a;
        r10.r(r6, 2);
        int r11 = 0;
        int r4 = 0;
    L8:
        if (r11 >= r9.size()) goto L10;
        r4 = r4 + ((640 - (Long.numberOfLeadingZeros(r9.e(r11)) * 9)) >>> 6);
        r11 = r11 + 1;
        goto L8
    L10:
        r10.t(r4);
    L12:
        if (r3 >= r9.size()) goto L29;
        r10.l(r9.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r9.size()) goto L36;
        this.f98340a.k(r6, r9.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r8 == false) goto L27;
        zzaa r12 = this.f98340a;
        r12.r(r6, 2);
        int r13 = 0;
        int r5 = 0;
    L20:
        if (r13 >= r7.size()) goto L22;
        r5 = r5 + ((640 - (Long.numberOfLeadingZeros(((Integer) r7.get(r13)).intValue()) * 9)) >>> 6);
        r13 = r13 + 1;
        goto L20
    L22:
        r12.t(r5);
    L24:
        if (r3 >= r7.size()) goto L37;
        r12.l(((Integer) r7.get(r3)).intValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r7.size()) goto L38;
        this.f98340a.k(r6, ((Integer) r7.get(r3)).intValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void x(int r3, int r4) {
        this.f98340a.g(r3, r4);
    }

    public final void y(int r4, List r5, boolean r6) {
        int r3 = 0;
        if ((r5 instanceof zzau) == false) goto L17;
        zzau r7 = (zzau) r5;
        if (r6 == false) goto L15;
        zzaa r8 = this.f98340a;
        r8.r(r4, 2);
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= r7.size()) goto L10;
        r7.e(r9);
        r10 = r10 + 4;
        r9 = r9 + 1;
        goto L8
    L10:
        r8.t(r10);
    L12:
        if (r3 >= r7.size()) goto L29;
        r8.h(r7.e(r3));
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r7.size()) goto L36;
        this.f98340a.g(r4, r7.e(r3));
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        zzaa r11 = this.f98340a;
        r11.r(r4, 2);
        int r12 = 0;
        int r13 = 0;
    L20:
        if (r12 >= r5.size()) goto L22;
        ((Integer) r5.get(r12)).getClass();
        r13 = r13 + 4;
        r12 = r12 + 1;
        goto L20
    L22:
        r11.t(r13);
    L24:
        if (r3 >= r5.size()) goto L37;
        r11.h(((Integer) r5.get(r3)).intValue());
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r5.size()) goto L38;
        this.f98340a.g(r4, ((Integer) r5.get(r3)).intValue());
        r3 = r3 + 1;
        goto L27
    }

    public final void z(int r3, long r4) {
        this.f98340a.i(r3, r4);
    }
}
