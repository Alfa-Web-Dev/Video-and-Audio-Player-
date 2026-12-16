package ads_mobile_sdk;

import com.facebook.appevents.integrity.IntegrityManager;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
abstract class p64 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f12131a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f12132b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f12133c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f12134d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f12135e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f12136f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f12137g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f12138h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f12139i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f12140j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f12141k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f12142l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f12143m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f12144n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f12145o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f12146p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f12147q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f12148r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f12149s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f12150t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f12151u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f12152v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f12153w = false;

    public class a implements PrivilegedExceptionAction<Unsafe> {
        public a() {
        }

        public Unsafe a() {
            Field[] r3 = Unsafe.class.getDeclaredFields();
            int r4 = r3.length;
            int r5 = 0;
        L4:
            if (r5 >= r4) goto L10;
            Field r6 = r3[r5];
            r6.setAccessible(true);
            Object r7 = r6.get(null);
            if (Unsafe.class.isInstance(r7) == true) goto L8;
            r5 = r5 + 1;
            goto L4
        L8:
            return (Unsafe) Unsafe.class.cast(r7);
        L10:
            return null;
        }

        @Override // java.security.PrivilegedExceptionAction
        public /* bridge */ /* synthetic */ Unsafe run() {
            return a();
        }
    }

    public static final class b extends e {
        public b(Unsafe r3) {
            super(r3);
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r7, long r8, double r10) {
            a(r7, r8, Double.doubleToLongBits(r10));
        }

        @Override // ads_mobile_sdk.p64.e
        public double b(Object r3, long r4) {
            return Double.longBitsToDouble(e(r3, r4));
        }

        @Override // ads_mobile_sdk.p64.e
        public float c(Object r3, long r4) {
            return Float.intBitsToFloat(d(r3, r4));
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r3, long r4, float r5) {
            a(r3, r4, Float.floatToIntBits(r5));
        }

        @Override // ads_mobile_sdk.p64.e
        public boolean b() {
            return super.b();
        }

        @Override // ads_mobile_sdk.p64.e
        public boolean a(Object r3, long r4) {
            if (p64.f12153w == false) goto L7;
            return p64.k(r3, r4);
        L7:
            return p64.m(r3, r4);
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r3, long r4, boolean r5) {
            if (p64.f12153w == false) goto L6;
            p64.h(r3, r4, r5);
            return;
        L6:
            p64.l(r3, r4, r5);
        }
    }

    public static final class c extends e {
        public c(Unsafe r3) {
            super(r3);
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r7, long r8, double r10) {
            a(r7, r8, Double.doubleToLongBits(r10));
        }

        @Override // ads_mobile_sdk.p64.e
        public double b(Object r3, long r4) {
            return Double.longBitsToDouble(e(r3, r4));
        }

        @Override // ads_mobile_sdk.p64.e
        public float c(Object r3, long r4) {
            return Float.intBitsToFloat(d(r3, r4));
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r3, long r4, float r5) {
            a(r3, r4, Float.floatToIntBits(r5));
        }

        @Override // ads_mobile_sdk.p64.e
        public boolean b() {
            return super.b();
        }

        @Override // ads_mobile_sdk.p64.e
        public boolean a(Object r3, long r4) {
            if (p64.f12153w == false) goto L7;
            return p64.k(r3, r4);
        L7:
            return p64.m(r3, r4);
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r3, long r4, boolean r5) {
            if (p64.f12153w == false) goto L6;
            p64.h(r3, r4, r5);
            return;
        L6:
            p64.l(r3, r4, r5);
        }
    }

    public static final class d extends e {
        public d(Unsafe r3) {
            super(r3);
        }

        @Override // ads_mobile_sdk.p64.e
        public boolean a(Object r3, long r4) {
            return this.f12154a.getBoolean(r3, r4);
        }

        @Override // ads_mobile_sdk.p64.e
        public double b(Object r3, long r4) {
            return this.f12154a.getDouble(r3, r4);
        }

        @Override // ads_mobile_sdk.p64.e
        public float c(Object r3, long r4) {
            return this.f12154a.getFloat(r3, r4);
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r3, long r4, boolean r5) {
            this.f12154a.putBoolean(r3, r4, r5);
        }

        @Override // ads_mobile_sdk.p64.e
        public boolean b() {
            if (super.b() == true) goto L11;
            return false;
        L11:
            Class<?> r3 = this.f12154a.getClass();     // Catch: Throwable -> L8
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
            p64.g(th);
            return false;
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r7, long r8, double r10) {
            this.f12154a.putDouble(r7, r8, r10);
        }

        @Override // ads_mobile_sdk.p64.e
        public void a(Object r3, long r4, float r5) {
            this.f12154a.putFloat(r3, r4, r5);
        }

        @Override // ads_mobile_sdk.p64.e
        public boolean a() {
            if (super.a() == true) goto L11;
            return false;
        L11:
            Class<?> r3 = this.f12154a.getClass();     // Catch: Throwable -> L8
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
            p64.g(th);
            return false;
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f12154a;

        public e(Unsafe r3) {
            this.f12154a = r3;
        }

        public final int a(Class<?> r3) {
            return this.f12154a.arrayBaseOffset(r3);
        }

        public abstract void a(Object r3, long r4, double r5);

        public abstract void a(Object r3, long r4, float r5);

        public abstract void a(Object r3, long r4, boolean r5);

        public abstract boolean a(Object r3, long r4);

        public abstract double b(Object r3, long r4);

        public final int b(Class<?> r3) {
            return this.f12154a.arrayIndexScale(r3);
        }

        public abstract float c(Object r3, long r4);

        public final int d(Object r3, long r4) {
            return this.f12154a.getInt(r3, r4);
        }

        public final long e(Object r3, long r4) {
            return this.f12154a.getLong(r3, r4);
        }

        public final Object f(Object r3, long r4) {
            return this.f12154a.getObject(r3, r4);
        }

        public final long a(Field r3) {
            return this.f12154a.objectFieldOffset(r3);
        }

        public boolean b() {
            Unsafe r3 = this.f12154a;
            if (r3 != null) goto L13;
            return false;
        L13:
            Class<?> r4 = r3.getClass();     // Catch: Throwable -> L10
            r4.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L10
            r4.getMethod("getLong", new Class[]{Object.class, Long.TYPE});     // Catch: Throwable -> L10
            if (p64.f() != null) goto L8;
            return false;
        L8:
            return true;
        L10:
            th = move-exception;
            p64.g(th);
            return false;
        }

        public final void a(Object r3, long r4, int r5) {
            this.f12154a.putInt(r3, r4, r5);
        }

        public final void a(Object r7, long r8, long r10) {
            this.f12154a.putLong(r7, r8, r10);
        }

        public final void a(Object r3, long r4, Object r5) {
            this.f12154a.putObject(r3, r4, r5);
        }

        public boolean a() {
            Unsafe r3 = this.f12154a;
            if (r3 != null) goto L11;
            return false;
        L11:
            Class<?> r4 = r3.getClass();     // Catch: Throwable -> L8
            r4.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L8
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
            p64.g(th);
            return false;
        }
    }

    static {
        f12131a = c();
        f12132b = dj.a();
        f12133c = d(Long.TYPE);
        f12134d = d(Integer.TYPE);
        f12135e = b();
        f12136f = e();
        f12137g = d();
        long r3 = b(byte[].class);
        f12138h = r3;
        f12139i = b(boolean[].class);
        f12140j = c(boolean[].class);
        f12141k = b(int[].class);
        f12142l = c(int[].class);
        f12143m = b(long[].class);
        f12144n = c(long[].class);
        f12145o = b(float[].class);
        f12146p = c(float[].class);
        f12147q = b(double[].class);
        f12148r = c(double[].class);
        f12149s = b(Object[].class);
        f12150t = c(Object[].class);
        f12151u = a(a());
        f12152v = (int) (r3 & 7);
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L5;
        boolean r4 = true;
    L6:
        f12153w = r4;
        return;
    L5:
        r4 = false;
        goto L6
    }

    private static Field a(Class<?> r3, String r4) {
        return r3.getDeclaredField(r4);
    L4:
        return null;
    }

    private static boolean b(Object r3, long r4) {
        if (d(r3, r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean c(Object r3, long r4) {
        if (e(r3, r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private static byte d(Object r3, long r4) {
        return (byte) ((h(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255);
    }

    private static byte e(Object r3, long r4) {
        return (byte) ((h(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255);
    }

    static /* bridge */ /* synthetic */ Field f() {
        return a();
    }

    static /* bridge */ /* synthetic */ void g(Throwable r3) {
        a(r3);
    }

    static /* bridge */ /* synthetic */ void h(Object r3, long r4, boolean r5) {
        b(r3, r4, r5);
    }

    public static long i(Object r3, long r4) {
        return f12135e.e(r3, r4);
    }

    public static Object j(Object r3, long r4) {
        return f12135e.f(r3, r4);
    }

    static /* bridge */ /* synthetic */ boolean k(Object r3, long r4) {
        return b(r3, r4);
    }

    static /* bridge */ /* synthetic */ void l(Object r3, long r4, boolean r5) {
        c(r3, r4, r5);
    }

    static /* bridge */ /* synthetic */ boolean m(Object r3, long r4) {
        return c(r3, r4);
    }

    private static long a(Field r3) {
        if (r3 == null) goto L8;
        e r4 = f12135e;
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.a(r3);
    L8:
        return -1;
    }

    private static void b(Object r3, long r4, boolean r5) {
        a(r3, r4, r5 ? 1 : 0);
    }

    public static Unsafe c() {
        Unsafe r3 = (Unsafe) AccessController.doPrivileged(new a());     // Catch: Throwable -> L5
    L6:
        if (r3 != null) goto L12;
        return null;
    L12:
        r3.arrayBaseOffset(byte[].class);     // Catch: Exception -> L10
        return r3;
    L10:
        Logger.getLogger(p64.class.getName()).log(Level.WARNING, "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
        return null;
    L5:
        r3 = null;
        goto L6
    }

    private static boolean d() {
        e r3 = f12135e;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.a();
    }

    private static boolean e() {
        e r3 = f12135e;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.b();
    }

    public static double f(Object r3, long r4) {
        return f12135e.b(r3, r4);
    }

    public static float g(Object r3, long r4) {
        return f12135e.c(r3, r4);
    }

    public static int h(Object r3, long r4) {
        return f12135e.d(r3, r4);
    }

    private static void a(Object r4, long r5, byte r7) {
        long r3 = (-4) & r5;
        int r6 = h(r4, r3);
        int r8 = ((~((int) r5)) & 3) << 3;
        int r9 = r6 & (~(255 << r8));
        a(r4, r3, ((255 & r7) << r8) | r9);
    }

    private static void b(Object r4, long r5, byte r7) {
        long r3 = (-4) & r5;
        int r6 = (((int) r5) & 3) << 3;
        int r8 = h(r4, r3) & (~(255 << r6));
        a(r4, r3, ((255 & r7) << r6) | r8);
    }

    public static boolean d(Class<?> r7) {
        if (dj.b() == true) goto L9;
        return false;
    L9:
        Class<?> r3 = f12132b;     // Catch: Throwable -> L8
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

    public static <T> T a(Class<T> r3) {
        return (T) f12131a.allocateInstance(r3);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    private static int b(Class<?> r3) {
        if (f12137g == true) goto L5;
        return -1;
    L5:
        return f12135e.a(r3);
    }

    private static e b() {
        Unsafe r3 = f12131a;
        if (r3 != null) goto L6;
        return null;
    L6:
        if (dj.b() == false) goto L16;
        if (f12133c == false) goto L12;
        return new c(r3);
    L12:
        if (f12134d == true) goto L14;
        return null;
    L14:
        return new b(r3);
    L16:
        return new d(r3);
    }

    public static void a(Object r3, long r4, int r5) {
        f12135e.a(r3, r4, r5);
    }

    private static void c(Object r3, long r4, boolean r5) {
        b(r3, r4, r5 ? 1 : 0);
    }

    public static void a(Object r6, long r7, long r9) {
        f12135e.a(r6, r7, r9);
    }

    private static int c(Class<?> r3) {
        if (f12137g == true) goto L5;
        return -1;
    L5:
        return f12135e.b(r3);
    }

    public static boolean a(Object r3, long r4) {
        return f12135e.a(r3, r4);
    }

    public static void a(Object r3, long r4, boolean r5) {
        f12135e.a(r3, r4, r5);
    }

    public static void a(Object r3, long r4, float r5) {
        f12135e.a(r3, r4, r5);
    }

    public static void a(Object r6, long r7, double r9) {
        f12135e.a(r6, r7, r9);
    }

    public static void a(Object r3, long r4, Object r5) {
        f12135e.a(r3, r4, r5);
    }

    private static Field a() {
        if (dj.b() == false) goto L7;
        Field r3 = a(Buffer.class, "effectiveDirectAddress");
        if (r3 == null) goto L7;
        return r3;
    L7:
        Field r4 = a(Buffer.class, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (r4 != null) goto L10;
        return null;
    L10:
        if (r4.getType() != Long.TYPE) goto L14;
        return r4;
    L14:
        return null;
    }

    private static void a(Throwable r4) {
        Logger.getLogger(p64.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + String.valueOf(r4));
    }
}
