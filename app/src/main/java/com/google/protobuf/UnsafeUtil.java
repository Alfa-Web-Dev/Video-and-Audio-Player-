package com.google.protobuf;

import com.facebook.appevents.integrity.IntegrityManager;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
final class UnsafeUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f45432a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f45433b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f45434c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f45435d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final MemoryAccessor f45436e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f45437f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f45438g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f45439h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f45440i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f45441j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f45442k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f45443l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f45444m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f45445n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f45446o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f45447p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f45448q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f45449r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f45450s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f45451t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f45452u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f45453v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f45454w = false;

    private static final class Android32MemoryAccessor extends MemoryAccessor {
        Android32MemoryAccessor(Unsafe r3) {
            super(r3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void c(long r3, byte[] r4, long r5, long r6) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void d(byte[] r3, long r4, long r5, long r6) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean e(Object r3, long r4) {
            if (UnsafeUtil.f45454w == false) goto L7;
            return UnsafeUtil.g(r3, r4);
        L7:
            return UnsafeUtil.h(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte f(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte g(Object r3, long r4) {
            if (UnsafeUtil.f45454w == false) goto L7;
            return UnsafeUtil.c(r3, r4);
        L7:
            return UnsafeUtil.d(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double h(Object r3, long r4) {
            return Double.longBitsToDouble(l(r3, r4));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float i(Object r3, long r4) {
            return Float.intBitsToFloat(j(r3, r4));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long k(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void o(Object r3, long r4, boolean r5) {
            if (UnsafeUtil.f45454w == false) goto L6;
            UnsafeUtil.i(r3, r4, r5);
            return;
        L6:
            UnsafeUtil.j(r3, r4, r5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void p(long r3, byte r4) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void q(Object r3, long r4, byte r5) {
            if (UnsafeUtil.f45454w == false) goto L6;
            UnsafeUtil.e(r3, r4, r5);
            return;
        L6:
            UnsafeUtil.f(r3, r4, r5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void r(Object r7, long r8, double r10) {
            u(r7, r8, Double.doubleToLongBits(r10));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void s(Object r3, long r4, float r5) {
            t(r3, r4, Float.floatToIntBits(r5));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean x() {
            return false;
        }
    }

    private static final class Android64MemoryAccessor extends MemoryAccessor {
        Android64MemoryAccessor(Unsafe r3) {
            super(r3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void c(long r3, byte[] r4, long r5, long r6) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void d(byte[] r3, long r4, long r5, long r6) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean e(Object r3, long r4) {
            if (UnsafeUtil.f45454w == false) goto L7;
            return UnsafeUtil.g(r3, r4);
        L7:
            return UnsafeUtil.h(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte f(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte g(Object r3, long r4) {
            if (UnsafeUtil.f45454w == false) goto L7;
            return UnsafeUtil.c(r3, r4);
        L7:
            return UnsafeUtil.d(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double h(Object r3, long r4) {
            return Double.longBitsToDouble(l(r3, r4));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float i(Object r3, long r4) {
            return Float.intBitsToFloat(j(r3, r4));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long k(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void o(Object r3, long r4, boolean r5) {
            if (UnsafeUtil.f45454w == false) goto L6;
            UnsafeUtil.i(r3, r4, r5);
            return;
        L6:
            UnsafeUtil.j(r3, r4, r5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void p(long r3, byte r4) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void q(Object r3, long r4, byte r5) {
            if (UnsafeUtil.f45454w == false) goto L6;
            UnsafeUtil.e(r3, r4, r5);
            return;
        L6:
            UnsafeUtil.f(r3, r4, r5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void r(Object r7, long r8, double r10) {
            u(r7, r8, Double.doubleToLongBits(r10));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void s(Object r3, long r4, float r5) {
            t(r3, r4, Float.floatToIntBits(r5));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean x() {
            return false;
        }
    }

    private static final class JvmMemoryAccessor extends MemoryAccessor {
        JvmMemoryAccessor(Unsafe r3) {
            super(r3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void c(long r10, byte[] r12, long r13, long r15) {
            this.f45455a.copyMemory(null, r10, r12, UnsafeUtil.f45439h + r13, r15);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void d(byte[] r10, long r11, long r13, long r15) {
            this.f45455a.copyMemory(r10, UnsafeUtil.f45439h + r11, null, r13, r15);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean e(Object r3, long r4) {
            return this.f45455a.getBoolean(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte f(long r3) {
            return this.f45455a.getByte(r3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte g(Object r3, long r4) {
            return this.f45455a.getByte(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double h(Object r3, long r4) {
            return this.f45455a.getDouble(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float i(Object r3, long r4) {
            return this.f45455a.getFloat(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long k(long r3) {
            return this.f45455a.getLong(r3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void o(Object r3, long r4, boolean r5) {
            this.f45455a.putBoolean(r3, r4, r5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void p(long r3, byte r4) {
            this.f45455a.putByte(r3, r4);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void q(Object r3, long r4, byte r5) {
            this.f45455a.putByte(r3, r4, r5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void r(Object r7, long r8, double r10) {
            this.f45455a.putDouble(r7, r8, r10);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void s(Object r3, long r4, float r5) {
            this.f45455a.putFloat(r3, r4, r5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean w() {
            if (super.w() == true) goto L11;
            return false;
        L11:
            Class<?> r3 = this.f45455a.getClass();     // Catch: Throwable -> L8
            Class r4 = Long.TYPE;     // Catch: Throwable -> L8
            r3.getMethod("getByte", new Class[]{Object.class, r4});     // Catch: Throwable -> L8
            r3.getMethod("putByte", new Class[]{Object.class, r4, Byte.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getBoolean", new Class[]{Object.class, r4});     // Catch: Throwable -> L8
            r3.getMethod("putBoolean", new Class[]{Object.class, r4, Boolean.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getFloat", new Class[]{Object.class, r4});     // Catch: Throwable -> L8
            r3.getMethod("putFloat", new Class[]{Object.class, r4, Float.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getDouble", new Class[]{Object.class, r4});     // Catch: Throwable -> L8
            r3.getMethod("putDouble", new Class[]{Object.class, r4, Double.TYPE});     // Catch: Throwable -> L8
            return true;
        L8:
            th = move-exception;
            UnsafeUtil.a(th);
            return false;
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean x() {
            if (super.x() == true) goto L11;
            return false;
        L11:
            Class<?> r3 = this.f45455a.getClass();     // Catch: Throwable -> L8
            Class r5 = Long.TYPE;     // Catch: Throwable -> L8
            r3.getMethod("getByte", new Class[]{r5});     // Catch: Throwable -> L8
            r3.getMethod("putByte", new Class[]{r5, Byte.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getInt", new Class[]{r5});     // Catch: Throwable -> L8
            r3.getMethod("putInt", new Class[]{r5, Integer.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getLong", new Class[]{r5});     // Catch: Throwable -> L8
            r3.getMethod("putLong", new Class[]{r5, r5});     // Catch: Throwable -> L8
            r3.getMethod("copyMemory", new Class[]{r5, r5, r5});     // Catch: Throwable -> L8
            r3.getMethod("copyMemory", new Class[]{Object.class, r5, Object.class, r5, r5});     // Catch: Throwable -> L8
            return true;
        L8:
            th = move-exception;
            UnsafeUtil.a(th);
            return false;
        }
    }

    private static abstract class MemoryAccessor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f45455a;

        MemoryAccessor(Unsafe r3) {
            this.f45455a = r3;
        }

        public final int a(Class r3) {
            return this.f45455a.arrayBaseOffset(r3);
        }

        public final int b(Class r3) {
            return this.f45455a.arrayIndexScale(r3);
        }

        public abstract void c(long r3, byte[] r4, long r5, long r6);

        public abstract void d(byte[] r3, long r4, long r5, long r6);

        public abstract boolean e(Object r3, long r4);

        public abstract byte f(long r3);

        public abstract byte g(Object r3, long r4);

        public abstract double h(Object r3, long r4);

        public abstract float i(Object r3, long r4);

        public final int j(Object r3, long r4) {
            return this.f45455a.getInt(r3, r4);
        }

        public abstract long k(long r3);

        public final long l(Object r3, long r4) {
            return this.f45455a.getLong(r3, r4);
        }

        public final Object m(Object r3, long r4) {
            return this.f45455a.getObject(r3, r4);
        }

        public final long n(java.lang.reflect.Field r3) {
            return this.f45455a.objectFieldOffset(r3);
        }

        public abstract void o(Object r3, long r4, boolean r5);

        public abstract void p(long r3, byte r4);

        public abstract void q(Object r3, long r4, byte r5);

        public abstract void r(Object r3, long r4, double r5);

        public abstract void s(Object r3, long r4, float r5);

        public final void t(Object r3, long r4, int r5) {
            this.f45455a.putInt(r3, r4, r5);
        }

        public final void u(Object r7, long r8, long r10) {
            this.f45455a.putLong(r7, r8, r10);
        }

        public final void v(Object r3, long r4, Object r5) {
            this.f45455a.putObject(r3, r4, r5);
        }

        public boolean w() {
            Unsafe r3 = this.f45455a;
            if (r3 != null) goto L11;
            return false;
        L11:
            Class<?> r4 = r3.getClass();     // Catch: Throwable -> L8
            r4.getMethod("objectFieldOffset", new Class[]{java.lang.reflect.Field.class});     // Catch: Throwable -> L8
            r4.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L8
            r4.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L8
            Class r5 = Long.TYPE;     // Catch: Throwable -> L8
            r4.getMethod("getInt", new Class[]{Object.class, r5});     // Catch: Throwable -> L8
            r4.getMethod("putInt", new Class[]{Object.class, r5, Integer.TYPE});     // Catch: Throwable -> L8
            r4.getMethod("getLong", new Class[]{Object.class, r5});     // Catch: Throwable -> L8
            r4.getMethod("putLong", new Class[]{Object.class, r5, r5});     // Catch: Throwable -> L8
            r4.getMethod("getObject", new Class[]{Object.class, r5});     // Catch: Throwable -> L8
            r4.getMethod("putObject", new Class[]{Object.class, r5, Object.class});     // Catch: Throwable -> L8
            return true;
        L8:
            th = move-exception;
            UnsafeUtil.a(th);
            return false;
        }

        public boolean x() {
            Unsafe r3 = this.f45455a;
            if (r3 != null) goto L13;
            return false;
        L13:
            Class<?> r4 = r3.getClass();     // Catch: Throwable -> L10
            r4.getMethod("objectFieldOffset", new Class[]{java.lang.reflect.Field.class});     // Catch: Throwable -> L10
            r4.getMethod("getLong", new Class[]{Object.class, Long.TYPE});     // Catch: Throwable -> L10
            if (UnsafeUtil.b() != null) goto L8;
            return false;
        L8:
            return true;
        L10:
            th = move-exception;
            UnsafeUtil.a(th);
            return false;
        }
    }

    static {
        f45432a = I();
        f45433b = Android.b();
        f45434c = r(Long.TYPE);
        f45435d = r(Integer.TYPE);
        f45436e = G();
        f45437f = a0();
        f45438g = Z();
        long r3 = m(byte[].class);
        f45439h = r3;
        f45440i = m(boolean[].class);
        f45441j = n(boolean[].class);
        f45442k = m(int[].class);
        f45443l = n(int[].class);
        f45444m = m(long[].class);
        f45445n = n(long[].class);
        f45446o = m(float[].class);
        f45447p = n(float[].class);
        f45448q = m(double[].class);
        f45449r = n(double[].class);
        f45450s = m(Object[].class);
        f45451t = n(Object[].class);
        f45452u = t(o());
        f45453v = (int) (r3 & 7);
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L5;
        boolean r4 = true;
    L6:
        f45454w = r4;
        return;
    L5:
        r4 = false;
        goto L6
    }

    private static byte A(Object r3, long r4) {
        return (byte) ((D(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255);
    }

    static double B(Object r3, long r4) {
        return f45436e.h(r3, r4);
    }

    static float C(Object r3, long r4) {
        return f45436e.i(r3, r4);
    }

    static int D(Object r3, long r4) {
        return f45436e.j(r3, r4);
    }

    static long E(long r3) {
        return f45436e.k(r3);
    }

    static long F(Object r3, long r4) {
        return f45436e.l(r3, r4);
    }

    private static MemoryAccessor G() {
        Unsafe r3 = f45432a;
        if (r3 != null) goto L6;
        return null;
    L6:
        if (Android.c() == false) goto L16;
        if (f45434c == false) goto L12;
        return new Android64MemoryAccessor(r3);
    L12:
        if (f45435d == true) goto L14;
        return null;
    L14:
        return new Android32MemoryAccessor(r3);
    L16:
        return new JvmMemoryAccessor(r3);
    }

    static Object H(Object r3, long r4) {
        return f45436e.m(r3, r4);
    }

    static Unsafe I() {
        return (Unsafe) AccessController.doPrivileged(new AnonymousClass1());
    L4:
        return null;
    }

    static boolean J() {
        return f45438g;
    }

    static boolean K() {
        return f45437f;
    }

    private static void L(Throwable r4) {
        Logger.getLogger(UnsafeUtil.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + r4);
    }

    static long M(java.lang.reflect.Field r3) {
        return f45436e.n(r3);
    }

    static void N(Object r3, long r4, boolean r5) {
        f45436e.o(r3, r4, r5);
    }

    private static void O(Object r3, long r4, boolean r5) {
        S(r3, r4, r5 ? 1 : 0);
    }

    private static void P(Object r3, long r4, boolean r5) {
        T(r3, r4, r5 ? 1 : 0);
    }

    static void Q(long r3, byte r4) {
        f45436e.p(r3, r4);
    }

    static void R(byte[] r3, long r4, byte r6) {
        f45436e.q(r3, f45439h + r4, r6);
    }

    private static void S(Object r4, long r5, byte r7) {
        long r3 = (-4) & r5;
        int r6 = D(r4, r3);
        int r8 = ((~((int) r5)) & 3) << 3;
        int r9 = r6 & (~(255 << r8));
        W(r4, r3, ((255 & r7) << r8) | r9);
    }

    private static void T(Object r4, long r5, byte r7) {
        long r3 = (-4) & r5;
        int r6 = (((int) r5) & 3) << 3;
        int r8 = D(r4, r3) & (~(255 << r6));
        W(r4, r3, ((255 & r7) << r6) | r8);
    }

    static void U(Object r6, long r7, double r9) {
        f45436e.r(r6, r7, r9);
    }

    static void V(Object r3, long r4, float r5) {
        f45436e.s(r3, r4, r5);
    }

    static void W(Object r3, long r4, int r5) {
        f45436e.t(r3, r4, r5);
    }

    static void X(Object r6, long r7, long r9) {
        f45436e.u(r6, r7, r9);
    }

    static void Y(Object r3, long r4, Object r5) {
        f45436e.v(r3, r4, r5);
    }

    private static boolean Z() {
        MemoryAccessor r3 = f45436e;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.w();
    }

    static /* synthetic */ void a(Throwable r3) {
        L(r3);
    }

    private static boolean a0() {
        MemoryAccessor r3 = f45436e;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.x();
    }

    static /* synthetic */ java.lang.reflect.Field b() {
        return o();
    }

    static /* synthetic */ byte c(Object r3, long r4) {
        return z(r3, r4);
    }

    static /* synthetic */ byte d(Object r3, long r4) {
        return A(r3, r4);
    }

    static /* synthetic */ void e(Object r3, long r4, byte r5) {
        S(r3, r4, r5);
    }

    static /* synthetic */ void f(Object r3, long r4, byte r5) {
        T(r3, r4, r5);
    }

    static /* synthetic */ boolean g(Object r3, long r4) {
        return v(r3, r4);
    }

    static /* synthetic */ boolean h(Object r3, long r4) {
        return w(r3, r4);
    }

    static /* synthetic */ void i(Object r3, long r4, boolean r5) {
        O(r3, r4, r5);
    }

    static /* synthetic */ void j(Object r3, long r4, boolean r5) {
        P(r3, r4, r5);
    }

    static long k(ByteBuffer r3) {
        return f45436e.l(r3, f45452u);
    }

    static Object l(Class r3) {
        return f45432a.allocateInstance(r3);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    private static int m(Class r3) {
        if (f45438g == true) goto L5;
        return -1;
    L5:
        return f45436e.a(r3);
    }

    private static int n(Class r3) {
        if (f45438g == true) goto L5;
        return -1;
    L5:
        return f45436e.b(r3);
    }

    private static java.lang.reflect.Field o() {
        if (Android.c() == false) goto L7;
        java.lang.reflect.Field r3 = s(Buffer.class, "effectiveDirectAddress");
        if (r3 == null) goto L7;
        return r3;
    L7:
        java.lang.reflect.Field r4 = s(Buffer.class, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (r4 != null) goto L10;
        return null;
    L10:
        if (r4.getType() != Long.TYPE) goto L14;
        return r4;
    L14:
        return null;
    }

    static void p(long r8, byte[] r10, long r11, long r13) {
        f45436e.c(r8, r10, r11, r13);
    }

    static void q(byte[] r8, long r9, long r11, long r13) {
        f45436e.d(r8, r9, r11, r13);
    }

    static boolean r(Class r7) {
        if (Android.c() == true) goto L9;
        return false;
    L9:
        Class r3 = f45433b;     // Catch: Throwable -> L8
        Class r4 = Boolean.TYPE;     // Catch: Throwable -> L8
        r3.getMethod("peekLong", new Class[]{r7, r4});     // Catch: Throwable -> L8
        r3.getMethod("pokeLong", new Class[]{r7, Long.TYPE, r4});     // Catch: Throwable -> L8
        Class r5 = Integer.TYPE;     // Catch: Throwable -> L8
        r3.getMethod("pokeInt", new Class[]{r7, r5, r4});     // Catch: Throwable -> L8
        r3.getMethod("peekInt", new Class[]{r7, r4});     // Catch: Throwable -> L8
        r3.getMethod("pokeByte", new Class[]{r7, Byte.TYPE});     // Catch: Throwable -> L8
        r3.getMethod("peekByte", new Class[]{r7});     // Catch: Throwable -> L8
        r3.getMethod("pokeByteArray", new Class[]{r7, byte[].class, r5, r5});     // Catch: Throwable -> L8
        r3.getMethod("peekByteArray", new Class[]{r7, byte[].class, r5, r5});     // Catch: Throwable -> L8
        return true;
    L8:
        return false;
    }

    private static java.lang.reflect.Field s(Class r3, String r4) {
        return r3.getDeclaredField(r4);
    L4:
        return null;
    }

    private static long t(java.lang.reflect.Field r3) {
        if (r3 == null) goto L8;
        MemoryAccessor r4 = f45436e;
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.n(r3);
    L8:
        return -1;
    }

    static boolean u(Object r3, long r4) {
        return f45436e.e(r3, r4);
    }

    private static boolean v(Object r3, long r4) {
        if (z(r3, r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean w(Object r3, long r4) {
        if (A(r3, r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static byte x(long r3) {
        return f45436e.f(r3);
    }

    static byte y(byte[] r3, long r4) {
        return f45436e.g(r3, f45439h + r4);
    }

    private static byte z(Object r3, long r4) {
        return (byte) ((D(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255);
    }
}
