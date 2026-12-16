package org.chromium.net.internal.com.google.protobuf;

import com.facebook.appevents.integrity.IntegrityManager;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes7.dex */
final class zzcu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f98481a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f98482b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f98483c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final zzct f98484d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f98485e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final boolean f98486f = false;

    static {
        Unsafe r3 = g();
        f98481a = r3;
        f98482b = zzf.a();
        Class<?> r4 = Long.TYPE;
        boolean r5 = r(r4);
        f98483c = r5;
        Class r6 = Integer.TYPE;
        boolean r7 = r(r6);
        Field r8 = null;
        if (r3 != null) goto L5;
    L4:
        zzct r9 = null;
    L9:
        f98484d = r9;
        boolean r10 = true;
        if (r9 != null) goto L35;
    L11:
        boolean r11 = false;
    L17:
        f98485e = r11;
        t(byte[].class);
        t(boolean[].class);
        u(boolean[].class);
        t(int[].class);
        u(int[].class);
        t(long[].class);
        u(long[].class);
        t(float[].class);
        u(float[].class);
        t(double[].class);
        u(double[].class);
        t(Object[].class);
        u(Object[].class);
        Field r12 = v(Buffer.class, "effectiveDirectAddress");
        if (r12 != null) goto L24;
        r12 = v(Buffer.class, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (r12 != null) goto L22;
    L25:
        if (r8 == null) goto L30;
        zzct r13 = f98484d;
        if (r13 == null) goto L30;
        r13.f98480a.objectFieldOffset(r8);
    L30:
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) goto L33;
        r10 = false;
    L33:
        f98486f = r10;
        return;
    L22:
        if (r12.getType() != r4) goto L25;
    L24:
        r8 = r12;
        goto L25
    L35:
        Class<?> r14 = r9.f98480a.getClass();     // Catch: Throwable -> L15
        r14.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L15
        r14.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L15
        r14.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L15
        r14.getMethod("getInt", new Class[]{Object.class, r4});     // Catch: Throwable -> L15
        r14.getMethod("putInt", new Class[]{Object.class, r4, r6});     // Catch: Throwable -> L15
        r14.getMethod("getLong", new Class[]{Object.class, r4});     // Catch: Throwable -> L15
        r14.getMethod("putLong", new Class[]{Object.class, r4, r4});     // Catch: Throwable -> L15
        r14.getMethod("getObject", new Class[]{Object.class, r4});     // Catch: Throwable -> L15
        r14.getMethod("putObject", new Class[]{Object.class, r4, Object.class});     // Catch: Throwable -> L15
        r11 = true;
    L15:
        th = move-exception;
        Logger r15 = Logger.getLogger(zzcu.class.getName());
        th.toString();
        r15.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
        goto L11
    L5:
        if (r5 == false) goto L7;
        r9 = new zzcs(r3);
        goto L9
    L7:
        if (r7 == false) goto L4;
        r9 = new zzcr(r3);
        goto L9
    }

    static double a(Object r3, long r4) {
        return f98484d.a(r3, r4);
    }

    static float b(Object r3, long r4) {
        return f98484d.b(r3, r4);
    }

    static int c(Object r3, long r4) {
        return f98484d.f98480a.getInt(r3, r4);
    }

    static long d(Object r3, long r4) {
        return f98484d.f98480a.getLong(r3, r4);
    }

    static Object e(Class r3) {
        return f98481a.allocateInstance(r3);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    static Object f(Object r3, long r4) {
        return f98484d.f98480a.getObject(r3, r4);
    }

    static Unsafe g() {
        Unsafe r3 = (Unsafe) AccessController.doPrivileged(new zzcq());     // Catch: Throwable -> L5
    L6:
        if (r3 != null) goto L12;
        return null;
    L12:
        r3.arrayBaseOffset(byte[].class);     // Catch: Exception -> L10
        return r3;
    L10:
        Logger.getLogger(zzcu.class.getName()).log(Level.WARNING, "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
        return null;
    L5:
        r3 = null;
        goto L6
    }

    static /* synthetic */ void h(Object r4, long r5, boolean r7) {
        Unsafe r3 = f98484d.f98480a;
        long r6 = (-4) & r5;
        int r8 = r3.getInt(r4, r6);
        int r9 = ((~((int) r5)) & 3) << 3;
        int r10 = (~(255 << r9)) & r8;
        r3.putInt(r4, r6, ((r7 ? 1 : 0) << r9) | r10);
    }

    static /* synthetic */ void i(Object r4, long r5, boolean r7) {
        Unsafe r3 = f98484d.f98480a;
        long r6 = (-4) & r5;
        int r8 = r3.getInt(r4, r6);
        int r9 = (((int) r5) & 3) << 3;
        int r10 = (~(255 << r9)) & r8;
        r3.putInt(r4, r6, ((r7 ? 1 : 0) << r9) | r10);
    }

    static void j(Object r3, long r4, boolean r5) {
        f98484d.c(r3, r4, r5);
    }

    static void k(Object r6, long r7, double r9) {
        f98484d.d(r6, r7, r9);
    }

    static void l(Object r3, long r4, float r5) {
        f98484d.e(r3, r4, r5);
    }

    static void m(Object r3, long r4, int r5) {
        f98484d.f98480a.putInt(r3, r4, r5);
    }

    static void n(Object r7, long r8, long r10) {
        f98484d.f98480a.putLong(r7, r8, r10);
    }

    static void o(Object r3, long r4, Object r5) {
        f98484d.f98480a.putObject(r3, r4, r5);
    }

    static /* synthetic */ boolean p(Object r3, long r4) {
        if (((byte) ((f98484d.f98480a.getInt(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ boolean q(Object r3, long r4) {
        if (((byte) ((f98484d.f98480a.getInt(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean r(Class r6) {
        int r3 = zzf.f98520b;
        Class r4 = f98482b;     // Catch: Throwable -> L6
        Class r5 = Boolean.TYPE;     // Catch: Throwable -> L6
        r4.getMethod("peekLong", new Class[]{r6, r5});     // Catch: Throwable -> L6
        r4.getMethod("pokeLong", new Class[]{r6, Long.TYPE, r5});     // Catch: Throwable -> L6
        Class r7 = Integer.TYPE;     // Catch: Throwable -> L6
        r4.getMethod("pokeInt", new Class[]{r6, r7, r5});     // Catch: Throwable -> L6
        r4.getMethod("peekInt", new Class[]{r6, r5});     // Catch: Throwable -> L6
        r4.getMethod("pokeByte", new Class[]{r6, Byte.TYPE});     // Catch: Throwable -> L6
        r4.getMethod("peekByte", new Class[]{r6});     // Catch: Throwable -> L6
        r4.getMethod("pokeByteArray", new Class[]{r6, byte[].class, r7, r7});     // Catch: Throwable -> L6
        r4.getMethod("peekByteArray", new Class[]{r6, byte[].class, r7, r7});     // Catch: Throwable -> L6
        return true;
    L6:
        return false;
    }

    static boolean s(Object r3, long r4) {
        return f98484d.f(r3, r4);
    }

    private static int t(Class r3) {
        if (f98485e == true) goto L5;
        return -1;
    L5:
        return f98484d.f98480a.arrayBaseOffset(r3);
    }

    private static int u(Class r3) {
        if (f98485e == true) goto L5;
        return -1;
    L5:
        return f98484d.f98480a.arrayIndexScale(r3);
    }

    private static Field v(Class r3, String r4) {
        return r3.getDeclaredField(r4);
    L4:
        return null;
    }
}
