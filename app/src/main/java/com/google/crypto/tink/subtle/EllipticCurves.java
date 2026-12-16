package com.google.crypto.tink.subtle;

import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.inmobi.media.core.config.models.AdConfig;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

/* JADX INFO: loaded from: classes4.dex */
public final class EllipticCurves {

    public static final enum CurveType extends Enum<CurveType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final CurveType f41502a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CurveType f41503b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CurveType f41504c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ CurveType[] f41505d = null;

        static {
            f41502a = new CurveType("NIST_P256", 0);
            f41503b = new CurveType("NIST_P384", 1);
            f41504c = new CurveType("NIST_P521", 2);
            f41505d = d();
        }

        private CurveType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ CurveType[] d() {
            return new CurveType[]{f41502a, f41503b, f41504c};
        }

        public static CurveType valueOf(String r3) {
            return (CurveType) Enum.valueOf(CurveType.class, r3);
        }

        public static CurveType[] values() {
            return (CurveType[]) f41505d.clone();
        }
    }

    public static final enum EcdsaEncoding extends Enum<EcdsaEncoding> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EcdsaEncoding f41506a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final EcdsaEncoding f41507b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ EcdsaEncoding[] f41508c = null;

        static {
            f41506a = new EcdsaEncoding("IEEE_P1363", 0);
            f41507b = new EcdsaEncoding("DER", 1);
            f41508c = d();
        }

        private EcdsaEncoding(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ EcdsaEncoding[] d() {
            return new EcdsaEncoding[]{f41506a, f41507b};
        }

        public static EcdsaEncoding valueOf(String r3) {
            return (EcdsaEncoding) Enum.valueOf(EcdsaEncoding.class, r3);
        }

        public static EcdsaEncoding[] values() {
            return (EcdsaEncoding[]) f41508c.clone();
        }
    }

    public static final enum PointFormatType extends Enum<PointFormatType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PointFormatType f41509a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final PointFormatType f41510b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PointFormatType f41511c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ PointFormatType[] f41512d = null;

        static {
            f41509a = new PointFormatType("UNCOMPRESSED", 0);
            f41510b = new PointFormatType("COMPRESSED", 1);
            f41511c = new PointFormatType("DO_NOT_USE_CRUNCHY_UNCOMPRESSED", 2);
            f41512d = d();
        }

        private PointFormatType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ PointFormatType[] d() {
            return new PointFormatType[]{f41509a, f41510b, f41511c};
        }

        public static PointFormatType valueOf(String r3) {
            return (PointFormatType) Enum.valueOf(PointFormatType.class, r3);
        }

        public static PointFormatType[] values() {
            return (PointFormatType[]) f41512d.clone();
        }
    }

    static void A(ECPublicKey r3, ECPrivateKey r4) {
    L7:
        e = move-exception;
        throw new GeneralSecurityException(e);
    L3:
        if (t(r3.getParams(), r4.getParams()) == false) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("invalid public key spec");     // Catch: Throwable -> L7
    }

    static void B(byte[] r3, ECPrivateKey r4) {
        EllipticCurve r5 = r4.getParams().getCurve();
        BigInteger r6 = new BigInteger(1, r3);
        if (r6.signum() == (-1)) goto L9;
        if (r6.compareTo(p(r5)) >= 0) goto L9;
        d(r6, true, r5);
        return;
    L9:
        throw new GeneralSecurityException("shared secret is out of range");
    }

    static void a(ECPublicKey r3) {
        EllipticCurvesUtil.b(r3.getW(), r3.getParams().getCurve());
    }

    public static byte[] b(ECPrivateKey r3, ECPublicKey r4) {
        A(r4, r3);
        return c(r3, r4.getW());
    }

    public static byte[] c(ECPrivateKey r3, ECPoint r4) {
        EllipticCurvesUtil.b(r4, r3.getParams().getCurve());
        ECPublicKeySpec r5 = new ECPublicKeySpec(r4, r3.getParams());
        PublicKey r6 = ((KeyFactory) EngineFactory.f41523h.a("EC")).generatePublic(r5);
        KeyAgreement r7 = (KeyAgreement) EngineFactory.f41521f.a("ECDH");
        r7.init(r3);
        r7.doPhase(r6, true);     // Catch: IllegalStateException -> L5
        byte[] r8 = r7.generateSecret();     // Catch: IllegalStateException -> L5
        B(r8, r3);     // Catch: IllegalStateException -> L5
        return r8;
    L5:
        e = move-exception;
        throw new GeneralSecurityException(e);
    }

    private static BigInteger d(BigInteger r3, boolean r4, EllipticCurve r5) {
        BigInteger r6 = p(r5);
        BigInteger r7 = r5.getA();
        BigInteger r8 = r5.getB();
        BigInteger r9 = v(r3.multiply(r3).add(r7).multiply(r3).add(r8).mod(r6), r6);
        if (r4 != r9.testBit(0)) goto L5;
        return r9;
    L5:
        return r6.subtract(r9).mod(r6);
    }

    public static byte[] e(byte[] r8, int r9) {
        if (u(r8) == false) goto L19;
        byte[] r3 = new byte[r9];
        int r4 = 1;
        if ((r8[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 128) goto L7;
        int r5 = 3;
    L8:
        int r6 = r5 + 1;
        int r7 = r5 + 2;
        int r10 = r8[r6];
        if (r8[r7] != 0) goto L11;
        int r11 = 1;
    L12:
        System.arraycopy(r8, r7 + r11, r3, ((r9 / 2) - r10) + r11, r10 - r11);
        int r12 = r7 + (r10 + 1);
        int r13 = r12 + 1;
        int r14 = r8[r12];
        if (r8[r13] == 0) goto L16;
        r4 = 0;
    L16:
        System.arraycopy(r8, r13 + r4, r3, (r9 - r14) + r4, r14 - r4);
        return r3;
    L11:
        r11 = 0;
        goto L12
    L7:
        r5 = 2;
        goto L8
    L19:
        throw new GeneralSecurityException("Invalid DER encoding");
    }

    public static byte[] f(byte[] r7) {
        if ((r7.length % 2) != 0) goto L15;
        if (r7.length == 0) goto L15;
        if (r7.length > 132) goto L15;
        byte[] r3 = z(Arrays.copyOf(r7, r7.length / 2));
        byte[] r8 = z(Arrays.copyOfRange(r7, r7.length / 2, r7.length));
        int r4 = (r3.length + 4) + r8.length;
        if (r4 < 128) goto L11;
        byte[] r5 = new byte[r4 + 3];
        r5[0] = 48;
        r5[1] = -127;
        r5[2] = (byte) r4;
        int r6 = 3;
    L12:
        int r9 = r6 + 1;
        r5[r6] = 2;
        int r10 = r6 + 2;
        r5[r9] = (byte) r3.length;
        System.arraycopy(r3, 0, r5, r10, r3.length);
        int r11 = r10 + r3.length;
        r5[r11] = 2;
        r5[r11 + 1] = (byte) r8.length;
        System.arraycopy(r8, 0, r5, r11 + 2, r8.length);
        return r5;
    L11:
        r5 = new byte[r4 + 2];
        r5[0] = 48;
        r5[1] = (byte) r4;
        r6 = 2;
    L15:
        throw new GeneralSecurityException("Invalid IEEE_P1363 encoding");
    }

    public static int g(EllipticCurve r3) {
        return p(r3).subtract(BigInteger.ONE).bitLength();
    }

    public static int h(EllipticCurve r3) {
        return (g(r3) + 7) / 8;
    }

    public static KeyPair i(CurveType r3) {
        return j(k(r3));
    }

    public static KeyPair j(ECParameterSpec r3) {
        KeyPairGenerator r4 = (KeyPairGenerator) EngineFactory.f41522g.a("EC");
        r4.initialize(r3);
        return r4.generateKeyPair();
    }

    public static ECParameterSpec k(CurveType r3) {
        int r4 = r3.ordinal();
        if (r4 == 0) goto L15;
        if (r4 == 1) goto L13;
        if (r4 != 2) goto L11;
        return s();
    L11:
        throw new NoSuchAlgorithmException("curve not implemented:" + String.valueOf(r3));
    L13:
        return r();
    L15:
        return q();
    }

    public static ECPrivateKey l(CurveType r3, byte[] r4) {
        ECParameterSpec r5 = k(r3);
        ECPrivateKeySpec r6 = new ECPrivateKeySpec(BigIntegerEncoding.a(r4), r5);
        return (ECPrivateKey) ((KeyFactory) EngineFactory.f41523h.a("EC")).generatePrivate(r6);
    }

    public static ECPublicKey m(CurveType r3, PointFormatType r4, byte[] r5) {
        return o(k(r3), r4, r5);
    }

    public static ECPublicKey n(CurveType r3, byte[] r4, byte[] r5) {
        ECParameterSpec r6 = k(r3);
        ECPoint r7 = new ECPoint(new BigInteger(1, r4), new BigInteger(1, r5));
        EllipticCurvesUtil.b(r7, r6.getCurve());
        ECPublicKeySpec r8 = new ECPublicKeySpec(r7, r6);
        return (ECPublicKey) ((KeyFactory) EngineFactory.f41523h.a("EC")).generatePublic(r8);
    }

    public static ECPublicKey o(ECParameterSpec r3, PointFormatType r4, byte[] r5) {
        ECPublicKeySpec r6 = new ECPublicKeySpec(w(r3.getCurve(), r4, r5), r3);
        return (ECPublicKey) ((KeyFactory) EngineFactory.f41523h.a("EC")).generatePublic(r6);
    }

    public static BigInteger p(EllipticCurve r3) {
        return EllipticCurvesUtil.d(r3);
    }

    public static ECParameterSpec q() {
        return EllipticCurvesUtil.f39088a;
    }

    public static ECParameterSpec r() {
        return EllipticCurvesUtil.f39089b;
    }

    public static ECParameterSpec s() {
        return EllipticCurvesUtil.f39090c;
    }

    public static boolean t(ECParameterSpec r3, ECParameterSpec r4) {
        return EllipticCurvesUtil.j(r3, r4);
    }

    public static boolean u(byte[] r11) {
        if (r11.length >= 8) goto L6;
        return false;
    L6:
        if (r11[0] == 48) goto L8;
        return false;
    L8:
        int r3 = r11[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r3 != 129) goto L14;
        r3 = r11[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r3 >= 128) goto L13;
        return false;
    L13:
        int r4 = 2;
    L19:
        if (r3 == ((r11.length - 1) - r4)) goto L22;
        return false;
    L22:
        if (r11[r4 + 1] == 2) goto L24;
        return false;
    L24:
        int r5 = r11[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = (r4 + 3) + r5;
        int r7 = r6 + 1;
        if (r7 < r11.length) goto L27;
        return false;
    L27:
        if (r5 != 0) goto L29;
        return false;
    L29:
        int r8 = r4 + 3;
        byte r9 = r11[r8];
        if ((r9 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 128) goto L32;
        return false;
    L32:
        if (r5 <= 1) goto L38;
        if (r9 != 0) goto L38;
        if ((r11[r4 + 4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >= 128) goto L38;
        return false;
    L38:
        if (r11[r8 + r5] == 2) goto L40;
        return false;
    L40:
        int r10 = r11[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (((r6 + 2) + r10) == r11.length) goto L43;
        return false;
    L43:
        if (r10 != 0) goto L45;
        return false;
    L45:
        byte r12 = r11[(r4 + 5) + r5];
        if ((r12 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 128) goto L48;
        return false;
    L48:
        if (r10 <= 1) goto L53;
        if (r12 != 0) goto L53;
        if ((r11[(r4 + 6) + r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >= 128) goto L53;
        return false;
    L53:
        return true;
    L14:
        if (r3 == 128) goto L54;
        if (r3 > 129) goto L54;
        r4 = 1;
    L54:
        return false;
    }

    private static BigInteger v(BigInteger r9, BigInteger r10) {
        if (r10.signum() != 1) goto L50;
        BigInteger r11 = r9.mod(r10);
        BigInteger r3 = BigInteger.ZERO;
        if (r11.equals(r3) == false) goto L7;
        return r3;
    L7:
        int r4 = 0;
        if (r10.testBit(0) == false) goto L13;
        if (r10.testBit(1) == false) goto L13;
        BigInteger r5 = r11.modPow(r10.add(BigInteger.ONE).shiftRight(2), r10);
    L42:
        if (r5 != null) goto L44;
    L48:
        return r5;
    L44:
        if (r5.multiply(r5).mod(r10).compareTo(r11) == 0) goto L48;
        throw new GeneralSecurityException("Could not find a modular square root");
    L13:
        if (r10.testBit(0) == true) goto L15;
    L41:
        r5 = null;
        goto L42
    L15:
        if (r10.testBit(1) == true) goto L41;
        BigInteger r6 = BigInteger.ONE;
        BigInteger r7 = r10.subtract(r6).shiftRight(1);
    L17:
        BigInteger r8 = r6.multiply(r6).subtract(r11).mod(r10);
        if (r8.equals(BigInteger.ZERO) == true) goto L19;
        BigInteger r12 = r8.modPow(r7, r10);
        BigInteger r13 = BigInteger.ONE;
        if (r12.add(r13).equals(r10) == true) goto L22;
        if (r12.equals(r13) == false) goto L40;
        r6 = r6.add(r13);
        r4 = r4 + 1;
        if (r4 != 128) goto L17;
        if (r10.isProbablePrime(80) == true) goto L17;
        throw new InvalidAlgorithmParameterException("p is not prime");
    L40:
        throw new InvalidAlgorithmParameterException("p is not prime");
    L22:
        BigInteger r14 = r10.add(r13).shiftRight(1);
        int r15 = r14.bitLength() - 2;
        BigInteger r16 = r6;
    L23:
        if (r15 < 0) goto L29;
        BigInteger r17 = r16.multiply(r13);
        r16 = r16.multiply(r16).add(r13.multiply(r13).mod(r10).multiply(r8)).mod(r10);
        BigInteger r18 = r17.add(r17).mod(r10);
        if (r14.testBit(r15) == false) goto L27;
        BigInteger r19 = r16.multiply(r6).add(r18.multiply(r8)).mod(r10);
        r13 = r6.multiply(r18).add(r16).mod(r10);
        r16 = r19;
    L28:
        r15 = r15 - 1;
        goto L23
    L27:
        r13 = r18;
        goto L28
    L29:
        r5 = r16;
        goto L42
    L19:
        return r6;
    L50:
        throw new InvalidAlgorithmParameterException("p must be positive");
    }

    public static ECPoint w(EllipticCurve r6, PointFormatType r7, byte[] r8) {
        int r3 = h(r6);
        int r4 = r7.ordinal();
        boolean r5 = false;
        if (r4 == 0) goto L36;
        if (r4 == 1) goto L15;
        if (r4 != 2) goto L14;
        if (r8.length != (r3 * 2)) goto L12;
        ECPoint r9 = new ECPoint(new BigInteger(1, Arrays.copyOf(r8, r3)), new BigInteger(1, Arrays.copyOfRange(r8, r3, r8.length)));
        EllipticCurvesUtil.b(r9, r6);
        return r9;
    L12:
        throw new GeneralSecurityException("invalid point size");
    L14:
        throw new GeneralSecurityException("invalid format:" + String.valueOf(r7));
    L15:
        BigInteger r10 = p(r6);
        if (r8.length != (r3 + 1)) goto L34;
        byte r11 = r8[0];
        if (r11 != 2) goto L21;
    L23:
        BigInteger r12 = new BigInteger(1, Arrays.copyOfRange(r8, 1, r8.length));
        if (r12.signum() == (-1)) goto L30;
        if (r12.compareTo(r10) >= 0) goto L30;
        return new ECPoint(r12, d(r12, r5, r6));
    L30:
        throw new GeneralSecurityException("x is out of range");
    L21:
        if (r11 != 3) goto L32;
        r5 = true;
        goto L23
    L32:
        throw new GeneralSecurityException("invalid format");
    L34:
        throw new GeneralSecurityException("compressed point has wrong length");
    L36:
        if (r8.length != ((r3 * 2) + 1)) goto L44;
        if (r8[0] != 4) goto L42;
        int r13 = r3 + 1;
        ECPoint r14 = new ECPoint(new BigInteger(1, Arrays.copyOfRange(r8, 1, r13)), new BigInteger(1, Arrays.copyOfRange(r8, r13, r8.length)));
        EllipticCurvesUtil.b(r14, r6);
        return r14;
    L42:
        throw new GeneralSecurityException("invalid point format");
    L44:
        throw new GeneralSecurityException("invalid point size");
    }

    public static byte[] x(CurveType r3, PointFormatType r4, ECPoint r5) {
        return y(k(r3).getCurve(), r4, r5);
    }

    public static byte[] y(EllipticCurve r5, PointFormatType r6, ECPoint r7) {
        EllipticCurvesUtil.b(r7, r5);
        int r8 = h(r5);
        int r3 = r6.ordinal();
        if (r3 == 0) goto L22;
        int r4 = 2;
        if (r3 == 1) goto L17;
        if (r3 != 2) goto L16;
        int r9 = r8 * 2;
        byte[] r10 = new byte[r9];
        byte[] r11 = BigIntegerEncoding.b(r7.getAffineX());
        if (r11.length <= r8) goto L10;
        r11 = Arrays.copyOfRange(r11, r11.length - r8, r11.length);
    L10:
        byte[] r12 = BigIntegerEncoding.b(r7.getAffineY());
        if (r12.length <= r8) goto L13;
        r12 = Arrays.copyOfRange(r12, r12.length - r8, r12.length);
    L13:
        System.arraycopy(r12, 0, r10, r9 - r12.length, r12.length);
        System.arraycopy(r11, 0, r10, r8 - r11.length, r11.length);
        return r10;
    L16:
        throw new GeneralSecurityException("invalid format:" + String.valueOf(r6));
    L17:
        int r13 = r8 + 1;
        byte[] r14 = new byte[r13];
        byte[] r15 = BigIntegerEncoding.b(r7.getAffineX());
        System.arraycopy(r15, 0, r14, r13 - r15.length, r15.length);
        if (r7.getAffineY().testBit(0) == false) goto L20;
        r4 = 3;
    L20:
        r14[0] = (byte) r4;
        return r14;
    L22:
        int r16 = (r8 * 2) + 1;
        byte[] r17 = new byte[r16];
        byte[] r18 = BigIntegerEncoding.b(r7.getAffineX());
        byte[] r19 = BigIntegerEncoding.b(r7.getAffineY());
        System.arraycopy(r19, 0, r17, r16 - r19.length, r19.length);
        System.arraycopy(r18, 0, r17, (r8 + 1) - r18.length, r18.length);
        r17[0] = 4;
        return r17;
    }

    private static byte[] z(byte[] r5) {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= r5.length) goto L9;
        if (r5[r4] != 0) goto L9;
        r4 = r4 + 1;
    L9:
        if (r4 != r5.length) goto L12;
        r4 = r5.length - 1;
    L12:
        if ((r5[r4] & 128) != 128) goto L14;
        r3 = 1;
    L14:
        byte[] r6 = new byte[(r5.length - r4) + r3];
        System.arraycopy(r5, r4, r6, r3, r5.length - r4);
        return r6;
    }
}
