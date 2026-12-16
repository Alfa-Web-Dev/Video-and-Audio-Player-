package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.CompositeMlDsaParameters;
import com.google.crypto.tink.signature.CompositeMlDsaPublicKey;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.signature.Ed25519PublicKey;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.EncodedKeySpec;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class CompositeMlDsaVerifyConscrypt implements PublicKeyVerify {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41122f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKey f41124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f41127e;

    public static final class RawKeySpec extends EncodedKeySpec {
        public RawKeySpec(byte[] r3) {
            super(r3);
        }

        @Override // java.security.spec.EncodedKeySpec
        public String getFormat() {
            return "raw";
        }
    }

    static {
        f41122f = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private CompositeMlDsaVerifyConscrypt(byte[] r3, PublicKey r4, String r5, int r6, Provider r7) {
        this.f41123a = r3;
        this.f41124b = r4;
        this.f41125c = r5;
        this.f41126d = r6;
        this.f41127e = r7;
    }

    public static PublicKeyVerify b(CompositeMlDsaPublicKey r3) {
        Provider r4 = ConscryptUtil.a();
        if (r4 == null) goto L7;
        return c(r3, r4);
    L7:
        throw new GeneralSecurityException("Obtaining Conscrypt provider failed");
    }

    public static PublicKeyVerify c(CompositeMlDsaPublicKey r12, Provider r13) {
        Objects.requireNonNull(r13);
        if (f41122f.h() == false) goto L39;
        CompositeMlDsaParameters r3 = r12.j();
        byte[] r4 = r12.i().g().d();
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40807b) == false) goto L8;
        byte[] r5 = ((Ed25519PublicKey) r12.h()).h().d();
    L33:
        byte[] r6 = new byte[r4.length + r5.length];
        int r7 = 0;
        System.arraycopy(r4, 0, r6, 0, r4.length);
        System.arraycopy(r5, 0, r6, r4.length, r5.length);
        String r9 = CompositeMlDsaUtil.a(r3);
        PublicKey r8 = KeyFactory.getInstance(r9, r13).generatePublic(new RawKeySpec(r6));
        if (CompositeMlDsaUtil.l(r9) == true) goto L37;
        r7 = CompositeMlDsaUtil.k(r3);
    L37:
        return new CompositeMlDsaVerifyConscrypt(r12.c().d(), r8, r9, r7, r13);
    L8:
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40808c) == false) goto L10;
    L32:
        r5 = EllipticCurves.x(CompositeMlDsaUtil.c(r3), EllipticCurves.PointFormatType.f41509a, ((EcdsaPublicKey) r12.h()).g());
        goto L33
    L10:
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40809d) == true) goto L32;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40810e) == true) goto L32;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40811f) == false) goto L17;
    L31:
        r5 = RsaAsn1Util.f((RsaSsaPssPublicKey) r12.h());
        goto L33
    L17:
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40812g) == true) goto L31;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40813h) == true) goto L31;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40814i) == false) goto L24;
    L30:
        r5 = RsaAsn1Util.d((RsaSsaPkcs1PublicKey) r12.h());
        goto L33
    L24:
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40815j) == true) goto L30;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40816k) == true) goto L30;
        throw new GeneralSecurityException("Unsupported classical algorithm: " + String.valueOf(r3.c()));
    L39:
        throw new GeneralSecurityException("Can not use Composite ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    }

    public static boolean d() {
        if (f41122f.h() == true) goto L5;
        return false;
    L5:
        Provider r3 = ConscryptUtil.a();
        if (r3 != null) goto L12;
        return false;
    L12:
        KeyFactory.getInstance("MLDSA44-Ed25519-SHA512", r3);     // Catch: GeneralSecurityException -> L11
        return true;
    L11:
        return false;
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r4, byte[] r5) {
        if (Util.f(this.f41123a, r4) == false) goto L17;
        if (CompositeMlDsaUtil.l(this.f41125c) == false) goto L7;
    L11:
        Signature r3 = Signature.getInstance(this.f41125c, this.f41127e);
        r3.initVerify(this.f41124b);
        r3.update(r5);
        byte[] r6 = this.f41123a;
        if (r3.verify(r4, r6.length, r4.length - r6.length) == false) goto L15;
        return;
    L15:
        throw new GeneralSecurityException("Invalid signature");
    L7:
        if (r4.length == (this.f41123a.length + this.f41126d)) goto L11;
        throw new GeneralSecurityException("Invalid signature length");
    L17:
        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
    }
}
