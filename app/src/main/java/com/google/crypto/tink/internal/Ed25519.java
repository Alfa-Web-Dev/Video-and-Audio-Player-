package com.google.crypto.tink.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.EngineFactory;
import com.inmobi.media.core.config.models.AdConfig;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class Ed25519 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CachedXYT f39063a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PartialXYZT f39064b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final byte[] f39065c = null;

    static class CachedXYT {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f39066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f39067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long[] f39068c;

        CachedXYT(long[] r3, long[] r4, long[] r5) {
            this.f39066a = r3;
            this.f39067b = r4;
            this.f39068c = r5;
        }

        void a(CachedXYT r3, int r4) {
            Curve25519.a(this.f39066a, r3.f39066a, r4);
            Curve25519.a(this.f39067b, r3.f39067b, r4);
            Curve25519.a(this.f39068c, r3.f39068c, r4);
        }

        void b(long[] r3, long[] r4) {
            System.arraycopy(r4, 0, r3, 0, 10);
        }

        CachedXYT(CachedXYT r3) {
            this.f39066a = Arrays.copyOf(r3.f39066a, 10);
            this.f39067b = Arrays.copyOf(r3.f39067b, 10);
            this.f39068c = Arrays.copyOf(r3.f39068c, 10);
        }
    }

    private static class CachedXYZT extends CachedXYT {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f39069d;

        CachedXYZT() {
            this(new long[10], new long[10], new long[10], new long[10]);
        }

        @Override // com.google.crypto.tink.internal.Ed25519.CachedXYT
        public void b(long[] r3, long[] r4) {
            Field25519.f(r3, r4, this.f39069d);
        }

        CachedXYZT(XYZT r5) {
            this();
            long[] r3 = this.f39066a;
            XYZ r4 = r5.f39075a;
            Field25519.q(r3, r4.f39073b, r4.f39072a);
            long[] r6 = this.f39067b;
            XYZ r7 = r5.f39075a;
            Field25519.o(r6, r7.f39073b, r7.f39072a);
            System.arraycopy(r5.f39075a.f39074c, 0, this.f39069d, 0, 10);
            Field25519.f(this.f39068c, r5.f39076b, Ed25519Constants.f39078b);
        }

        CachedXYZT(long[] r3, long[] r4, long[] r5, long[] r6) {
            super(r3, r4, r6);
            this.f39069d = r5;
        }
    }

    private static class PartialXYZT {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final XYZ f39070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f39071b;

        PartialXYZT() {
            this(new XYZ(), new long[10]);
        }

        PartialXYZT(XYZ r3, long[] r4) {
            this.f39070a = r3;
            this.f39071b = r4;
        }

        PartialXYZT(PartialXYZT r3) {
            this.f39070a = new XYZ(r3.f39070a);
            this.f39071b = Arrays.copyOf(r3.f39071b, 10);
        }
    }

    private static class XYZ {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f39072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f39073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long[] f39074c;

        XYZ() {
            this(new long[10], new long[10], new long[10]);
        }

        static XYZ a(XYZ r3, PartialXYZT r4) {
            Field25519.f(r3.f39072a, r4.f39070a.f39072a, r4.f39071b);
            long[] r5 = r3.f39073b;
            XYZ r6 = r4.f39070a;
            Field25519.f(r5, r6.f39073b, r6.f39074c);
            Field25519.f(r3.f39074c, r4.f39070a.f39074c, r4.f39071b);
            return r3;
        }

        boolean b() {
            long[] r3 = new long[10];
            Field25519.l(r3, this.f39072a);
            long[] r4 = new long[10];
            Field25519.l(r4, this.f39073b);
            long[] r5 = new long[10];
            Field25519.l(r5, this.f39074c);
            long[] r6 = new long[10];
            Field25519.l(r6, r5);
            long[] r7 = new long[10];
            Field25519.o(r7, r4, r3);
            Field25519.f(r7, r7, r5);
            long[] r8 = new long[10];
            Field25519.f(r8, r3, r4);
            Field25519.f(r8, r8, Ed25519Constants.f39077a);
            Field25519.p(r8, r6);
            Field25519.h(r8, r8);
            return Bytes.b(Field25519.a(r7), Field25519.a(r8));
        }

        byte[] c() {
            long[] r3 = new long[10];
            long[] r4 = new long[10];
            long[] r5 = new long[10];
            Field25519.e(r3, this.f39074c);
            Field25519.f(r4, this.f39072a, r3);
            Field25519.f(r5, this.f39073b, r3);
            byte[] r6 = Field25519.a(r5);
            byte r7 = r6[31];
            r6[31] = (byte) ((Ed25519.a(r4) << 7) ^ r7);
            return r6;
        }

        XYZ(long[] r3, long[] r4, long[] r5) {
            this.f39072a = r3;
            this.f39073b = r4;
            this.f39074c = r5;
        }

        XYZ(XYZ r3) {
            this.f39072a = Arrays.copyOf(r3.f39072a, 10);
            this.f39073b = Arrays.copyOf(r3.f39073b, 10);
            this.f39074c = Arrays.copyOf(r3.f39074c, 10);
        }

        XYZ(PartialXYZT r3) {
            this();
            a(this, r3);
        }
    }

    private static class XYZT {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final XYZ f39075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f39076b;

        XYZT() {
            this(new XYZ(), new long[10]);
        }

        static /* bridge */ /* synthetic */ XYZT a(byte[] r3) {
            return c(r3);
        }

        static /* bridge */ /* synthetic */ XYZT b(XYZT r3, PartialXYZT r4) {
            return d(r3, r4);
        }

        private static XYZT c(byte[] r10) {
            long[] r3 = new long[10];
            long[] r4 = Field25519.c(r10);
            long[] r5 = new long[10];
            r5[0] = 1;
            long[] r6 = new long[10];
            long[] r7 = new long[10];
            long[] r8 = new long[10];
            long[] r9 = new long[10];
            long[] r11 = new long[10];
            Field25519.l(r7, r4);
            Field25519.f(r8, r7, Ed25519Constants.f39077a);
            Field25519.o(r7, r7, r5);
            Field25519.q(r8, r8, r5);
            long[] r12 = new long[10];
            Field25519.l(r12, r8);
            Field25519.f(r12, r12, r8);
            Field25519.l(r3, r12);
            Field25519.f(r3, r3, r8);
            Field25519.f(r3, r3, r7);
            Ed25519.d(r3, r3);
            Field25519.f(r3, r3, r12);
            Field25519.f(r3, r3, r7);
            Field25519.l(r9, r3);
            Field25519.f(r9, r9, r8);
            Field25519.o(r11, r9, r7);
            if (Ed25519.b(r11) == false) goto L10;
            Field25519.q(r11, r9, r7);
            if (Ed25519.b(r11) == true) goto L8;
            Field25519.f(r3, r3, Ed25519Constants.f39079c);
            goto L10
        L8:
            throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
        L10:
            if (Ed25519.b(r3) == true) goto L17;
            if (((r10[31] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 7) == 0) goto L17;
            throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
        L17:
            if (Ed25519.a(r3) != ((r10[31] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 7)) goto L19;
            Ed25519.c(r3, r3);
        L19:
            Field25519.f(r6, r3, r4);
            return new XYZT(new XYZ(r3, r4, r5), r6);
        }

        private static XYZT d(XYZT r3, PartialXYZT r4) {
            Field25519.f(r3.f39075a.f39072a, r4.f39070a.f39072a, r4.f39071b);
            long[] r5 = r3.f39075a.f39073b;
            XYZ r6 = r4.f39070a;
            Field25519.f(r5, r6.f39073b, r6.f39074c);
            Field25519.f(r3.f39075a.f39074c, r4.f39070a.f39074c, r4.f39071b);
            long[] r7 = r3.f39076b;
            XYZ r8 = r4.f39070a;
            Field25519.f(r7, r8.f39072a, r8.f39073b);
            return r3;
        }

        XYZT(XYZ r3, long[] r4) {
            this.f39075a = r3;
            this.f39076b = r4;
        }

        XYZT(PartialXYZT r3) {
            this();
            d(this, r3);
        }
    }

    static {
        f39063a = new CachedXYT(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        f39064b = new PartialXYZT(new XYZ(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        f39065c = new byte[]{-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};
    }

    public static boolean A(byte[] r5, byte[] r6, byte[] r7) {
        if (r6.length == 64) goto L5;
        return false;
    L5:
        byte[] r3 = Arrays.copyOfRange(r6, 32, 64);
        if (n(r3) == true) goto L8;
        return false;
    L8:
        MessageDigest r4 = (MessageDigest) EngineFactory.f41520e.a("SHA-512");
        r4.update(r6, 0, 32);
        r4.update(r7);
        r4.update(r5);
        byte[] r8 = r4.digest();
        t(r8);
        byte[] r9 = f(r8, XYZT.a(r7), r3).c();
        int r10 = 0;
    L9:
        if (r10 >= 32) goto L14;
        if (r9[r10] != r6[r10]) goto L12;
        r10 = r10 + 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    }

    static /* bridge */ /* synthetic */ int a(long[] r3) {
        return k(r3);
    }

    static /* bridge */ /* synthetic */ boolean b(long[] r3) {
        return m(r3);
    }

    static /* bridge */ /* synthetic */ void c(long[] r3, long[] r4) {
        r(r3, r4);
    }

    static /* bridge */ /* synthetic */ void d(long[] r3, long[] r4) {
        s(r3, r4);
    }

    private static void e(PartialXYZT r4, XYZT r5, CachedXYT r6) {
        long[] r3 = new long[10];
        long[] r7 = r4.f39070a.f39072a;
        XYZ r8 = r5.f39075a;
        Field25519.q(r7, r8.f39073b, r8.f39072a);
        long[] r9 = r4.f39070a.f39073b;
        XYZ r10 = r5.f39075a;
        Field25519.o(r9, r10.f39073b, r10.f39072a);
        long[] r11 = r4.f39070a.f39073b;
        Field25519.f(r11, r11, r6.f39067b);
        XYZ r12 = r4.f39070a;
        Field25519.f(r12.f39074c, r12.f39072a, r6.f39066a);
        Field25519.f(r4.f39071b, r5.f39076b, r6.f39068c);
        r6.b(r4.f39070a.f39072a, r5.f39075a.f39074c);
        long[] r13 = r4.f39070a.f39072a;
        Field25519.q(r3, r13, r13);
        XYZ r14 = r4.f39070a;
        Field25519.o(r14.f39072a, r14.f39074c, r14.f39073b);
        XYZ r15 = r4.f39070a;
        long[] r16 = r15.f39073b;
        Field25519.q(r16, r15.f39074c, r16);
        Field25519.q(r4.f39070a.f39074c, r3, r4.f39071b);
        long[] r17 = r4.f39071b;
        Field25519.o(r17, r3, r17);
    }

    private static XYZ f(byte[] r6, XYZT r7, byte[] r8) {
        CachedXYZT[] r3 = new CachedXYZT[8];
        r3[0] = new CachedXYZT(r7);
        PartialXYZT r4 = new PartialXYZT();
        h(r4, r7);
        XYZT r9 = new XYZT(r4);
        int r5 = 1;
    L3:
        if (r5 >= 8) goto L5;
        e(r4, r9, r3[r5 - 1]);
        r3[r5] = new CachedXYZT(new XYZT(r4));
        r5 = r5 + 1;
        goto L3
    L5:
        byte[] r10 = y(r6);
        byte[] r11 = y(r8);
        PartialXYZT r12 = new PartialXYZT(f39064b);
        XYZT r13 = new XYZT();
        int r14 = 255;
    L6:
        if (r14 < 0) goto L13;
        if (r10[r14] != 0) goto L13;
        if (r11[r14] != 0) goto L13;
        r14 = r14 - 1;
    L13:
        if (r14 < 0) goto L26;
        g(r12, new XYZ(r12));
        byte r15 = r10[r14];
        if (r15 <= 0) goto L17;
        e(r12, XYZT.b(r13, r12), r3[r10[r14] / 2]);
    L19:
        byte r16 = r11[r14];
        if (r16 <= 0) goto L22;
        e(r12, XYZT.b(r13, r12), Ed25519Constants.f39081e[r11[r14] / 2]);
    L24:
        r14 = r14 - 1;
        goto L13
    L22:
        if (r16 >= 0) goto L24;
        z(r12, XYZT.b(r13, r12), Ed25519Constants.f39081e[(-r11[r14]) / 2]);
        goto L24
    L17:
        if (r15 >= 0) goto L19;
        z(r12, XYZT.b(r13, r12), r3[(-r10[r14]) / 2]);
        goto L19
    L26:
        return new XYZ(r12);
    }

    private static void g(PartialXYZT r3, XYZ r4) {
        long[] r5 = new long[10];
        Field25519.l(r3.f39070a.f39072a, r4.f39072a);
        Field25519.l(r3.f39070a.f39074c, r4.f39073b);
        Field25519.l(r3.f39071b, r4.f39074c);
        long[] r6 = r3.f39071b;
        Field25519.q(r6, r6, r6);
        Field25519.q(r3.f39070a.f39073b, r4.f39072a, r4.f39073b);
        Field25519.l(r5, r3.f39070a.f39073b);
        XYZ r7 = r3.f39070a;
        Field25519.q(r7.f39073b, r7.f39074c, r7.f39072a);
        XYZ r8 = r3.f39070a;
        long[] r9 = r8.f39074c;
        Field25519.o(r9, r9, r8.f39072a);
        XYZ r10 = r3.f39070a;
        Field25519.o(r10.f39072a, r5, r10.f39073b);
        long[] r11 = r3.f39071b;
        Field25519.o(r11, r11, r3.f39070a.f39074c);
    }

    private static void h(PartialXYZT r3, XYZT r4) {
        g(r3, r4.f39075a);
    }

    private static int i(int r3, int r4) {
        int r5 = (~(r3 ^ r4)) & 255;
        int r6 = r5 & (r5 << 4);
        int r7 = r6 & (r6 << 2);
        return ((r7 & (r7 << 1)) >> 7) & 1;
    }

    public static byte[] j(byte[] r3) {
        MessageDigest r4 = (MessageDigest) EngineFactory.f41520e.a("SHA-512");
        r4.update(r3, 0, 32);
        byte[] r5 = r4.digest();
        r5[0] = (byte) (r5[0] & 248);
        byte r6 = (byte) (r5[31] & 127);
        r5[31] = r6;
        r5[31] = (byte) (r6 | 64);
        return r5;
    }

    private static int k(long[] r3) {
        return Field25519.a(r3)[0] & 1;
    }

    public static void l() {
        if (Ed25519Constants.f39077a == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("Could not initialize Ed25519.");
    }

    private static boolean m(long[] r5) {
        long[] r3 = new long[r5.length + 1];
        System.arraycopy(r5, 0, r3, 0, r5.length);
        Field25519.i(r3);
        byte[] r6 = Field25519.a(r3);
        int r4 = r6.length;
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L8;
        if (r6[r7] != 0) goto L6;
        r7 = r7 + 1;
        goto L3
    L6:
        return true;
    L8:
        return false;
    }

    private static boolean n(byte[] r4) {
        int r3 = 31;
    L4:
        if (r3 < 0) goto L12;
        int r5 = r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = f39065c[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r5 != r6) goto L7;
        r3 = r3 - 1;
        goto L4
    L7:
        if (r5 >= r6) goto L10;
        return true;
    L10:
        return false;
    L12:
        return false;
    }

    private static long o(byte[] r5, int r6) {
        long r3 = (((long) r5[r6]) & 255) | (((long) (r5[r6 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8);
        return (((long) (r5[r6 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 16) | r3;
    }

    private static long p(byte[] r3, int r4) {
        long r5 = o(r3, r4);
        return (((long) (r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 24) | r5;
    }

    private static void q(byte[] r90, byte[] r91, byte[] r92, byte[] r93) {
        long r4 = o(r91, 0) & 2097151;
        long r9 = (p(r91, 2) >> 5) & 2097151;
        long r12 = (o(r91, 5) >> 2) & 2097151;
        long r15 = (p(r91, 7) >> 7) & 2097151;
        long r19 = (p(r91, 10) >> 4) & 2097151;
        long r22 = (o(r91, 13) >> 1) & 2097151;
        long r26 = (p(r91, 15) >> 6) & 2097151;
        long r30 = (o(r91, 18) >> 3) & 2097151;
        long r34 = o(r91, 21) & 2097151;
        long r37 = (p(r91, 23) >> 5) & 2097151;
        long r40 = (o(r91, 26) >> 2) & 2097151;
        long r42 = p(r91, 28) >> 7;
        long r44 = o(r92, 0) & 2097151;
        long r46 = (p(r92, 2) >> 5) & 2097151;
        long r48 = (o(r92, 5) >> 2) & 2097151;
        long r50 = (p(r92, 7) >> 7) & 2097151;
        long r52 = (p(r92, 10) >> 4) & 2097151;
        long r54 = (o(r92, 13) >> 1) & 2097151;
        long r56 = (p(r92, 15) >> 6) & 2097151;
        long r58 = (o(r92, 18) >> 3) & 2097151;
        long r60 = o(r92, 21) & 2097151;
        long r62 = (p(r92, 23) >> 5) & 2097151;
        long r64 = (o(r92, 26) >> 2) & 2097151;
        long r3 = p(r92, 28) >> 7;
        long r66 = o(r93, 0) & 2097151;
        long r68 = (p(r93, 2) >> 5) & 2097151;
        long r70 = (o(r93, 5) >> 2) & 2097151;
        long r72 = (p(r93, 7) >> 7) & 2097151;
        long r74 = (p(r93, 10) >> 4) & 2097151;
        long r76 = (o(r93, 13) >> 1) & 2097151;
        long r78 = (p(r93, 15) >> 6) & 2097151;
        long r80 = (o(r93, 18) >> 3) & 2097151;
        long r82 = o(r93, 21) & 2097151;
        long r84 = (p(r93, 23) >> 5) & 2097151;
        long r67 = r66 + (r4 * r44);
        long r69 = (r68 + (r4 * r46)) + (r9 * r44);
        long r71 = ((r70 + (r4 * r48)) + (r9 * r46)) + (r12 * r44);
        long r73 = (((r72 + (r4 * r50)) + (r9 * r48)) + (r12 * r46)) + (r15 * r44);
        long r75 = ((((r74 + (r4 * r52)) + (r9 * r50)) + (r12 * r48)) + (r15 * r46)) + (r19 * r44);
        long r77 = (((((r76 + (r4 * r54)) + (r9 * r52)) + (r12 * r50)) + (r15 * r48)) + (r19 * r46)) + (r22 * r44);
        long r79 = ((((((r78 + (r4 * r56)) + (r9 * r54)) + (r12 * r52)) + (r15 * r50)) + (r19 * r48)) + (r22 * r46)) + (r26 * r44);
        long r81 = (((((((r80 + (r4 * r58)) + (r9 * r56)) + (r12 * r54)) + (r15 * r52)) + (r19 * r50)) + (r22 * r48)) + (r26 * r46)) + (r30 * r44);
        long r83 = ((((((((r82 + (r4 * r60)) + (r9 * r58)) + (r12 * r56)) + (r15 * r54)) + (r19 * r52)) + (r22 * r50)) + (r26 * r48)) + (r30 * r46)) + (r34 * r44);
        long r85 = (((((((((r84 + (r4 * r62)) + (r9 * r60)) + (r12 * r58)) + (r15 * r56)) + (r19 * r54)) + (r22 * r52)) + (r26 * r50)) + (r30 * r48)) + (r34 * r46)) + (r37 * r44);
        long r17 = ((((((((((((o(r93, 26) >> 2) & 2097151) + (r4 * r64)) + (r9 * r62)) + (r12 * r60)) + (r15 * r58)) + (r19 * r56)) + (r22 * r54)) + (r26 * r52)) + (r30 * r50)) + (r34 * r48)) + (r37 * r46)) + (r40 * r44);
        long r86 = ((((((((((((p(r93, 28) >> 7) + (r4 * r3)) + (r9 * r64)) + (r12 * r62)) + (r15 * r60)) + (r19 * r58)) + (r22 * r56)) + (r26 * r54)) + (r30 * r52)) + (r34 * r50)) + (r37 * r48)) + (r40 * r46)) + (r44 * r42);
        long r10 = ((((((((((r9 * r3) + (r12 * r64)) + (r15 * r62)) + (r19 * r60)) + (r22 * r58)) + (r26 * r56)) + (r30 * r54)) + (r34 * r52)) + (r37 * r50)) + (r40 * r48)) + (r46 * r42);
        long r13 = (((((((((r12 * r3) + (r15 * r64)) + (r19 * r62)) + (r22 * r60)) + (r26 * r58)) + (r30 * r56)) + (r34 * r54)) + (r37 * r52)) + (r40 * r50)) + (r48 * r42);
        long r16 = ((((((((r15 * r3) + (r19 * r64)) + (r22 * r62)) + (r26 * r60)) + (r30 * r58)) + (r34 * r56)) + (r37 * r54)) + (r40 * r52)) + (r50 * r42);
        long r110 = (((((((r19 * r3) + (r22 * r64)) + (r26 * r62)) + (r30 * r60)) + (r34 * r58)) + (r37 * r56)) + (r40 * r54)) + (r52 * r42);
        long r23 = ((((((r22 * r3) + (r26 * r64)) + (r30 * r62)) + (r34 * r60)) + (r37 * r58)) + (r40 * r56)) + (r54 * r42);
        long r27 = (((((r26 * r3) + (r30 * r64)) + (r34 * r62)) + (r37 * r60)) + (r40 * r58)) + (r56 * r42);
        long r31 = ((((r30 * r3) + (r34 * r64)) + (r37 * r62)) + (r40 * r60)) + (r58 * r42);
        long r35 = (((r34 * r3) + (r37 * r64)) + (r40 * r62)) + (r60 * r42);
        long r38 = ((r37 * r3) + (r40 * r64)) + (r62 * r42);
        long r41 = (r40 * r3) + (r64 * r42);
        long r43 = r42 * r3;
        long r5 = (r67 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r610 = r69 + r5;
        long r611 = r67 - (r5 << 21);
        long r6 = (r71 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r710 = r73 + r6;
        long r711 = r71 - (r6 << 21);
        long r7 = (r75 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r712 = r77 + r7;
        long r713 = r75 - (r7 << 21);
        long r8 = (r79 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r87 = r81 + r8;
        long r714 = r79 - (r8 << 21);
        long r11 = (r83 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r88 = r85 + r11;
        long r89 = r83 - (r11 << 21);
        long r14 = (r17 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r810 = r86 + r14;
        long r18 = r17 - (r14 << 21);
        long r20 = (r10 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r111 = r13 + r20;
        long r21 = r10 - (r20 << 21);
        long r24 = (r16 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r112 = r110 + r24;
        long r113 = r16 - (r24 << 21);
        long r25 = (r23 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r28 = r27 + r25;
        long r29 = r23 - (r25 << 21);
        long r32 = (r31 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r36 = r35 + r32;
        long r33 = r31 - (r32 << 21);
        long r39 = (r38 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r45 = r41 + r39;
        long r310 = r38 - (r39 << 21);
        long r47 = (r43 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r49 = (r610 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r715 = r711 + r49;
        long r612 = r610 - (r49 << 21);
        long r410 = (r710 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r716 = r713 + r410;
        long r717 = r710 - (r410 << 21);
        long r411 = (r712 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r718 = r714 + r411;
        long r719 = r712 - (r411 << 21);
        long r412 = (r87 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r811 = r89 + r412;
        long r812 = r87 - (r412 << 21);
        long r413 = (r88 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r114 = r18 + r413;
        long r813 = r88 - (r413 << 21);
        long r414 = (r810 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r51 = r21 + r414;
        long r814 = r810 - (r414 << 21);
        long r415 = (r111 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r115 = r113 + r415;
        long r116 = r111 - (r415 << 21);
        long r416 = (r112 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r210 = r29 + r416;
        long r117 = r112 - (r416 << 21);
        long r417 = (r28 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r311 = r33 + r417;
        long r211 = r28 - (r417 << 21);
        long r418 = (r36 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r312 = r310 + r418;
        long r313 = r36 - (r418 << 21);
        long r419 = (r45 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r420 = (r43 - (r47 << 21)) + r419;
        long r421 = r45 - (r419 << 21);
        long r118 = r117 + (r47 * 136657);
        long r212 = r210 - (r47 * 683901);
        long r119 = ((r116 + (r47 * 654183)) - (r420 * 997805)) + (r421 * 136657);
        long r120 = ((r115 - (r47 * 997805)) + (r420 * 136657)) - (r421 * 683901);
        long r815 = ((((r814 + (r47 * 666643)) + (r420 * 470296)) + (r421 * 654183)) - (r312 * 997805)) + (r313 * 136657);
        long r53 = ((((r51 + (r47 * 470296)) + (r420 * 654183)) - (r421 * 997805)) + (r312 * 136657)) - (r313 * 683901);
        long r720 = r718 + (r311 * 666643);
        long r816 = ((r811 + (r312 * 666643)) + (r313 * 470296)) + (r311 * 654183);
        long r121 = ((((r114 + (r420 * 666643)) + (r421 * 470296)) + (r312 * 654183)) - (r313 * 997805)) + (r311 * 136657);
        long r55 = (r720 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r817 = ((r812 + (r313 * 666643)) + (r311 * 470296)) + r55;
        long r721 = r720 - (r55 << 21);
        long r57 = (r816 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r818 = ((((r813 + (r421 * 666643)) + (r312 * 470296)) + (r313 * 654183)) - (r311 * 997805)) + r57;
        long r819 = r816 - (r57 << 21);
        long r59 = (r121 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r820 = (r815 - (r311 * 683901)) + r59;
        long r122 = r121 - (r59 << 21);
        long r61 = (r53 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r123 = (r119 - (r312 * 683901)) + r61;
        long r63 = r53 - (r61 << 21);
        long r65 = (r120 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r124 = (r118 - (r420 * 683901)) + r65;
        long r125 = r120 - (r65 << 21);
        long r94 = (r212 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r213 = r211 + r94;
        long r214 = r212 - (r94 << 21);
        long r95 = (r817 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r821 = r819 + r95;
        long r822 = r817 - (r95 << 21);
        long r96 = (r818 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r126 = r122 + r96;
        long r823 = r818 - (r96 << 21);
        long r97 = (r820 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r98 = r63 + r97;
        long r824 = r820 - (r97 << 21);
        long r99 = (r123 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r127 = r125 + r99;
        long r128 = r123 - (r99 << 21);
        long r100 = (r124 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r215 = r214 + r100;
        long r129 = r124 - (r100 << 21);
        long r130 = r126 - (r213 * 683901);
        long r825 = ((r821 - (r213 * 997805)) + (r215 * 136657)) - (r129 * 683901);
        long r722 = ((((r721 + (r213 * 470296)) + (r215 * 654183)) - (r129 * 997805)) + (r127 * 136657)) - (r128 * 683901);
        long r613 = r611 + (r98 * 666643);
        long r723 = ((r715 + (r127 * 666643)) + (r128 * 470296)) + (r98 * 654183);
        long r724 = ((((r716 + (r215 * 666643)) + (r129 * 470296)) + (r127 * 654183)) - (r128 * 997805)) + (r98 * 136657);
        long r101 = (r613 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r614 = ((r612 + (r128 * 666643)) + (r98 * 470296)) + r101;
        long r615 = r613 - (r101 << 21);
        long r102 = (r723 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r725 = ((((r717 + (r129 * 666643)) + (r127 * 470296)) + (r128 * 654183)) - (r98 * 997805)) + r102;
        long r726 = r723 - (r102 << 21);
        long r103 = (r724 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r727 = ((((((r719 + (r213 * 666643)) + (r215 * 470296)) + (r129 * 654183)) - (r127 * 997805)) + (r128 * 136657)) - (r98 * 683901)) + r103;
        long r728 = r724 - (r103 << 21);
        long r104 = (r722 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r826 = ((((r822 + (r213 * 654183)) - (r215 * 997805)) + (r129 * 136657)) - (r127 * 683901)) + r104;
        long r729 = r722 - (r104 << 21);
        long r105 = (r825 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r827 = ((r823 + (r213 * 136657)) - (r215 * 683901)) + r105;
        long r828 = r825 - (r105 << 21);
        long r106 = (r130 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r829 = r824 + r106;
        long r131 = r130 - (r106 << 21);
        long r107 = (r614 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r730 = r726 + r107;
        long r616 = r614 - (r107 << 21);
        long r108 = (r725 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r731 = r728 + r108;
        long r732 = r725 - (r108 << 21);
        long r109 = (r727 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r733 = r729 + r109;
        long r734 = r727 - (r109 << 21);
        long r132 = (r826 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r830 = r828 + r132;
        long r831 = r826 - (r132 << 21);
        long r133 = (r827 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r134 = (r829 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r832 = r829 - (r134 << 21);
        long r617 = r615 + (r134 * 666643);
        long r618 = r616 + (r134 * 470296);
        long r735 = r730 + (r134 * 654183);
        long r736 = r732 - (r134 * 997805);
        long r737 = r731 + (r134 * 136657);
        long r738 = r734 - (r134 * 683901);
        long r135 = r617 >> 21;
        long r619 = r618 + r135;
        long r620 = r617 - (r135 << 21);
        long r136 = r619 >> 21;
        long r739 = r735 + r136;
        long r621 = r619 - (r136 << 21);
        long r137 = r739 >> 21;
        long r740 = r736 + r137;
        long r741 = r739 - (r137 << 21);
        long r138 = r740 >> 21;
        long r742 = r737 + r138;
        long r743 = r740 - (r138 << 21);
        long r139 = r742 >> 21;
        long r744 = r738 + r139;
        long r745 = r742 - (r139 << 21);
        long r140 = r744 >> 21;
        long r746 = r733 + r140;
        long r747 = r744 - (r140 << 21);
        long r141 = r746 >> 21;
        long r833 = r831 + r141;
        long r748 = r746 - (r141 << 21);
        long r142 = r833 >> 21;
        long r834 = r830 + r142;
        long r835 = r833 - (r142 << 21);
        long r143 = r834 >> 21;
        long r836 = (r827 - (r133 << 21)) + r143;
        long r837 = r834 - (r143 << 21);
        long r144 = r836 >> 21;
        long r145 = (r131 + r133) + r144;
        long r838 = r836 - (r144 << 21);
        long r146 = r145 >> 21;
        long r839 = r832 + r146;
        long r147 = r145 - (r146 << 21);
        long r148 = r839 >> 21;
        long r840 = r839 - (r148 << 21);
        long r622 = r620 + (666643 * r148);
        long r623 = r621 + (470296 * r148);
        long r749 = r741 + (654183 * r148);
        long r750 = r743 - (997805 * r148);
        long r751 = r745 + (136657 * r148);
        long r752 = r747 - (r148 * 683901);
        long r149 = r622 >> 21;
        long r624 = r623 + r149;
        long r150 = r622 - (r149 << 21);
        long r151 = r624 >> 21;
        long r753 = r749 + r151;
        long r625 = r624 - (r151 << 21);
        long r152 = r753 >> 21;
        long r754 = r750 + r152;
        long r755 = r753 - (r152 << 21);
        long r153 = r754 >> 21;
        long r756 = r751 + r153;
        long r757 = r754 - (r153 << 21);
        long r154 = r756 >> 21;
        long r758 = r752 + r154;
        long r759 = r756 - (r154 << 21);
        long r155 = r758 >> 21;
        long r760 = r748 + r155;
        long r761 = r758 - (r155 << 21);
        long r156 = r760 >> 21;
        long r841 = r835 + r156;
        long r762 = r760 - (r156 << 21);
        long r157 = r841 >> 21;
        long r842 = r837 + r157;
        long r843 = r841 - (r157 << 21);
        long r158 = r842 >> 21;
        long r844 = r838 + r158;
        long r159 = r842 - (r158 << 21);
        long r160 = r844 >> 21;
        long r161 = r147 + r160;
        long r845 = r844 - (r160 << 21);
        long r162 = r161 >> 21;
        long r846 = r840 + r162;
        long r163 = r161 - (r162 << 21);
        r90[0] = (byte) r150;
        r90[1] = (byte) (r150 >> 8);
        r90[2] = (byte) ((r150 >> 16) | (r625 << 5));
        r90[3] = (byte) (r625 >> 3);
        r90[4] = (byte) (r625 >> 11);
        r90[5] = (byte) ((r625 >> 19) | (r755 << 2));
        r90[6] = (byte) (r755 >> 6);
        r90[7] = (byte) ((r755 >> 14) | (r757 << 7));
        r90[8] = (byte) (r757 >> 1);
        r90[9] = (byte) (r757 >> 9);
        r90[10] = (byte) ((r757 >> 17) | (r759 << 4));
        r90[11] = (byte) (r759 >> 4);
        r90[12] = (byte) (r759 >> 12);
        r90[13] = (byte) ((r759 >> 20) | (r761 << 1));
        r90[14] = (byte) (r761 >> 7);
        r90[15] = (byte) ((r761 >> 15) | (r762 << 6));
        r90[16] = (byte) (r762 >> 2);
        r90[17] = (byte) (r762 >> 10);
        r90[18] = (byte) ((r762 >> 18) | (r843 << 3));
        r90[19] = (byte) (r843 >> 5);
        r90[20] = (byte) (r843 >> 13);
        r90[21] = (byte) r159;
        r90[22] = (byte) (r159 >> 8);
        r90[23] = (byte) ((r159 >> 16) | (r845 << 5));
        r90[24] = (byte) (r845 >> 3);
        r90[25] = (byte) (r845 >> 11);
        r90[26] = (byte) ((r845 >> 19) | (r163 << 2));
        r90[27] = (byte) (r163 >> 6);
        r90[28] = (byte) ((r163 >> 14) | (r846 << 7));
        r90[29] = (byte) (r846 >> 1);
        r90[30] = (byte) (r846 >> 9);
        r90[31] = (byte) (r846 >> 17);
    }

    private static void r(long[] r3, long[] r4) {
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = -r4[r5];
        r5 = r5 + 1;
        goto L4
    }

    private static void s(long[] r7, long[] r8) {
        long[] r3 = new long[10];
        long[] r4 = new long[10];
        long[] r5 = new long[10];
        Field25519.l(r3, r8);
        Field25519.l(r4, r3);
        Field25519.l(r4, r4);
        Field25519.f(r4, r8, r4);
        Field25519.f(r3, r3, r4);
        Field25519.l(r3, r3);
        Field25519.f(r3, r4, r3);
        Field25519.l(r4, r3);
        int r6 = 1;
        int r9 = 1;
    L4:
        if (r9 >= 5) goto L6;
        Field25519.l(r4, r4);
        r9 = r9 + 1;
        goto L4
    L6:
        Field25519.f(r3, r4, r3);
        Field25519.l(r4, r3);
        int r10 = 1;
    L7:
        if (r10 >= 10) goto L9;
        Field25519.l(r4, r4);
        r10 = r10 + 1;
        goto L7
    L9:
        Field25519.f(r4, r4, r3);
        Field25519.l(r5, r4);
        int r11 = 1;
    L11:
        if (r11 >= 20) goto L13;
        Field25519.l(r5, r5);
        r11 = r11 + 1;
        goto L11
    L13:
        Field25519.f(r4, r5, r4);
        Field25519.l(r4, r4);
        int r12 = 1;
    L14:
        if (r12 >= 10) goto L16;
        Field25519.l(r4, r4);
        r12 = r12 + 1;
        goto L14
    L16:
        Field25519.f(r3, r4, r3);
        Field25519.l(r4, r3);
        int r13 = 1;
    L18:
        if (r13 >= 50) goto L20;
        Field25519.l(r4, r4);
        r13 = r13 + 1;
        goto L18
    L20:
        Field25519.f(r4, r4, r3);
        Field25519.l(r5, r4);
        int r14 = 1;
    L22:
        if (r14 >= 100) goto L24;
        Field25519.l(r5, r5);
        r14 = r14 + 1;
        goto L22
    L24:
        Field25519.f(r4, r5, r4);
        Field25519.l(r4, r4);
    L25:
        if (r6 >= 50) goto L27;
        Field25519.l(r4, r4);
        r6 = r6 + 1;
        goto L25
    L27:
        Field25519.f(r3, r4, r3);
        Field25519.l(r3, r3);
        Field25519.l(r3, r3);
        Field25519.f(r7, r3, r8);
    }

    private static void t(byte[] r74) {
        long r3 = o(r74, 0) & 2097151;
        long r6 = (p(r74, 2) >> 5) & 2097151;
        long r9 = (o(r74, 5) >> 2) & 2097151;
        long r12 = (p(r74, 7) >> 7) & 2097151;
        long r15 = (p(r74, 10) >> 4) & 2097151;
        long r20 = (o(r74, 13) >> 1) & 2097151;
        long r23 = (p(r74, 15) >> 6) & 2097151;
        long r27 = (o(r74, 18) >> 3) & 2097151;
        long r31 = o(r74, 21) & 2097151;
        long r34 = (p(r74, 23) >> 5) & 2097151;
        long r36 = (o(r74, 26) >> 2) & 2097151;
        long r38 = (p(r74, 28) >> 7) & 2097151;
        long r40 = (p(r74, 31) >> 4) & 2097151;
        long r42 = (o(r74, 34) >> 1) & 2097151;
        long r44 = (p(r74, 36) >> 6) & 2097151;
        long r46 = (o(r74, 39) >> 3) & 2097151;
        long r48 = o(r74, 42) & 2097151;
        long r50 = (p(r74, 44) >> 5) & 2097151;
        long r52 = (o(r74, 47) >> 2) & 2097151;
        long r54 = (p(r74, 49) >> 7) & 2097151;
        long r56 = (p(r74, 52) >> 4) & 2097151;
        long r58 = (o(r74, 55) >> 1) & 2097151;
        long r18 = (p(r74, 57) >> 6) & 2097151;
        long r60 = p(r74, 60) >> 3;
        long r49 = r48 - (r60 * 683901);
        long r45 = ((r44 - (r60 * 997805)) + (r18 * 136657)) - (r58 * 683901);
        long r41 = ((((r40 + (r60 * 470296)) + (r18 * 654183)) - (r58 * 997805)) + (r56 * 136657)) - (r54 * 683901);
        long r24 = r23 + (r52 * 666643);
        long r28 = (r27 + (r54 * 666643)) + (r52 * 470296);
        long r32 = ((r31 + (r56 * 666643)) + (r54 * 470296)) + (r52 * 654183);
        long r35 = (((r34 + (r58 * 666643)) + (r56 * 470296)) + (r54 * 654183)) - (r52 * 997805);
        long r37 = ((((r36 + (r18 * 666643)) + (r58 * 470296)) + (r56 * 654183)) - (r54 * 997805)) + (r52 * 136657);
        long r39 = (((((r38 + (r60 * 666643)) + (r18 * 470296)) + (r58 * 654183)) - (r56 * 997805)) + (r54 * 136657)) - (r52 * 683901);
        long r53 = (r24 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r29 = r28 + r53;
        long r25 = r24 - (r53 << 21);
        long r55 = (r32 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r310 = r35 + r55;
        long r33 = r32 - (r55 << 21);
        long r57 = (r37 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r311 = r39 + r57;
        long r312 = r37 - (r57 << 21);
        long r59 = (r41 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r43 = ((((r42 + (r60 * 654183)) - (r18 * 997805)) + (r58 * 136657)) - (r56 * 683901)) + r59;
        long r47 = r41 - (r59 << 21);
        long r510 = (r45 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r410 = ((r46 + (r60 * 136657)) - (r18 * 683901)) + r510;
        long r411 = r45 - (r510 << 21);
        long r511 = (r49 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r51 = r50 + r511;
        long r412 = r49 - (r511 << 21);
        long r512 = (r29 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r313 = r33 + r512;
        long r210 = r29 - (r512 << 21);
        long r513 = (r310 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r314 = r312 + r513;
        long r315 = r310 - (r513 << 21);
        long r514 = (r311 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r413 = r47 + r514;
        long r316 = r311 - (r514 << 21);
        long r515 = (r43 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r414 = r411 + r515;
        long r415 = r43 - (r515 << 21);
        long r516 = (r410 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r416 = r412 + r516;
        long r417 = r410 - (r516 << 21);
        long r317 = r314 - (r51 * 683901);
        long r318 = ((r313 - (r51 * 997805)) + (r416 * 136657)) - (r417 * 683901);
        long r26 = ((((r25 + (r51 * 470296)) + (r416 * 654183)) - (r417 * 997805)) + (r414 * 136657)) - (r415 * 683901);
        long r4 = r3 + (r413 * 666643);
        long r7 = (r6 + (r415 * 666643)) + (r413 * 470296);
        long r10 = ((r9 + (r414 * 666643)) + (r415 * 470296)) + (r413 * 654183);
        long r13 = (((r12 + (r417 * 666643)) + (r414 * 470296)) + (r415 * 654183)) - (r413 * 997805);
        long r16 = ((((r15 + (r416 * 666643)) + (r417 * 470296)) + (r414 * 654183)) - (r415 * 997805)) + (r413 * 136657);
        long r21 = (((((r20 + (r51 * 666643)) + (r416 * 470296)) + (r417 * 654183)) - (r414 * 997805)) + (r415 * 136657)) - (r413 * 683901);
        long r418 = (r4 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r8 = r7 + r418;
        long r5 = r4 - (r418 << 21);
        long r419 = (r10 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r14 = r13 + r419;
        long r11 = r10 - (r419 << 21);
        long r420 = (r16 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r22 = r21 + r420;
        long r17 = r16 - (r420 << 21);
        long r421 = (r26 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r211 = ((((r210 + (r51 * 654183)) - (r416 * 997805)) + (r417 * 136657)) - (r414 * 683901)) + r421;
        long r212 = r26 - (r421 << 21);
        long r422 = (r318 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r319 = ((r315 + (r51 * 136657)) - (r416 * 683901)) + r422;
        long r320 = r318 - (r422 << 21);
        long r423 = (r317 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r321 = r316 + r423;
        long r322 = r317 - (r423 << 21);
        long r424 = (r8 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r19 = r11 + r424;
        long r30 = r8 - (r424 << 21);
        long r425 = (r14 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r110 = r17 + r425;
        long r111 = r14 - (r425 << 21);
        long r426 = (r22 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r213 = r212 + r426;
        long r214 = r22 - (r426 << 21);
        long r427 = (r211 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r323 = r320 + r427;
        long r215 = r211 - (r427 << 21);
        long r428 = (r319 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r112 = (r321 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
        long r324 = r321 - (r112 << 21);
        long r61 = r5 + (r112 * 666643);
        long r62 = r30 + (r112 * 470296);
        long r63 = r19 + (r112 * 654183);
        long r113 = r111 - (r112 * 997805);
        long r114 = r110 + (r112 * 136657);
        long r216 = r214 - (r112 * 683901);
        long r115 = r61 >> 21;
        long r64 = r62 + r115;
        long r65 = r61 - (r115 << 21);
        long r116 = r64 >> 21;
        long r66 = r63 + r116;
        long r67 = r64 - (r116 << 21);
        long r117 = r66 >> 21;
        long r118 = r113 + r117;
        long r68 = r66 - (r117 << 21);
        long r119 = r118 >> 21;
        long r120 = r114 + r119;
        long r121 = r118 - (r119 << 21);
        long r122 = r120 >> 21;
        long r217 = r216 + r122;
        long r123 = r120 - (r122 << 21);
        long r124 = r217 >> 21;
        long r218 = r213 + r124;
        long r219 = r217 - (r124 << 21);
        long r125 = r218 >> 21;
        long r220 = r215 + r125;
        long r221 = r218 - (r125 << 21);
        long r126 = r220 >> 21;
        long r325 = r323 + r126;
        long r222 = r220 - (r126 << 21);
        long r127 = r325 >> 21;
        long r326 = (r319 - (r428 << 21)) + r127;
        long r327 = r325 - (r127 << 21);
        long r128 = r326 >> 21;
        long r328 = (r322 + r428) + r128;
        long r329 = r326 - (r128 << 21);
        long r129 = r328 >> 21;
        long r330 = r324 + r129;
        long r331 = r328 - (r129 << 21);
        long r130 = r330 >> 21;
        long r332 = r330 - (r130 << 21);
        long r69 = r65 + (666643 * r130);
        long r70 = r67 + (470296 * r130);
        long r71 = r68 + (654183 * r130);
        long r131 = r121 - (997805 * r130);
        long r132 = r123 + (136657 * r130);
        long r223 = r219 - (r130 * 683901);
        long r133 = r69 >> 21;
        long r72 = r70 + r133;
        long r73 = r69 - (r133 << 21);
        long r134 = r72 >> 21;
        long r75 = r71 + r134;
        long r76 = r72 - (r134 << 21);
        long r135 = r75 >> 21;
        long r136 = r131 + r135;
        long r77 = r75 - (r135 << 21);
        long r137 = r136 >> 21;
        long r138 = r132 + r137;
        long r139 = r136 - (r137 << 21);
        long r140 = r138 >> 21;
        long r224 = r223 + r140;
        long r141 = r138 - (r140 << 21);
        long r142 = r224 >> 21;
        long r225 = r221 + r142;
        long r226 = r224 - (r142 << 21);
        long r143 = r225 >> 21;
        long r227 = r222 + r143;
        long r228 = r225 - (r143 << 21);
        long r144 = r227 >> 21;
        long r333 = r327 + r144;
        long r229 = r227 - (r144 << 21);
        long r145 = r333 >> 21;
        long r334 = r329 + r145;
        long r78 = r333 - (r145 << 21);
        long r146 = r334 >> 21;
        long r335 = r331 + r146;
        long r336 = r334 - (r146 << 21);
        long r147 = r335 >> 21;
        long r337 = r332 + r147;
        long r338 = r335 - (r147 << 21);
        r74[0] = (byte) r73;
        r74[1] = (byte) (r73 >> 8);
        r74[2] = (byte) ((r73 >> 16) | (r76 << 5));
        r74[3] = (byte) (r76 >> 3);
        r74[4] = (byte) (r76 >> 11);
        r74[5] = (byte) ((r76 >> 19) | (r77 << 2));
        r74[6] = (byte) (r77 >> 6);
        r74[7] = (byte) ((r77 >> 14) | (r139 << 7));
        r74[8] = (byte) (r139 >> 1);
        r74[9] = (byte) (r139 >> 9);
        r74[10] = (byte) ((r139 >> 17) | (r141 << 4));
        r74[11] = (byte) (r141 >> 4);
        r74[12] = (byte) (r141 >> 12);
        r74[13] = (byte) ((r141 >> 20) | (r226 << 1));
        r74[14] = (byte) (r226 >> 7);
        r74[15] = (byte) ((r226 >> 15) | (r228 << 6));
        r74[16] = (byte) (r228 >> 2);
        r74[17] = (byte) (r228 >> 10);
        r74[18] = (byte) ((r228 >> 18) | (r229 << 3));
        r74[19] = (byte) (r229 >> 5);
        r74[20] = (byte) (r229 >> 13);
        r74[21] = (byte) r78;
        r74[22] = (byte) (r78 >> 8);
        r74[23] = (byte) ((r78 >> 16) | (r336 << 5));
        r74[24] = (byte) (r336 >> 3);
        r74[25] = (byte) (r336 >> 11);
        r74[26] = (byte) ((r336 >> 19) | (r338 << 2));
        r74[27] = (byte) (r338 >> 6);
        r74[28] = (byte) ((r338 >> 14) | (r337 << 7));
        r74[29] = (byte) (r337 >> 1);
        r74[30] = (byte) (r337 >> 9);
        r74[31] = (byte) (r337 >> 17);
    }

    private static XYZ u(byte[] r8) {
        byte[] r3 = new byte[64];
        int r4 = 0;
        int r5 = 0;
    L3:
        int r6 = 1;
        if (r5 >= 32) goto L6;
        int r7 = r5 * 2;
        r3[r7] = (byte) (r8[r5] & 15);
        r3[r7 + 1] = (byte) (((r8[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4) & 15);
        r5 = r5 + 1;
        goto L3
    L6:
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r9 >= 63) goto L10;
        byte r11 = (byte) (r3[r9] + r10);
        r3[r9] = r11;
        int r12 = (r11 + 8) >> 4;
        r3[r9] = (byte) (r11 - (r12 << 4));
        r9 = r9 + 1;
        r10 = r12;
        goto L8
    L10:
        r3[63] = (byte) (r3[63] + r10);
        PartialXYZT r13 = new PartialXYZT(f39064b);
        XYZT r14 = new XYZT();
    L11:
        if (r6 >= 64) goto L13;
        CachedXYT r15 = new CachedXYT(f39063a);
        w(r15, r6 / 2, r3[r6]);
        e(r13, XYZT.b(r14, r13), r15);
        r6 = r6 + 2;
        goto L11
    L13:
        XYZ r16 = new XYZ();
        g(r13, XYZ.a(r16, r13));
        g(r13, XYZ.a(r16, r13));
        g(r13, XYZ.a(r16, r13));
        g(r13, XYZ.a(r16, r13));
    L14:
        if (r4 >= 64) goto L16;
        CachedXYT r17 = new CachedXYT(f39063a);
        w(r17, r4 / 2, r3[r4]);
        e(r13, XYZT.b(r14, r13), r17);
        r4 = r4 + 2;
        goto L14
    L16:
        XYZ r18 = new XYZ(r13);
        if (r18.b() == false) goto L20;
        return r18;
    L20:
        throw new IllegalStateException("arithmetic error in scalar multiplication");
    }

    public static byte[] v(byte[] r3) {
        return u(r3).c();
    }

    private static void w(CachedXYT r6, int r7, byte r8) {
        int r3 = (r8 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 7;
        int r9 = r8 - (((-r3) & r8) << 1);
        CachedXYT[][] r4 = Ed25519Constants.f39080d;
        r6.a(r4[r7][0], i(r9, 1));
        r6.a(r4[r7][1], i(r9, 2));
        r6.a(r4[r7][2], i(r9, 3));
        r6.a(r4[r7][3], i(r9, 4));
        r6.a(r4[r7][4], i(r9, 5));
        r6.a(r4[r7][5], i(r9, 6));
        r6.a(r4[r7][6], i(r9, 7));
        r6.a(r4[r7][7], i(r9, 8));
        long[] r10 = Arrays.copyOf(r6.f39067b, 10);
        long[] r5 = Arrays.copyOf(r6.f39066a, 10);
        long[] r11 = Arrays.copyOf(r6.f39068c, 10);
        r(r11, r11);
        r6.a(new CachedXYT(r10, r5, r11), r3);
    }

    public static byte[] x(byte[] r5, byte[] r6, byte[] r7) {
        byte[] r8 = Arrays.copyOfRange(r5, 0, r5.length);
        MessageDigest r3 = (MessageDigest) EngineFactory.f41520e.a("SHA-512");
        r3.update(r7, 32, 32);
        r3.update(r8);
        byte[] r4 = r3.digest();
        t(r4);
        byte[] r9 = Arrays.copyOfRange(u(r4).c(), 0, 32);
        r3.reset();
        r3.update(r9);
        r3.update(r6);
        r3.update(r8);
        byte[] r10 = r3.digest();
        t(r10);
        byte[] r11 = new byte[32];
        q(r11, r10, r7, r4);
        return Bytes.a(new byte[][]{r9, r11});
    }

    private static byte[] y(byte[] r10) {
        byte[] r3 = new byte[256];
        int r4 = 0;
    L4:
        if (r4 >= 256) goto L6;
        r3[r4] = (byte) (1 & ((r10[r4 >> 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (r4 & 7)));
        r4 = r4 + 1;
        goto L4
    L6:
        int r11 = 0;
    L7:
        if (r11 >= 256) goto L30;
        if (r3[r11] == 0) goto L29;
        int r5 = 1;
    L12:
        if (r5 > 6) goto L29;
        int r6 = r11 + r5;
        if (r6 >= 256) goto L29;
        byte r7 = r3[r6];
        if (r7 == 0) goto L28;
        byte r8 = r3[r11];
        if (((r7 << r5) + r8) > 15) goto L21;
        r3[r11] = (byte) (r8 + (r7 << r5));
        r3[r6] = 0;
        goto L28
    L21:
        if ((r8 - (r7 << r5)) < (-15)) goto L29;
        r3[r11] = (byte) (r8 - (r7 << r5));
    L23:
        if (r6 >= 256) goto L28;
        if (r3[r6] == 0) goto L26;
        r3[r6] = 0;
        r6 = r6 + 1;
        goto L23
    L26:
        r3[r6] = 1;
    L28:
        r5 = r5 + 1;
    L29:
        r11 = r11 + 1;
        goto L7
    L30:
        return r3;
    }

    private static void z(PartialXYZT r4, XYZT r5, CachedXYT r6) {
        long[] r3 = new long[10];
        long[] r7 = r4.f39070a.f39072a;
        XYZ r8 = r5.f39075a;
        Field25519.q(r7, r8.f39073b, r8.f39072a);
        long[] r9 = r4.f39070a.f39073b;
        XYZ r10 = r5.f39075a;
        Field25519.o(r9, r10.f39073b, r10.f39072a);
        long[] r11 = r4.f39070a.f39073b;
        Field25519.f(r11, r11, r6.f39066a);
        XYZ r12 = r4.f39070a;
        Field25519.f(r12.f39074c, r12.f39072a, r6.f39067b);
        Field25519.f(r4.f39071b, r5.f39076b, r6.f39068c);
        r6.b(r4.f39070a.f39072a, r5.f39075a.f39074c);
        long[] r13 = r4.f39070a.f39072a;
        Field25519.q(r3, r13, r13);
        XYZ r14 = r4.f39070a;
        Field25519.o(r14.f39072a, r14.f39074c, r14.f39073b);
        XYZ r15 = r4.f39070a;
        long[] r16 = r15.f39073b;
        Field25519.q(r16, r15.f39074c, r16);
        Field25519.o(r4.f39070a.f39074c, r3, r4.f39071b);
        long[] r17 = r4.f39071b;
        Field25519.q(r17, r3, r17);
    }
}
