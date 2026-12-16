package com.google.crypto.tink.internal;

import androidx.exifinterface.media.ExifInterface;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECField;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: classes4.dex */
public final class EllipticCurvesUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ECParameterSpec f39088a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ECParameterSpec f39089b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ECParameterSpec f39090c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f39091d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f39092e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BigInteger f39093f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BigInteger f39094g = null;

    static class JacobianEcPoint {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final JacobianEcPoint f39095d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        BigInteger f39096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        BigInteger f39097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        BigInteger f39098c;

        static {
            BigInteger r3 = BigInteger.ONE;
            f39095d = new JacobianEcPoint(r3, r3, BigInteger.ZERO);
        }

        JacobianEcPoint(BigInteger r3, BigInteger r4, BigInteger r5) {
            this.f39096a = r3;
            this.f39097b = r4;
            this.f39098c = r5;
        }

        boolean a() {
            return this.f39098c.equals(BigInteger.ZERO);
        }

        ECPoint b(BigInteger r6) {
            if (a() == true) goto L5;
            BigInteger r3 = this.f39098c.modInverse(r6);
            BigInteger r4 = r3.multiply(r3).mod(r6);
            return new ECPoint(this.f39096a.multiply(r4).mod(r6), this.f39097b.multiply(r4).mod(r6).multiply(r3).mod(r6));
        L5:
            return ECPoint.POINT_INFINITY;
        }
    }

    static {
        f39088a = f();
        f39089b = g();
        f39090c = h();
        f39091d = BigInteger.valueOf(2);
        f39092e = BigInteger.valueOf(3);
        f39093f = BigInteger.valueOf(4);
        f39094g = BigInteger.valueOf(8);
    }

    static JacobianEcPoint a(JacobianEcPoint r9, JacobianEcPoint r10, BigInteger r11, BigInteger r12) {
        if (r9.a() == false) goto L6;
        return r10;
    L6:
        if (r10.a() == false) goto L8;
        return r9;
    L8:
        BigInteger r3 = r9.f39098c;
        BigInteger r4 = r3.multiply(r3).mod(r12);
        BigInteger r5 = r10.f39098c;
        BigInteger r6 = r5.multiply(r5).mod(r12);
        BigInteger r7 = r9.f39096a.multiply(r6).mod(r12);
        BigInteger r8 = r10.f39096a.multiply(r4).mod(r12);
        BigInteger r13 = r9.f39097b.multiply(r10.f39098c).mod(r12).multiply(r6).mod(r12);
        BigInteger r14 = r10.f39097b.multiply(r9.f39098c).mod(r12).multiply(r4).mod(r12);
        if (r7.equals(r8) == true) goto L11;
        BigInteger r15 = r8.subtract(r7).mod(r12);
        BigInteger r16 = r15.multiply(f39093f).multiply(r15).mod(r12);
        BigInteger r17 = r15.multiply(r16).mod(r12);
        BigInteger r18 = r14.subtract(r13);
        BigInteger r19 = f39091d;
        BigInteger r20 = r18.multiply(r19).mod(r12);
        BigInteger r21 = r7.multiply(r16).mod(r12);
        BigInteger r22 = r20.multiply(r20).mod(r12).subtract(r17).subtract(r21.multiply(r19)).mod(r12);
        BigInteger r23 = r20.multiply(r21.subtract(r22)).subtract(r13.multiply(r19).multiply(r17)).mod(r12);
        BigInteger r24 = r9.f39098c.add(r10.f39098c);
        return new JacobianEcPoint(r22, r23, r24.multiply(r24).mod(r12).subtract(r4).subtract(r6).multiply(r15).mod(r12));
    L11:
        if (r13.equals(r14) == true) goto L15;
        return JacobianEcPoint.f39095d;
    L15:
        return c(r9, r11, r12);
    }

    public static void b(ECPoint r4, EllipticCurve r5) {
        BigInteger r3 = d(r5);
        BigInteger r6 = r4.getAffineX();
        BigInteger r7 = r4.getAffineY();
        if (r6 == null) goto L23;
        if (r7 == null) goto L23;
        if (r6.signum() == (-1)) goto L21;
        if (r6.compareTo(r3) >= 0) goto L21;
        if (r7.signum() == (-1)) goto L19;
        if (r7.compareTo(r3) >= 0) goto L19;
        if (r7.multiply(r7).mod(r3).equals(r6.multiply(r6).add(r5.getA()).multiply(r6).add(r5.getB()).mod(r3)) == false) goto L17;
        return;
    L17:
        throw new GeneralSecurityException("Point is not on curve");
    L19:
        throw new GeneralSecurityException("y is out of range");
    L21:
        throw new GeneralSecurityException("x is out of range");
    L23:
        throw new GeneralSecurityException("point is at infinity");
    }

    static JacobianEcPoint c(JacobianEcPoint r7, BigInteger r8, BigInteger r9) {
        if (r7.f39097b.equals(BigInteger.ZERO) == true) goto L5;
        BigInteger r3 = r7.f39096a;
        BigInteger r4 = r3.multiply(r3).mod(r9);
        BigInteger r5 = r7.f39097b;
        BigInteger r6 = r5.multiply(r5).mod(r9);
        BigInteger r10 = r6.multiply(r6).mod(r9);
        BigInteger r11 = r7.f39098c;
        BigInteger r12 = r11.multiply(r11).mod(r9);
        BigInteger r13 = r7.f39096a.add(r6);
        BigInteger r14 = r13.multiply(r13).mod(r9).subtract(r4).subtract(r10);
        BigInteger r15 = f39091d;
        BigInteger r16 = r14.multiply(r15);
        BigInteger r17 = r4.multiply(f39092e).add(r8.multiply(r12).multiply(r12).mod(r9));
        BigInteger r18 = r17.multiply(r17).mod(r9).subtract(r16.multiply(r15)).mod(r9);
        BigInteger r19 = r17.multiply(r16.subtract(r18)).mod(r9).subtract(r10.multiply(f39094g)).mod(r9);
        BigInteger r20 = r7.f39097b.add(r7.f39098c);
        return new JacobianEcPoint(r18, r19, r20.multiply(r20).mod(r9).subtract(r6).subtract(r12).mod(r9));
    L5:
        return JacobianEcPoint.f39095d;
    }

    public static BigInteger d(EllipticCurve r3) {
        ECField r4 = r3.getField();
        if ((r4 instanceof ECFieldFp) == false) goto L7;
        return ((ECFieldFp) r4).getP();
    L7:
        throw new GeneralSecurityException("Only curves over prime order fields are supported");
    }

    private static ECParameterSpec e(String r3, String r4, String r5, String r6, String r7) {
        BigInteger r8 = new BigInteger(r3);
        BigInteger r9 = new BigInteger(r4);
        BigInteger r10 = r8.subtract(new BigInteger(ExifInterface.GPS_MEASUREMENT_3D));
        BigInteger r11 = new BigInteger(r5, 16);
        BigInteger r12 = new BigInteger(r6, 16);
        BigInteger r13 = new BigInteger(r7, 16);
        return new ECParameterSpec(new EllipticCurve(new ECFieldFp(r8), r10, r11), new ECPoint(r12, r13), r9, 1);
    }

    private static ECParameterSpec f() {
        return e("115792089210356248762697446949407573530086143415290314195533631308867097853951", "115792089210356248762697446949407573529996955224135760342422259061068512044369", "5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b", "6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296", "4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5");
    }

    private static ECParameterSpec g() {
        return e("39402006196394479212279040100143613805079739270465446667948293404245721771496870329047266088258938001861606973112319", "39402006196394479212279040100143613805079739270465446667946905279627659399113263569398956308152294913554433653942643", "b3312fa7e23ee7e4988e056be3f82d19181d9c6efe8141120314088f5013875ac656398d8a2ed19d2a85c8edd3ec2aef", "aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7", "3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f");
    }

    private static ECParameterSpec h() {
        return e("6864797660130609714981900799081393217269435300143305409394463459185543183397656052122559640661454554977296311391480858037121987999716643812574028291115057151", "6864797660130609714981900799081393217269435300143305409394463459185543183397655394245057746333217197532963996371363321113864768612440380340372808892707005449", "051953eb9618e1c9a1f929a21a0b68540eea2da725b99b315f3b8b489918ef109e156193951ec7e937b1652c0bd3bb1bf073573df883d2c34f1ef451fd46b503f00", "c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66", "11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650");
    }

    public static boolean i(ECParameterSpec r3) {
        if (j(r3, f39088a) == false) goto L5;
        return true;
    L5:
        if (j(r3, f39089b) == false) goto L7;
        return true;
    L7:
        if (j(r3, f39090c) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean j(ECParameterSpec r3, ECParameterSpec r4) {
        if (r3.getCurve().equals(r4.getCurve()) == true) goto L5;
        return false;
    L5:
        if (r3.getGenerator().equals(r4.getGenerator()) == true) goto L7;
        return false;
    L7:
        if (r3.getOrder().equals(r4.getOrder()) == true) goto L9;
        return false;
    L9:
        if (r3.getCofactor() != r4.getCofactor()) goto L16;
        return true;
    L16:
        return false;
    }

    public static ECPoint k(BigInteger r6, ECParameterSpec r7) {
        if (i(r7) == false) goto L22;
        if (r6.signum() != 1) goto L20;
        if (r6.compareTo(r7.getOrder()) >= 0) goto L18;
        EllipticCurve r3 = r7.getCurve();
        ECPoint r4 = r7.getGenerator();
        b(r4, r3);
        BigInteger r8 = r7.getCurve().getA();
        BigInteger r5 = d(r3);
        JacobianEcPoint r9 = l(ECPoint.POINT_INFINITY, r5);
        JacobianEcPoint r10 = l(r4, r5);
        int r11 = r6.bitLength();
    L9:
        if (r11 < 0) goto L15;
        if (r6.testBit(r11) == false) goto L13;
        r9 = a(r9, r10, r8, r5);
        r10 = c(r10, r8, r5);
    L14:
        r11 = r11 - 1;
        goto L9
    L13:
        r10 = a(r9, r10, r8, r5);
        r9 = c(r9, r8, r5);
        goto L14
    L15:
        ECPoint r12 = r9.b(r5);
        b(r12, r3);
        return r12;
    L18:
        throw new GeneralSecurityException("k must be smaller than the order of the generator");
    L20:
        throw new GeneralSecurityException("k must be positive");
    L22:
        throw new GeneralSecurityException("spec must be NIST P256, P384 or P521");
    }

    static JacobianEcPoint l(ECPoint r5, BigInteger r6) {
        if (r5.equals(ECPoint.POINT_INFINITY) == true) goto L5;
        BigInteger r3 = new BigInteger(1, com.google.crypto.tink.subtle.Random.a((r6.bitLength() + 8) / 8)).mod(r6);
        BigInteger r4 = r3.multiply(r3).mod(r6);
        BigInteger r7 = r4.multiply(r3).mod(r6);
        return new JacobianEcPoint(r5.getAffineX().multiply(r4).mod(r6), r5.getAffineY().multiply(r7).mod(r6), r3);
    L5:
        return JacobianEcPoint.f39095d;
    }
}
