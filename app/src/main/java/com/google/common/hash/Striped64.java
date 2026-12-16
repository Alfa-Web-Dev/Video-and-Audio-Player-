package com.google.common.hash;

import com.google.common.annotations.GwtIncompatible;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.AccessController;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class Striped64 extends Number {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final ThreadLocal f37528d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Random f37529e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f37530f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Unsafe f37531g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f37532h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f37533i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile transient Cell[] f37534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient long f37535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile transient int f37536c;

    static final class Cell {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Unsafe f37537b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f37538c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile long f37539a;

        static {
            Unsafe r3 = Striped64.d();     // Catch: Exception -> L4
            f37537b = r3;     // Catch: Exception -> L4
            f37538c = r3.objectFieldOffset(Cell.class.getDeclaredField("a"));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            throw new Error(e);
        }

        Cell(long r3) {
            this.f37539a = r3;
        }

        final boolean a(long r9, long r11) {
            return f37537b.compareAndSwapLong(this, f37538c, r9, r11);
        }
    }

    static {
        f37528d = new ThreadLocal();
        f37529e = new Random();
        f37530f = Runtime.getRuntime().availableProcessors();
        Unsafe r3 = i();     // Catch: Exception -> L5
        f37531g = r3;     // Catch: Exception -> L5
        f37532h = r3.objectFieldOffset(Striped64.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));     // Catch: Exception -> L5
        f37533i = r3.objectFieldOffset(Striped64.class.getDeclaredField("c"));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new Error(e);
    }

    Striped64() {
    }

    static /* synthetic */ Unsafe d() {
        return i();
    }

    private static Unsafe i() {
        return Unsafe.getUnsafe();
    L4:
        return (Unsafe) AccessController.doPrivileged(new AnonymousClass1());
    L6:
        e = move-exception;
        throw new RuntimeException("Could not initialize intrinsics", e.getCause());
    }

    final boolean f(long r9, long r11) {
        return f37531g.compareAndSwapLong(this, f37532h, r9, r11);
    }

    final boolean g() {
        return f37531g.compareAndSwapInt(this, f37533i, 0, 1);
    }

    abstract long h(long r3, long r4);

    final void j(long r17, int[] r19, boolean r20) {
        if (r19 != null) goto L8;
        int[] r6 = new int[1];
        f37528d.set(r6);
        int r5 = f37529e.nextInt();
        if (r5 != 0) goto L7;
        r5 = 1;
    L7:
        r6[0] = r5;
    L9:
        boolean r8 = false;
        int r7 = r5;
        boolean r9 = r20;
    L10:
        Cell[] r10 = this.f37534a;
        if (r10 == null) goto L68;
        int r11 = r10.length;
        if (r11 <= 0) goto L68;
        Cell r12 = r10[(r11 - 1) & r7];
        if (r12 == null) goto L17;
        if (r9 == false) goto L40;
        long r13 = r12.f37539a;
        if (r12.a(r13, h(r13, r17)) == true) goto L122;
        if (r11 >= f37530f) goto L38;
        if (this.f37534a != r10) goto L38;
        if (r8 == false) goto L50;
        if (this.f37536c != 0) goto L66;
        if (g() == false) goto L66;
        if (this.f37534a != r10) goto L63;
        Cell[] r14 = new Cell[r11 << 1];     // Catch: Throwable -> L60
        int r15 = 0;
    L58:
        if (r15 >= r11) goto L62;
        r14[r15] = r10[r15];     // Catch: Throwable -> L60
        r15 = r15 + 1;     // Catch: Throwable -> L60
        goto L58
    L62:
        this.f37534a = r14;     // Catch: Throwable -> L60
    L63:
        this.f37536c = 0;
        r8 = false;
    L60:
        th = move-exception;
        this.f37536c = 0;
        throw th;
    L66:
        int r16 = r7 ^ (r7 << 13);
        int r18 = r16 ^ (r16 >>> 17);
        r7 = r18 ^ (r18 << 5);
        r6[0] = r7;
        goto L10
    L50:
        r8 = true;
    L38:
        r8 = false;
        goto L66
    L122:
        return;
    L40:
        r9 = true;
        goto L66
    L17:
        if (this.f37536c != 0) goto L38;
        Cell r21 = new Cell(r17);
        if (this.f37536c != 0) goto L38;
        if (g() == false) goto L38;
        Cell[] r110 = this.f37534a;     // Catch: Throwable -> L30
        if (r110 == null) goto L32;
        int r111 = r110.length;     // Catch: Throwable -> L30
        if (r111 <= 0) goto L32;
        int r112 = (r111 - 1) & r7;     // Catch: Throwable -> L30
        if (r110[r112] != null) goto L32;
        r110[r112] = r21;     // Catch: Throwable -> L30
        boolean r22 = true;
    L33:
        this.f37536c = 0;
        if (r22 == false) goto L10;
        return;
    L32:
        r22 = false;
    L30:
        th = move-exception;
        this.f37536c = 0;
        throw th;
    L68:
        if (this.f37536c != 0) goto L85;
        if (this.f37534a != r10) goto L85;
        if (g() == false) goto L85;
    L77:
        th = move-exception;
        this.f37536c = 0;
        throw th;
    L74:
        if (this.f37534a != r10) goto L79;
        Cell[] r23 = new Cell[2];     // Catch: Throwable -> L77
        r23[r7 & 1] = new Cell(r17);     // Catch: Throwable -> L77
        this.f37534a = r23;     // Catch: Throwable -> L77
        boolean r24 = true;
    L80:
        this.f37536c = 0;
        if (r24 == false) goto L10;
        return;
    L79:
        r24 = false;
    L85:
        long r25 = this.f37535b;
        if (f(r25, h(r25, r17)) == false) goto L10;
        return;
    L8:
        r5 = r19[0];
        r6 = r19;
        goto L9
    }
}
