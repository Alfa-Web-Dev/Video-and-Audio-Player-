package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.signature.MlDsaPublicKey;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.EncodedKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class MlDsaVerifyConscrypt implements PublicKeyVerify {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41198f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKey f41200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f41203e;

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
        f41198f = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private MlDsaVerifyConscrypt(byte[] r3, PublicKey r4, String r5, int r6, Provider r7) {
        this.f41199a = r3;
        this.f41200b = r4;
        this.f41201c = r5;
        this.f41202d = r6;
        this.f41203e = r7;
    }

    public static PublicKeyVerify b(MlDsaPublicKey r3) {
        if (f41198f.h() == false) goto L11;
        Provider r4 = ConscryptUtil.a();
        if (r4 == null) goto L9;
        return c(r3, r4);
    L9:
        throw new GeneralSecurityException("Obtaining Conscrypt provider failed");
    L11:
        throw new GeneralSecurityException("Can not use ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    }

    public static PublicKeyVerify c(MlDsaPublicKey r9, Provider r10) {
        if (r10 == null) goto L22;
        if (f41198f.h() == false) goto L20;
        MlDsaParameters.MlDsaInstance r3 = r9.f().c();
        if (r3 != MlDsaParameters.MlDsaInstance.f40904b) goto L10;
        String r4 = "ML-DSA-44";
        PublicKey r5 = KeyFactory.getInstance("ML-DSA-44", r10).generatePublic(new RawKeySpec(r9.g().d()));
        int r6 = 2420;
    L16:
        return new MlDsaVerifyConscrypt(r9.c().d(), r5, r4, r6, r10);
    L10:
        if (r3 != MlDsaParameters.MlDsaInstance.f40905c) goto L13;
        r4 = "ML-DSA-65";
        r5 = KeyFactory.getInstance("ML-DSA-65", r10).generatePublic(new RawKeySpec(r9.g().d()));
        r6 = 3309;
        goto L16
    L13:
        if (r3 != MlDsaParameters.MlDsaInstance.f40906d) goto L18;
        r4 = "ML-DSA-87";
        r5 = KeyFactory.getInstance("ML-DSA-87", r10).generatePublic(new RawKeySpec(r9.g().d()));
        r6 = 4627;
        goto L16
    L18:
        throw new GeneralSecurityException("Unsupported ML-DSA instance: " + String.valueOf(r3));
    L20:
        throw new GeneralSecurityException("Can not use ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    L22:
        throw new NullPointerException("provider must not be null");
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r4, byte[] r5) {
        if (Util.f(this.f41199a, r4) == false) goto L14;
        if (r4.length != (this.f41199a.length + this.f41202d)) goto L12;
        Signature r3 = Signature.getInstance(this.f41201c, this.f41203e);
        r3.initVerify(this.f41200b);
        r3.update(r5);
        if (r3.verify(r4, this.f41199a.length, this.f41202d) == false) goto L10;
        return;
    L10:
        throw new GeneralSecurityException("Invalid signature");
    L12:
        throw new GeneralSecurityException("Invalid signature length");
    L14:
        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
    }
}
