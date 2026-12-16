package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.signature.internal.RsaSsaPssSignConscrypt;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class RsaSsaPssSignJce implements PublicKeySign {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41572b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f41573c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f41574d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKeySign f41575a;

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.RsaSsaPssSignJce$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41576a = null;

        static {
            int[] r3 = new int[Enums.HashType.values().length];
            f41576a = r3;
            r3[Enums.HashType.f41527c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f41576a[Enums.HashType.f41528d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f41576a[Enums.HashType.f41529e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    private static final class InternalImpl implements PublicKeySign {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RSAPrivateCrtKey f41577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RSAPublicKey f41578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Enums.HashType f41579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Enums.HashType f41580d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f41581e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f41582f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f41583g;

        /* synthetic */ InternalImpl(RSAPrivateCrtKey r3, Enums.HashType r4, Enums.HashType r5, int r6, byte[] r7, byte[] r8, c r9) {
            this(r3, r4, r5, r6, r7, r8);
        }

        private byte[] b(byte[] r19, int r20) {
            Validators.e(this.f41579c);
            MessageDigest r3 = (MessageDigest) EngineFactory.f41520e.a(SubtleUtil.f(this.f41579c));
            r3.update(r19);
            byte[] r4 = this.f41583g;
            if (r4.length == 0) goto L5;
            r3.update(r4);
        L5:
            byte[] r5 = r3.digest();
            int r6 = r3.getDigestLength();
            int r7 = 1;
            int r8 = ((r20 - 1) / 8) + 1;
            int r9 = this.f41581e;
            if (r8 < ((r6 + r9) + 2)) goto L17;
            byte[] r10 = Random.a(r9);
            int r11 = r6 + 8;
            byte[] r12 = new byte[this.f41581e + r11];
            System.arraycopy(r5, 0, r12, 8, r6);
            System.arraycopy(r10, 0, r12, r11, r10.length);
            byte[] r13 = r3.digest(r12);
            int r14 = (r8 - r6) - 1;
            byte[] r15 = new byte[r14];
            int r16 = this.f41581e;
            r15[((r8 - r16) - r6) - 2] = 1;
            System.arraycopy(r10, 0, r15, ((r8 - r16) - r6) - 1, r10.length);
            byte[] r17 = SubtleUtil.d(r13, r14, this.f41580d);
            byte[] r18 = new byte[r14];
            int r110 = 0;
        L8:
            if (r110 >= r14) goto L10;
            r18[r110] = (byte) (r15[r110] ^ r17[r110]);
            r110 = r110 + 1;
            goto L8
        L10:
            int r21 = 0;
        L11:
            int r111 = r7;
            if (r21 >= ((((long) r8) * 8) - ((long) r20))) goto L14;
            int r22 = r21 / 8;
            r18[r22] = (byte) ((~(r111 << (7 - (r21 % 8)))) & r18[r22]);
            r21 = r21 + 1;
            r7 = r111;
            goto L11
        L14:
            int r23 = r6 + r14;
            byte[] r24 = new byte[r23 + 1];
            System.arraycopy(r18, 0, r24, 0, r14);
            System.arraycopy(r13, 0, r24, r14, r13.length);
            r24[r23] = -68;
            return r24;
        L17:
            throw new GeneralSecurityException("encoding error");
        }

        private byte[] c(byte[] r3) {
            return d(b(r3, this.f41578b.getModulus().bitLength() - 1));
        }

        private byte[] d(byte[] r6) {
            EngineFactory r3 = EngineFactory.f41517b;
            Cipher r4 = (Cipher) r3.a("RSA/ECB/NOPADDING");
            r4.init(2, this.f41577a);
            byte[] r5 = r4.doFinal(r6);
            Cipher r7 = (Cipher) r3.a("RSA/ECB/NOPADDING");
            r7.init(1, this.f41578b);
            byte[] r8 = r7.doFinal(r5);
            if (new BigInteger(1, r6).equals(new BigInteger(1, r8)) == false) goto L6;
            return r5;
        L6:
            throw new IllegalStateException("Security bug: RSA signature computation error");
        }

        @Override // com.google.crypto.tink.PublicKeySign
        public byte[] a(byte[] r3) {
            byte[] r4 = c(r3);
            byte[] r5 = this.f41582f;
            if (r5.length != 0) goto L6;
            return r4;
        L6:
            return Bytes.a(new byte[][]{r5, r4});
        }

        private InternalImpl(RSAPrivateCrtKey r4, Enums.HashType r5, Enums.HashType r6, int r7, byte[] r8, byte[] r9) {
            if (TinkFipsUtil.c() == true) goto L11;
            Validators.e(r5);
            if (r5.equals(r6) == false) goto L9;
            Validators.c(r4.getModulus().bitLength());
            Validators.d(r4.getPublicExponent());
            this.f41577a = r4;
            this.f41578b = (RSAPublicKey) ((KeyFactory) EngineFactory.f41523h.a("RSA")).generatePublic(new RSAPublicKeySpec(r4.getModulus(), r4.getPublicExponent()));
            this.f41579c = r5;
            this.f41580d = r6;
            this.f41581e = r7;
            this.f41582f = r8;
            this.f41583g = r9;
            return;
        L9:
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        L11:
            throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
    }

    static {
        f41572b = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
        f41573c = new byte[0];
        f41574d = new byte[]{0};
    }

    public static PublicKeySign b(RsaSsaPssPrivateKey r11) {
        return RsaSsaPssSignConscrypt.b(r11);
    L4:
        RSAPrivateCrtKey r3 = (RSAPrivateCrtKey) ((KeyFactory) EngineFactory.f41523h.a("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(r11.n().g(), r11.h().e(), r11.m().b(InsecureSecretKeyAccess.a()), r11.k().b(InsecureSecretKeyAccess.a()), r11.l().b(InsecureSecretKeyAccess.a()), r11.i().b(InsecureSecretKeyAccess.a()), r11.j().b(InsecureSecretKeyAccess.a()), r11.g().b(InsecureSecretKeyAccess.a())));
        RsaSsaPssParameters r4 = r11.h();
        Enums.HashType r5 = (Enums.HashType) RsaSsaPssVerifyJce.f41585c.c(r4.g());
        Enums.HashType r6 = (Enums.HashType) RsaSsaPssVerifyJce.f41585c.c(r4.c());
        int r7 = r4.f();
        byte[] r8 = r11.c().d();
        if (r11.h().h().equals(RsaSsaPssParameters.Variant.f41013d) == false) goto L8;
        byte[] r12 = f41574d;
    L10:
        return new InternalImpl(r3, r5, r6, r7, r8, r12, null);
    L8:
        r12 = f41573c;
        goto L10
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] r3) {
        return this.f41575a.a(r3);
    }
}
