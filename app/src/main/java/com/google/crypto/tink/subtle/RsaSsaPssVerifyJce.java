package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.signature.internal.RsaSsaPssVerifyConscrypt;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class RsaSsaPssVerifyJce implements PublicKeyVerify {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41584b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final EnumTypeProtoConverter f41585c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f41586d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f41587e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKeyVerify f41588a;

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.RsaSsaPssVerifyJce$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41589a = null;

        static {
            int[] r3 = new int[Enums.HashType.values().length];
            f41589a = r3;
            r3[Enums.HashType.f41527c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f41589a[Enums.HashType.f41528d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f41589a[Enums.HashType.f41529e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    private static final class InternalImpl implements PublicKeyVerify {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RSAPublicKey f41590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Enums.HashType f41591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Enums.HashType f41592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f41593d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f41594e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f41595f;

        /* synthetic */ InternalImpl(RSAPublicKey r3, Enums.HashType r4, Enums.HashType r5, int r6, byte[] r7, byte[] r8, d r9) {
            this(r3, r4, r5, r6, r7, r8);
        }

        private void b(byte[] r19, byte[] r20, int r21) {
            Validators.e(this.f41591b);
            MessageDigest r3 = (MessageDigest) EngineFactory.f41520e.a(SubtleUtil.f(this.f41591b));
            r3.update(r19);
            byte[] r4 = this.f41595f;
            if (r4.length == 0) goto L5;
            r3.update(r4);
        L5:
            byte[] r5 = r3.digest();
            int r6 = r3.getDigestLength();
            int r7 = r20.length;
            if (r7 < ((this.f41593d + r6) + 2)) goto L44;
            byte r8 = 1;
            if (r20[r20.length - 1] != (-68)) goto L42;
            int r9 = r7 - r6;
            int r10 = r9 - 1;
            byte[] r11 = Arrays.copyOf(r20, r10);
            byte[] r12 = Arrays.copyOfRange(r20, r11.length, r11.length + r6);
            int r13 = 0;
        L10:
            int r22 = r13;
            byte r16 = r8;
            int r17 = r10;
            long r14 = (((long) r7) * 8) - ((long) r21);
            if (r13 >= r14) goto L17;
            if (((r11[r22 / 8] >> (7 - (r22 % 8))) & 1) != 0) goto L16;
            r13 = r22 + 1;
            r8 = r16;
            r10 = r17;
            goto L10
        L16:
            throw new GeneralSecurityException("inconsistent");
        L17:
            byte[] r15 = SubtleUtil.d(r12, r17, this.f41592c);
            int r18 = r15.length;
            byte[] r23 = new byte[r18];
            int r110 = 0;
        L18:
            if (r110 >= r18) goto L20;
            r23[r110] = (byte) (r15[r110] ^ r11[r110]);
            r110 = r110 + 1;
            goto L18
        L20:
            int r24 = 0;
        L22:
            if (r24 > r14) goto L24;
            int r111 = r24 / 8;
            r23[r111] = (byte) ((~(r16 << (7 - (r24 % 8)))) & r23[r111]);
            r24 = r24 + 1;
            goto L22
        L24:
            int r25 = 0;
        L25:
            int r112 = this.f41593d;
            if (r25 >= ((r9 - r112) - 2)) goto L33;
            if (r23[r25] != 0) goto L31;
            r25 = r25 + 1;
            goto L25
        L31:
            throw new GeneralSecurityException("inconsistent");
        L33:
            if (r23[(r9 - r112) - 2] != r16) goto L40;
            byte[] r26 = Arrays.copyOfRange(r23, r18 - r112, r18);
            int r27 = r6 + 8;
            byte[] r28 = new byte[this.f41593d + r27];
            System.arraycopy(r5, 0, r28, 8, r5.length);
            System.arraycopy(r26, 0, r28, r27, r26.length);
            if (Bytes.b(r3.digest(r28), r12) == false) goto L38;
            return;
        L38:
            throw new GeneralSecurityException("inconsistent");
        L40:
            throw new GeneralSecurityException("inconsistent");
        L42:
            throw new GeneralSecurityException("inconsistent");
        L44:
            throw new GeneralSecurityException("inconsistent");
        }

        private void c(byte[] r6, byte[] r7) {
            BigInteger r3 = this.f41590a.getPublicExponent();
            BigInteger r4 = this.f41590a.getModulus();
            int r5 = (r4.bitLength() + 7) / 8;
            int r8 = (r4.bitLength() + 6) / 8;
            if (r5 != r6.length) goto L11;
            BigInteger r9 = SubtleUtil.a(r6);
            if (r9.compareTo(r4) >= 0) goto L9;
            b(r7, SubtleUtil.b(r9.modPow(r3, r4), r8), r4.bitLength() - 1);
            return;
        L9:
            throw new GeneralSecurityException("signature out of range");
        L11:
            throw new GeneralSecurityException("invalid signature's length");
        }

        @Override // com.google.crypto.tink.PublicKeyVerify
        public void a(byte[] r3, byte[] r4) {
            byte[] r5 = this.f41594e;
            if (r5.length != 0) goto L7;
            c(r3, r4);
            return;
        L7:
            if (Util.f(r5, r3) == false) goto L11;
            c(Arrays.copyOfRange(r3, this.f41594e.length, r3.length), r4);
            return;
        L11:
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }

        private InternalImpl(RSAPublicKey r3, Enums.HashType r4, Enums.HashType r5, int r6, byte[] r7, byte[] r8) {
            if (TinkFipsUtil.c() == true) goto L11;
            Validators.e(r4);
            if (r4.equals(r5) == false) goto L9;
            Validators.c(r3.getModulus().bitLength());
            Validators.d(r3.getPublicExponent());
            this.f41590a = r3;
            this.f41591b = r4;
            this.f41592c = r5;
            this.f41593d = r6;
            this.f41594e = r7;
            this.f41595f = r8;
            return;
        L9:
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        L11:
            throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
    }

    static {
        f41584b = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
        f41585c = EnumTypeProtoConverter.a().a(Enums.HashType.f41527c, RsaSsaPssParameters.HashType.f41007b).a(Enums.HashType.f41528d, RsaSsaPssParameters.HashType.f41008c).a(Enums.HashType.f41529e, RsaSsaPssParameters.HashType.f41009d).b();
        f41586d = new byte[0];
        f41587e = new byte[]{0};
    }

    public static PublicKeyVerify b(RsaSsaPssPublicKey r9) {
        return RsaSsaPssVerifyConscrypt.c(r9);
    L4:
        RSAPublicKey r3 = (RSAPublicKey) ((KeyFactory) EngineFactory.f41523h.a("RSA")).generatePublic(new RSAPublicKeySpec(r9.g(), r9.h().e()));
        RsaSsaPssParameters r4 = r9.h();
        Enums.HashType r5 = (Enums.HashType) f41585c.c(r4.g());
        Enums.HashType r6 = (Enums.HashType) f41585c.c(r4.c());
        int r7 = r4.f();
        byte[] r8 = r9.c().d();
        if (r9.h().h().equals(RsaSsaPssParameters.Variant.f41013d) == false) goto L8;
        byte[] r10 = f41587e;
    L10:
        return new InternalImpl(r3, r5, r6, r7, r8, r10, null);
    L8:
        r10 = f41586d;
        goto L10
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r3, byte[] r4) {
        this.f41588a.a(r3, r4);
    }
}
