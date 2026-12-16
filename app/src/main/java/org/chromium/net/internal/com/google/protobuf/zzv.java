package org.chromium.net.internal.com.google.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzu f98555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f98556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f98557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f98558d;

    private zzv(zzu r3) {
        this.f98558d = 0;
        byte[] r4 = zzay.f98393a;
        this.f98555a = r3;
        r3.f98554d = this;
    }

    public static zzv Q(zzu r3) {
        Object r4 = r3.f98554d;
        if (r4 == null) goto L7;
        return (zzv) r4;
    L7:
        return new zzv(r3);
    }

    private final Object q(zzda r3, Class r4, zzag r5) {
        zzda r6 = zzda.f98487c;
        switch(r3.ordinal()) {
            case 0: goto L39;
            case 1: goto L37;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L31;
            case 5: goto L29;
            case 6: goto L27;
            case 7: goto L25;
            case 8: goto L23;
            case 9: goto L5;
            case 10: goto L20;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L15;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            default: goto L5;
        };
    L20:
        v(2);
        return r(zzca.a().b(r4), r5);
    L5:
        throw new IllegalArgumentException("unsupported field type.");
    L7:
        return Long.valueOf(L());
    L9:
        return Integer.valueOf(G());
    L11:
        return Long.valueOf(K());
    L13:
        return Integer.valueOf(F());
    L15:
        return Integer.valueOf(C());
    L17:
        return Integer.valueOf(H());
    L19:
        return P();
    L23:
        return O();
    L25:
        return Boolean.valueOf(o());
    L27:
        return Integer.valueOf(D());
    L29:
        return Long.valueOf(I());
    L31:
        return Integer.valueOf(E());
    L33:
        return Long.valueOf(M());
    L35:
        return Long.valueOf(J());
    L37:
        return Float.valueOf(z());
    L39:
        return Double.valueOf(y());
    }

    private final Object r(zzcd r3, zzag r4) {
        Object r5 = r3.zzc();
        t(r5, r3, r4);
        r3.zzd(r5);
        return r5;
    }

    private final void s(Object r4, zzcd r5, zzag r6) {
        zzu r3 = this.f98555a;
        r3.h();
        int r7 = this.f98557c;
        this.f98557c = ((this.f98556b >>> 3) << 3) | 4;
        r3.f98552b++;
        r5.a(r4, this, r6);     // Catch: Throwable -> L9
        if (this.f98556b != this.f98557c) goto L8;
        this.f98555a.f98552b--;
        this.f98557c = r7;
        return;
    L8:
        throw new zzbe("Failed to parse the message.");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.f98555a.f98552b--;
        this.f98557c = r7;
        throw th;
    }

    private final void t(Object r4, zzcd r5, zzag r6) {
        zzu r3 = this.f98555a;
        int r7 = r3.u();
        r3.h();
        int r8 = r3.n(r7);
        r3.f98551a++;
        r5.a(r4, this, r6);
        r3.b(0);
        r3.f98551a--;
        r3.c(r8);
    }

    private final void u(int r3) {
        if (this.f98555a.m() != r3) goto L6;
        return;
    L6:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private final void v(int r3) {
        if ((this.f98556b & 7) != r3) goto L6;
        return;
    L6:
        throw new zzbd("Protocol message tag had invalid wire type.");
    }

    private static final void w(int r3) {
        if ((r3 & 3) != 0) goto L6;
        return;
    L6:
        throw new zzbe("Failed to parse the message.");
    }

    private static final void x(int r3) {
        if ((r3 & 7) != 0) goto L6;
        return;
    L6:
        throw new zzbe("Failed to parse the message.");
    }

    public final int A() {
        int r3 = this.f98558d;
        if (r3 == 0) goto L5;
        this.f98556b = r3;
        this.f98558d = 0;
    L6:
        if (r3 != 0) goto L8;
        return Integer.MAX_VALUE;
    L8:
        if (r3 != this.f98557c) goto L11;
        return Integer.MAX_VALUE;
    L11:
        return r3 >>> 3;
    L5:
        r3 = this.f98555a.t();
        this.f98556b = r3;
        goto L6
    }

    public final int B() {
        return this.f98556b;
    }

    public final int C() {
        v(0);
        return this.f98555a.o();
    }

    public final int D() {
        v(5);
        return this.f98555a.p();
    }

    public final int E() {
        v(0);
        return this.f98555a.q();
    }

    public final int F() {
        v(5);
        return this.f98555a.r();
    }

    public final int G() {
        v(0);
        return this.f98555a.s();
    }

    public final int H() {
        v(0);
        return this.f98555a.u();
    }

    public final long I() {
        v(1);
        return this.f98555a.v();
    }

    public final long J() {
        v(0);
        return this.f98555a.w();
    }

    public final long K() {
        v(1);
        return this.f98555a.x();
    }

    public final long L() {
        v(0);
        return this.f98555a.y();
    }

    public final long M() {
        v(0);
        return this.f98555a.z();
    }

    public final String N() {
        v(2);
        return this.f98555a.A();
    }

    public final String O() {
        v(2);
        return this.f98555a.B();
    }

    public final zzp P() {
        v(2);
        return this.f98555a.a();
    }

    public final void R(Object r3, zzcd r4, zzag r5) {
        v(3);
        s(r3, r4, r5);
    }

    public final void S(Object r3, zzcd r4, zzag r5) {
        v(2);
        t(r3, r4, r5);
    }

    public final void T(List r4) {
        if ((r4 instanceof zzg) == false) goto L20;
        zzg r3 = (zzg) r4;
        int r5 = this.f98556b & 7;
        if (r5 == 0) goto L14;
        if (r5 != 2) goto L13;
        zzu r6 = this.f98555a;
        int r7 = r6.u();
        int r8 = r6.m() + r7;
    L8:
        r3.e(r6.e());
        if (r6.m() < r8) goto L8;
        u(r8);
        return;
    L13:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L14:
        zzu r9 = this.f98555a;
        r3.e(r9.e());
        if (r9.d() == true) goto L47;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
    L35:
        this.f98558d = r10;
        return;
    L47:
        return;
    L20:
        int r11 = this.f98556b & 7;
        if (r11 == 0) goto L30;
        if (r11 != 2) goto L29;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        int r14 = r12.m() + r13;
    L24:
        r4.add(Boolean.valueOf(r12.e()));
        if (r12.m() < r14) goto L24;
        u(r14);
        return;
    L29:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L30:
        zzu r15 = this.f98555a;
        r4.add(Boolean.valueOf(r15.e()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L30;
        r10 = r16;
        goto L35
    }

    public final void U(List r3) {
        if ((this.f98556b & 7) != 2) goto L12;
    L4:
        r3.add(P());
        zzu r4 = this.f98555a;
        if (r4.d() == true) goto L6;
        int r5 = r4.t();
        if (r5 == this.f98556b) goto L4;
        this.f98558d = r5;
        return;
    L6:
        return;
    L12:
        throw new zzbd("Protocol message tag had invalid wire type.");
    }

    public final void V(List r6) {
        if ((r6 instanceof zzac) == false) goto L19;
        zzac r3 = (zzac) r6;
        int r7 = this.f98556b & 7;
        if (r7 == 1) goto L13;
        if (r7 != 2) goto L12;
        zzu r8 = this.f98555a;
        int r4 = r8.u();
        x(r4);
        int r5 = r8.m() + r4;
    L8:
        r3.f(r8.k());
        if (r8.m() < r5) goto L8;
        return;
    L12:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L13:
        zzu r9 = this.f98555a;
        r3.f(r9.k());
        if (r9.d() == true) goto L46;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L13;
    L33:
        this.f98558d = r10;
        return;
    L46:
        return;
    L19:
        int r11 = this.f98556b & 7;
        if (r11 == 1) goto L28;
        if (r11 != 2) goto L27;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        x(r13);
        int r14 = r12.m() + r13;
    L23:
        r6.add(Double.valueOf(r12.k()));
        if (r12.m() < r14) goto L23;
        return;
    L27:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L28:
        zzu r15 = this.f98555a;
        r6.add(Double.valueOf(r15.k()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L28;
        r10 = r16;
        goto L33
    }

    public final void W(List r4) {
        if ((r4 instanceof zzau) == false) goto L20;
        zzau r3 = (zzau) r4;
        int r5 = this.f98556b & 7;
        if (r5 == 0) goto L14;
        if (r5 != 2) goto L13;
        zzu r6 = this.f98555a;
        int r7 = r6.u();
        int r8 = r6.m() + r7;
    L8:
        r3.f(r6.o());
        if (r6.m() < r8) goto L8;
        u(r8);
        return;
    L13:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L14:
        zzu r9 = this.f98555a;
        r3.f(r9.o());
        if (r9.d() == true) goto L47;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
    L35:
        this.f98558d = r10;
        return;
    L47:
        return;
    L20:
        int r11 = this.f98556b & 7;
        if (r11 == 0) goto L30;
        if (r11 != 2) goto L29;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        int r14 = r12.m() + r13;
    L24:
        r4.add(Integer.valueOf(r12.o()));
        if (r12.m() < r14) goto L24;
        u(r14);
        return;
    L29:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L30:
        zzu r15 = this.f98555a;
        r4.add(Integer.valueOf(r15.o()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L30;
        r10 = r16;
        goto L35
    }

    public final void X(List r7) {
        if ((r7 instanceof zzau) == false) goto L19;
        zzau r3 = (zzau) r7;
        int r8 = this.f98556b & 7;
        if (r8 == 2) goto L15;
        if (r8 != 5) goto L14;
    L7:
        zzu r9 = this.f98555a;
        r3.f(r9.p());
        if (r9.d() == true) goto L34;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L7;
    L27:
        this.f98558d = r10;
        return;
    L34:
        return;
    L14:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L15:
        zzu r4 = this.f98555a;
        int r11 = r4.u();
        w(r11);
        int r5 = r4.m() + r11;
    L16:
        r3.f(r4.p());
        if (r4.m() < r5) goto L16;
        return;
    L19:
        int r6 = this.f98556b & 7;
        if (r6 == 2) goto L31;
        if (r6 != 5) goto L30;
    L22:
        zzu r12 = this.f98555a;
        r7.add(Integer.valueOf(r12.p()));
        if (r12.d() == true) goto L46;
        int r13 = r12.t();
        if (r13 == this.f98556b) goto L22;
        r10 = r13;
        goto L27
    L46:
        return;
    L30:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L31:
        zzu r14 = this.f98555a;
        int r15 = r14.u();
        w(r15);
        int r16 = r14.m() + r15;
    L32:
        r7.add(Integer.valueOf(r14.p()));
        if (r14.m() < r16) goto L32;
    }

    public final void a(List r6) {
        if ((r6 instanceof zzbk) == false) goto L19;
        zzbk r3 = (zzbk) r6;
        int r7 = this.f98556b & 7;
        if (r7 == 1) goto L13;
        if (r7 != 2) goto L12;
        zzu r8 = this.f98555a;
        int r4 = r8.u();
        x(r4);
        int r5 = r8.m() + r4;
    L8:
        r3.f(r8.v());
        if (r8.m() < r5) goto L8;
        return;
    L12:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L13:
        zzu r9 = this.f98555a;
        r3.f(r9.v());
        if (r9.d() == true) goto L46;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L13;
    L33:
        this.f98558d = r10;
        return;
    L46:
        return;
    L19:
        int r11 = this.f98556b & 7;
        if (r11 == 1) goto L28;
        if (r11 != 2) goto L27;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        x(r13);
        int r14 = r12.m() + r13;
    L23:
        r6.add(Long.valueOf(r12.v()));
        if (r12.m() < r14) goto L23;
        return;
    L27:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L28:
        zzu r15 = this.f98555a;
        r6.add(Long.valueOf(r15.v()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L28;
        r10 = r16;
        goto L33
    }

    public final void b(List r7) {
        if ((r7 instanceof zzan) == false) goto L19;
        zzan r3 = (zzan) r7;
        int r8 = this.f98556b & 7;
        if (r8 == 2) goto L15;
        if (r8 != 5) goto L14;
    L7:
        zzu r9 = this.f98555a;
        r3.f(r9.l());
        if (r9.d() == true) goto L34;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L7;
    L27:
        this.f98558d = r10;
        return;
    L34:
        return;
    L14:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L15:
        zzu r4 = this.f98555a;
        int r11 = r4.u();
        w(r11);
        int r5 = r4.m() + r11;
    L16:
        r3.f(r4.l());
        if (r4.m() < r5) goto L16;
        return;
    L19:
        int r6 = this.f98556b & 7;
        if (r6 == 2) goto L31;
        if (r6 != 5) goto L30;
    L22:
        zzu r12 = this.f98555a;
        r7.add(Float.valueOf(r12.l()));
        if (r12.d() == true) goto L46;
        int r13 = r12.t();
        if (r13 == this.f98556b) goto L22;
        r10 = r13;
        goto L27
    L46:
        return;
    L30:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L31:
        zzu r14 = this.f98555a;
        int r15 = r14.u();
        w(r15);
        int r16 = r14.m() + r15;
    L32:
        r7.add(Float.valueOf(r14.l()));
        if (r14.m() < r16) goto L32;
    }

    public final void c(List r4, zzcd r5, zzag r6) {
        int r3 = this.f98556b;
        if ((r3 & 7) != 3) goto L14;
    L4:
        Object r7 = r5.zzc();
        s(r7, r5, r6);
        r5.zzd(r7);
        r4.add(r7);
        zzu r8 = this.f98555a;
        if (r8.d() == true) goto L19;
        if (this.f98558d != 0) goto L20;
        int r9 = r8.t();
        if (r9 == r3) goto L4;
        this.f98558d = r9;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw new zzbd("Protocol message tag had invalid wire type.");
    }

    public final void d(List r4) {
        if ((r4 instanceof zzau) == false) goto L20;
        zzau r3 = (zzau) r4;
        int r5 = this.f98556b & 7;
        if (r5 == 0) goto L14;
        if (r5 != 2) goto L13;
        zzu r6 = this.f98555a;
        int r7 = r6.u();
        int r8 = r6.m() + r7;
    L8:
        r3.f(r6.q());
        if (r6.m() < r8) goto L8;
        u(r8);
        return;
    L13:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L14:
        zzu r9 = this.f98555a;
        r3.f(r9.q());
        if (r9.d() == true) goto L47;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
    L35:
        this.f98558d = r10;
        return;
    L47:
        return;
    L20:
        int r11 = this.f98556b & 7;
        if (r11 == 0) goto L30;
        if (r11 != 2) goto L29;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        int r14 = r12.m() + r13;
    L24:
        r4.add(Integer.valueOf(r12.q()));
        if (r12.m() < r14) goto L24;
        u(r14);
        return;
    L29:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L30:
        zzu r15 = this.f98555a;
        r4.add(Integer.valueOf(r15.q()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L30;
        r10 = r16;
        goto L35
    }

    public final void e(List r6) {
        if ((r6 instanceof zzbk) == false) goto L20;
        zzbk r3 = (zzbk) r6;
        int r7 = this.f98556b & 7;
        if (r7 == 0) goto L14;
        if (r7 != 2) goto L13;
        zzu r8 = this.f98555a;
        int r4 = r8.u();
        int r5 = r8.m() + r4;
    L8:
        r3.f(r8.w());
        if (r8.m() < r5) goto L8;
        u(r5);
        return;
    L13:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L14:
        zzu r9 = this.f98555a;
        r3.f(r9.w());
        if (r9.d() == true) goto L47;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
    L35:
        this.f98558d = r10;
        return;
    L47:
        return;
    L20:
        int r11 = this.f98556b & 7;
        if (r11 == 0) goto L30;
        if (r11 != 2) goto L29;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        int r14 = r12.m() + r13;
    L24:
        r6.add(Long.valueOf(r12.w()));
        if (r12.m() < r14) goto L24;
        u(r14);
        return;
    L29:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L30:
        zzu r15 = this.f98555a;
        r6.add(Long.valueOf(r15.w()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L30;
        r10 = r16;
        goto L35
    }

    public final void f(Map r10, zzbl r11, zzag r12) {
        v(2);
        zzu r3 = this.f98555a;
        int r4 = r3.n(r3.u());
        Object r5 = r11.f98424d;
        Object r6 = r11.f98422b;
        Object r7 = r5;
    L33:
        int r8 = A();     // Catch: Throwable -> L16
        if (r8 == Integer.MAX_VALUE) goto L28;
        if (r3.d() == true) goto L28;
        if (r8 != 1) goto L10;
        r6 = q(r11.f98421a, null, null);     // Catch: Throwable -> L16 zzbd -> L18
        goto L33
    L10:
        if (r8 == 2) goto L20;
    L18:
        e = move-exception;
        if (p() == true) goto L33;
        throw new zzbe("Unable to parse map entry.", e);     // Catch: Throwable -> L16
    L12:
        if (p() == true) goto L33;
        throw new zzbe("Unable to parse map entry.");     // Catch: Throwable -> L16 zzbd -> L18
    L20:
        r7 = q(r11.f98423c, r5.getClass(), r12);     // Catch: Throwable -> L16 zzbd -> L18
    L28:
        r10.put(r6, r7);     // Catch: Throwable -> L16
        this.f98555a.c(r4);
        return;
    L16:
        th = move-exception;
        this.f98555a.c(r4);
        throw th;
    }

    public final void g(List r4, zzcd r5, zzag r6) {
        int r3 = this.f98556b;
        if ((r3 & 7) != 2) goto L14;
    L4:
        r4.add(r(r5, r6));
        zzu r7 = this.f98555a;
        if (r7.d() == true) goto L19;
        if (this.f98558d != 0) goto L20;
        int r8 = r7.t();
        if (r8 == r3) goto L4;
        this.f98558d = r8;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw new zzbd("Protocol message tag had invalid wire type.");
    }

    public final void h(List r7) {
        if ((r7 instanceof zzau) == false) goto L19;
        zzau r3 = (zzau) r7;
        int r8 = this.f98556b & 7;
        if (r8 == 2) goto L15;
        if (r8 != 5) goto L14;
    L7:
        zzu r9 = this.f98555a;
        r3.f(r9.r());
        if (r9.d() == true) goto L34;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L7;
    L27:
        this.f98558d = r10;
        return;
    L34:
        return;
    L14:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L15:
        zzu r4 = this.f98555a;
        int r11 = r4.u();
        w(r11);
        int r5 = r4.m() + r11;
    L16:
        r3.f(r4.r());
        if (r4.m() < r5) goto L16;
        return;
    L19:
        int r6 = this.f98556b & 7;
        if (r6 == 2) goto L31;
        if (r6 != 5) goto L30;
    L22:
        zzu r12 = this.f98555a;
        r7.add(Integer.valueOf(r12.r()));
        if (r12.d() == true) goto L46;
        int r13 = r12.t();
        if (r13 == this.f98556b) goto L22;
        r10 = r13;
        goto L27
    L46:
        return;
    L30:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L31:
        zzu r14 = this.f98555a;
        int r15 = r14.u();
        w(r15);
        int r16 = r14.m() + r15;
    L32:
        r7.add(Integer.valueOf(r14.r()));
        if (r14.m() < r16) goto L32;
    }

    public final void i(List r6) {
        if ((r6 instanceof zzbk) == false) goto L19;
        zzbk r3 = (zzbk) r6;
        int r7 = this.f98556b & 7;
        if (r7 == 1) goto L13;
        if (r7 != 2) goto L12;
        zzu r8 = this.f98555a;
        int r4 = r8.u();
        x(r4);
        int r5 = r8.m() + r4;
    L8:
        r3.f(r8.x());
        if (r8.m() < r5) goto L8;
        return;
    L12:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L13:
        zzu r9 = this.f98555a;
        r3.f(r9.x());
        if (r9.d() == true) goto L46;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L13;
    L33:
        this.f98558d = r10;
        return;
    L46:
        return;
    L19:
        int r11 = this.f98556b & 7;
        if (r11 == 1) goto L28;
        if (r11 != 2) goto L27;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        x(r13);
        int r14 = r12.m() + r13;
    L23:
        r6.add(Long.valueOf(r12.x()));
        if (r12.m() < r14) goto L23;
        return;
    L27:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L28:
        zzu r15 = this.f98555a;
        r6.add(Long.valueOf(r15.x()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L28;
        r10 = r16;
        goto L33
    }

    public final void j(List r4) {
        if ((r4 instanceof zzau) == false) goto L20;
        zzau r3 = (zzau) r4;
        int r5 = this.f98556b & 7;
        if (r5 == 0) goto L14;
        if (r5 != 2) goto L13;
        zzu r6 = this.f98555a;
        int r7 = r6.u();
        int r8 = r6.m() + r7;
    L8:
        r3.f(r6.s());
        if (r6.m() < r8) goto L8;
        u(r8);
        return;
    L13:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L14:
        zzu r9 = this.f98555a;
        r3.f(r9.s());
        if (r9.d() == true) goto L47;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
    L35:
        this.f98558d = r10;
        return;
    L47:
        return;
    L20:
        int r11 = this.f98556b & 7;
        if (r11 == 0) goto L30;
        if (r11 != 2) goto L29;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        int r14 = r12.m() + r13;
    L24:
        r4.add(Integer.valueOf(r12.s()));
        if (r12.m() < r14) goto L24;
        u(r14);
        return;
    L29:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L30:
        zzu r15 = this.f98555a;
        r4.add(Integer.valueOf(r15.s()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L30;
        r10 = r16;
        goto L35
    }

    public final void k(List r6) {
        if ((r6 instanceof zzbk) == false) goto L20;
        zzbk r3 = (zzbk) r6;
        int r7 = this.f98556b & 7;
        if (r7 == 0) goto L14;
        if (r7 != 2) goto L13;
        zzu r8 = this.f98555a;
        int r4 = r8.u();
        int r5 = r8.m() + r4;
    L8:
        r3.f(r8.y());
        if (r8.m() < r5) goto L8;
        u(r5);
        return;
    L13:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L14:
        zzu r9 = this.f98555a;
        r3.f(r9.y());
        if (r9.d() == true) goto L47;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
    L35:
        this.f98558d = r10;
        return;
    L47:
        return;
    L20:
        int r11 = this.f98556b & 7;
        if (r11 == 0) goto L30;
        if (r11 != 2) goto L29;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        int r14 = r12.m() + r13;
    L24:
        r6.add(Long.valueOf(r12.y()));
        if (r12.m() < r14) goto L24;
        u(r14);
        return;
    L29:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L30:
        zzu r15 = this.f98555a;
        r6.add(Long.valueOf(r15.y()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L30;
        r10 = r16;
        goto L35
    }

    public final void l(List r3, boolean r4) {
        if ((this.f98556b & 7) != 2) goto L26;
        if ((r3 instanceof zzbh) == false) goto L14;
        if (r4 == true) goto L14;
        zzbh r5 = (zzbh) r3;
    L9:
        P();
        r5.zza();
        zzu r6 = this.f98555a;
        if (r6.d() == true) goto L19;
        int r7 = r6.t();
        if (r7 == this.f98556b) goto L9;
    L23:
        this.f98558d = r7;
        return;
    L19:
        return;
    L14:
        if (r4 == false) goto L16;
        String r8 = O();
    L17:
        r3.add(r8);
        zzu r9 = this.f98555a;
        if (r9.d() == true) goto L34;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
        r7 = r10;
        goto L23
    L34:
        return;
    L16:
        r8 = N();
        goto L17
    L26:
        throw new zzbd("Protocol message tag had invalid wire type.");
    }

    public final void m(List r4) {
        if ((r4 instanceof zzau) == false) goto L20;
        zzau r3 = (zzau) r4;
        int r5 = this.f98556b & 7;
        if (r5 == 0) goto L14;
        if (r5 != 2) goto L13;
        zzu r6 = this.f98555a;
        int r7 = r6.u();
        int r8 = r6.m() + r7;
    L8:
        r3.f(r6.u());
        if (r6.m() < r8) goto L8;
        u(r8);
        return;
    L13:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L14:
        zzu r9 = this.f98555a;
        r3.f(r9.u());
        if (r9.d() == true) goto L47;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
    L35:
        this.f98558d = r10;
        return;
    L47:
        return;
    L20:
        int r11 = this.f98556b & 7;
        if (r11 == 0) goto L30;
        if (r11 != 2) goto L29;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        int r14 = r12.m() + r13;
    L24:
        r4.add(Integer.valueOf(r12.u()));
        if (r12.m() < r14) goto L24;
        u(r14);
        return;
    L29:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L30:
        zzu r15 = this.f98555a;
        r4.add(Integer.valueOf(r15.u()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L30;
        r10 = r16;
        goto L35
    }

    public final void n(List r6) {
        if ((r6 instanceof zzbk) == false) goto L20;
        zzbk r3 = (zzbk) r6;
        int r7 = this.f98556b & 7;
        if (r7 == 0) goto L14;
        if (r7 != 2) goto L13;
        zzu r8 = this.f98555a;
        int r4 = r8.u();
        int r5 = r8.m() + r4;
    L8:
        r3.f(r8.z());
        if (r8.m() < r5) goto L8;
        u(r5);
        return;
    L13:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L14:
        zzu r9 = this.f98555a;
        r3.f(r9.z());
        if (r9.d() == true) goto L47;
        int r10 = r9.t();
        if (r10 == this.f98556b) goto L14;
    L35:
        this.f98558d = r10;
        return;
    L47:
        return;
    L20:
        int r11 = this.f98556b & 7;
        if (r11 == 0) goto L30;
        if (r11 != 2) goto L29;
        zzu r12 = this.f98555a;
        int r13 = r12.u();
        int r14 = r12.m() + r13;
    L24:
        r6.add(Long.valueOf(r12.z()));
        if (r12.m() < r14) goto L24;
        u(r14);
        return;
    L29:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L30:
        zzu r15 = this.f98555a;
        r6.add(Long.valueOf(r15.z()));
        if (r15.d() == true) goto L48;
        int r16 = r15.t();
        if (r16 == this.f98556b) goto L30;
        r10 = r16;
        goto L35
    }

    public final boolean o() {
        v(0);
        return this.f98555a.e();
    }

    public final boolean p() {
        zzu r3 = this.f98555a;
        if (r3.d() == true) goto L9;
        int r4 = this.f98556b;
        if (r4 != this.f98557c) goto L8;
        return false;
    L8:
        return r3.f(r4);
    L9:
        return false;
    }

    public final double y() {
        v(1);
        return this.f98555a.k();
    }

    public final float z() {
        v(5);
        return this.f98555a.l();
    }
}
