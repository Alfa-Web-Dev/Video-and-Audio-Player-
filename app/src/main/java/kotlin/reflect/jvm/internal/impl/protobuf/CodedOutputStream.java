package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class CodedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f89417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final OutputStream f89421e;

    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private CodedOutputStream(OutputStream r3, byte[] r4) {
        this.f89420d = 0;
        this.f89421e = r3;
        this.f89417a = r4;
        this.f89419c = 0;
        this.f89418b = r4.length;
    }

    public static int A(int r3, long r4) {
        return D(r3) + B(r4);
    }

    public static int B(long r3) {
        return w(H(r3));
    }

    public static int C(String r3) {
        byte[] r4 = r3.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L5
        return v(r4.length) + r4.length;
    L5:
        e = move-exception;
        throw new RuntimeException("UTF-8 not supported.", e);
    }

    public static int D(int r3) {
        return v(WireFormat.c(r3, 0));
    }

    public static int E(int r3) {
        return v(r3);
    }

    public static int F(long r3) {
        return w(r3);
    }

    public static int G(int r3) {
        int r4 = r3 << 1;
        return (r3 >> 31) ^ r4;
    }

    public static long H(long r3) {
        long r4 = r3 << 1;
        return (r3 >> 63) ^ r4;
    }

    public static CodedOutputStream J(OutputStream r3, int r4) {
        return new CodedOutputStream(r3, new byte[r4]);
    }

    private void K() {
        OutputStream r3 = this.f89421e;
        if (r3 == null) goto L7;
        r3.write(this.f89417a, 0, this.f89419c);
        this.f89419c = 0;
        return;
    L7:
        throw new OutOfSpaceException();
    }

    public static int a(int r3, boolean r4) {
        return D(r3) + b(r4);
    }

    public static int b(boolean r3) {
        return 1;
    }

    public static int c(byte[] r3) {
        return v(r3.length) + r3.length;
    }

    public static int d(int r3, ByteString r4) {
        return D(r3) + e(r4);
    }

    public static int e(ByteString r3) {
        return v(r3.size()) + r3.size();
    }

    public static int f(int r3, double r4) {
        return D(r3) + g(r4);
    }

    public static int g(double r3) {
        return 8;
    }

    public static int h(int r3, int r4) {
        return D(r3) + i(r4);
    }

    public static int i(int r3) {
        return p(r3);
    }

    public static int j(int r3) {
        return 4;
    }

    public static int k(long r3) {
        return 8;
    }

    public static int l(int r3, float r4) {
        return D(r3) + m(r4);
    }

    public static int m(float r3) {
        return 4;
    }

    public static int n(MessageLite r3) {
        return r3.getSerializedSize();
    }

    public static int o(int r3, int r4) {
        return D(r3) + p(r4);
    }

    public static int p(int r3) {
        if (r3 >= 0) goto L4;
        return 10;
    L4:
        return v(r3);
    }

    public static int q(long r3) {
        return w(r3);
    }

    public static int r(LazyFieldLite r3) {
        int r4 = r3.b();
        return v(r4) + r4;
    }

    public static int s(int r3, MessageLite r4) {
        return D(r3) + t(r4);
    }

    public static int t(MessageLite r3) {
        int r4 = r3.getSerializedSize();
        return v(r4) + r4;
    }

    static int u(int r3) {
        if (r3 <= 4096) goto L5;
        return 4096;
    L5:
        return r3;
    }

    public static int v(int r3) {
        if ((r3 & (-128)) != 0) goto L7;
        return 1;
    L7:
        if ((r3 & (-16384)) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r3) != 0) goto L15;
        return 3;
    L15:
        if ((r3 & (-268435456)) != 0) goto L18;
        return 4;
    L18:
        return 5;
    }

    public static int w(long r4) {
        if (((-128) & r4) != 0) goto L7;
        return 1;
    L7:
        if (((-16384) & r4) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r4) != 0) goto L15;
        return 3;
    L15:
        if (((-268435456) & r4) != 0) goto L19;
        return 4;
    L19:
        if (((-34359738368L) & r4) != 0) goto L23;
        return 5;
    L23:
        if (((-4398046511104L) & r4) != 0) goto L27;
        return 6;
    L27:
        if (((-562949953421312L) & r4) != 0) goto L31;
        return 7;
    L31:
        if (((-72057594037927936L) & r4) != 0) goto L35;
        return 8;
    L35:
        if ((r4 & Long.MIN_VALUE) != 0) goto L38;
        return 9;
    L38:
        return 10;
    }

    public static int x(int r3) {
        return 4;
    }

    public static int y(long r3) {
        return 8;
    }

    public static int z(int r3) {
        return v(G(r3));
    }

    public void I() {
        if (this.f89421e == null) goto L6;
        K();
        return;
    }

    public void L(int r3, boolean r4) {
        w0(r3, 0);
        M(r4);
    }

    public void M(boolean r3) {
        h0(r3 ? 1 : 0);
    }

    public void N(byte[] r3) {
        o0(r3.length);
        k0(r3);
    }

    public void O(int r3, ByteString r4) {
        w0(r3, 2);
        P(r4);
    }

    public void P(ByteString r3) {
        o0(r3.size());
        i0(r3);
    }

    public void Q(int r3, double r4) {
        w0(r3, 1);
        R(r4);
    }

    public void R(double r3) {
        n0(Double.doubleToRawLongBits(r3));
    }

    public void S(int r3, int r4) {
        w0(r3, 0);
        T(r4);
    }

    public void T(int r3) {
        b0(r3);
    }

    public void U(int r3) {
        m0(r3);
    }

    public void V(long r3) {
        n0(r3);
    }

    public void W(int r3, float r4) {
        w0(r3, 5);
        X(r4);
    }

    public void X(float r3) {
        m0(Float.floatToRawIntBits(r3));
    }

    public void Y(int r3, MessageLite r4) {
        w0(r3, 3);
        Z(r4);
        w0(r3, 4);
    }

    public void Z(MessageLite r3) {
        r3.b(this);
    }

    public void a0(int r3, int r4) {
        w0(r3, 0);
        b0(r4);
    }

    public void b0(int r3) {
        if (r3 < 0) goto L5;
        o0(r3);
        return;
    L5:
        p0(r3);
    }

    public void c0(long r3) {
        p0(r3);
    }

    public void d0(int r3, MessageLite r4) {
        w0(r3, 2);
        e0(r4);
    }

    public void e0(MessageLite r3) {
        o0(r3.getSerializedSize());
        r3.b(this);
    }

    public void f0(int r4, MessageLite r5) {
        w0(1, 3);
        x0(2, r4);
        d0(3, r5);
        w0(1, 4);
    }

    public void g0(byte r4) {
        if (this.f89419c != this.f89418b) goto L5;
        K();
    L5:
        byte[] r3 = this.f89417a;
        int r5 = this.f89419c;
        this.f89419c = r5 + 1;
        r3[r5] = r4;
        this.f89420d++;
    }

    public void h0(int r3) {
        g0((byte) r3);
    }

    public void i0(ByteString r3) {
        j0(r3, 0, r3.size());
    }

    public void j0(ByteString r4, int r5, int r6) {
        int r3 = this.f89418b;
        int r7 = this.f89419c;
        if ((r3 - r7) < r6) goto L6;
        r4.i(this.f89417a, r5, r7, r6);
        this.f89419c += r6;
        this.f89420d += r6;
        return;
    L6:
        int r8 = r3 - r7;
        r4.i(this.f89417a, r5, r7, r8);
        int r9 = r5 + r8;
        int r10 = r6 - r8;
        this.f89419c = this.f89418b;
        this.f89420d += r8;
        K();
        if (r10 > this.f89418b) goto L9;
        r4.i(this.f89417a, r9, 0, r10);
        this.f89419c = r10;
    L10:
        this.f89420d += r10;
        return;
    L9:
        r4.E(this.f89421e, r9, r10);
        goto L10
    }

    public void k0(byte[] r3) {
        l0(r3, 0, r3.length);
    }

    public void l0(byte[] r4, int r5, int r6) {
        int r3 = this.f89418b;
        int r7 = this.f89419c;
        if ((r3 - r7) < r6) goto L6;
        System.arraycopy(r4, r5, this.f89417a, r7, r6);
        this.f89419c += r6;
        this.f89420d += r6;
        return;
    L6:
        int r8 = r3 - r7;
        System.arraycopy(r4, r5, this.f89417a, r7, r8);
        int r9 = r5 + r8;
        int r10 = r6 - r8;
        this.f89419c = this.f89418b;
        this.f89420d += r8;
        K();
        if (r10 > this.f89418b) goto L9;
        System.arraycopy(r4, r9, this.f89417a, 0, r10);
        this.f89419c = r10;
    L10:
        this.f89420d += r10;
        return;
    L9:
        this.f89421e.write(r4, r9, r10);
        goto L10
    }

    public void m0(int r3) {
        h0(r3 & 255);
        h0((r3 >> 8) & 255);
        h0((r3 >> 16) & 255);
        h0((r3 >> 24) & 255);
    }

    public void n0(long r3) {
        h0(((int) r3) & 255);
        h0(((int) (r3 >> 8)) & 255);
        h0(((int) (r3 >> 16)) & 255);
        h0(((int) (r3 >> 24)) & 255);
        h0(((int) (r3 >> 32)) & 255);
        h0(((int) (r3 >> 40)) & 255);
        h0(((int) (r3 >> 48)) & 255);
        h0(((int) (r3 >> 56)) & 255);
    }

    public void o0(int r3) {
    L3:
        if ((r3 & (-128)) == 0) goto L4;
        h0((r3 & 127) | 128);
        r3 = r3 >>> 7;
        goto L3
    L4:
        h0(r3);
    }

    public void p0(long r5) {
    L3:
        if (((-128) & r5) == 0) goto L4;
        h0((((int) r5) & 127) | 128);
        r5 = r5 >>> 7;
        goto L3
    L4:
        h0((int) r5);
    }

    public void q0(int r3) {
        m0(r3);
    }

    public void r0(long r3) {
        n0(r3);
    }

    public void s0(int r3) {
        o0(G(r3));
    }

    public void t0(int r3, long r4) {
        w0(r3, 0);
        u0(r4);
    }

    public void u0(long r3) {
        p0(H(r3));
    }

    public void v0(String r3) {
        byte[] r4 = r3.getBytes("UTF-8");
        o0(r4.length);
        k0(r4);
    }

    public void w0(int r3, int r4) {
        o0(WireFormat.c(r3, r4));
    }

    public void x0(int r3, int r4) {
        w0(r3, 0);
        y0(r4);
    }

    public void y0(int r3) {
        o0(r3);
    }

    public void z0(long r3) {
        p0(r3);
    }
}
