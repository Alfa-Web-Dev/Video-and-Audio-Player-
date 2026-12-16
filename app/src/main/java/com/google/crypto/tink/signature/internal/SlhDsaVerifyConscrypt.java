package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.SlhDsaParameters;
import com.google.crypto.tink.signature.SlhDsaPublicKey;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.EncodedKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public class SlhDsaVerifyConscrypt implements PublicKeyVerify {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41282f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKey f41284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f41287e;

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
        f41282f = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    public SlhDsaVerifyConscrypt(byte[] r3, PublicKey r4, String r5, int r6, Provider r7) {
        this.f41283a = r3;
        this.f41284b = r4;
        this.f41285c = r5;
        this.f41286d = r6;
        this.f41287e = r7;
    }

    public static PublicKeyVerify b(SlhDsaPublicKey r3) {
        if (f41282f.h() == false) goto L11;
        Provider r4 = ConscryptUtil.a();
        if (r4 == null) goto L9;
        return c(r3, r4);
    L9:
        throw new GeneralSecurityException("Obtaining Conscrypt provider failed");
    L11:
        throw new GeneralSecurityException("Can not use SLH-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    }

    public static PublicKeyVerify c(SlhDsaPublicKey r9, Provider r10) {
        if (r10 == null) goto L18;
        if (f41282f.h() == false) goto L16;
        SlhDsaParameters r3 = r9.f();
        if (r3.d() != 64) goto L14;
        if (r3.c() != SlhDsaParameters.HashType.f41086b) goto L14;
        if (r3.e() != SlhDsaParameters.SignatureType.f41090c) goto L14;
        PublicKey r5 = KeyFactory.getInstance("SLH-DSA-SHA2-128S", r10).generatePublic(new RawKeySpec(r9.g().d()));
        return new SlhDsaVerifyConscrypt(r9.c().d(), r5, "SLH-DSA-SHA2-128S", 7856, r10);
    L14:
        throw new GeneralSecurityException("Unsupported SLH-DSA parameters");
    L16:
        throw new GeneralSecurityException("Can not use SLH-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    L18:
        throw new NullPointerException("provider must not be null");
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r4, byte[] r5) {
        if (Util.f(this.f41283a, r4) == false) goto L14;
        if (r4.length != (this.f41283a.length + this.f41286d)) goto L12;
        Signature r3 = Signature.getInstance(this.f41285c, this.f41287e);
        r3.initVerify(this.f41284b);
        r3.update(r5);
        if (r3.verify(r4, this.f41283a.length, this.f41286d) == false) goto L10;
        return;
    L10:
        throw new GeneralSecurityException("Invalid signature");
    L12:
        throw new GeneralSecurityException("Invalid signature length");
    L14:
        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
    }
}
