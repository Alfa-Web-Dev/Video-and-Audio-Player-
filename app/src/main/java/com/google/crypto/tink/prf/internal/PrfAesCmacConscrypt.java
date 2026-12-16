package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@AccessesPartialKey
public final class PrfAesCmacConscrypt implements Prf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f39692c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Key f39693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f39694b;

    static {
        f39692c = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private PrfAesCmacConscrypt(byte[] r3, Provider r4) {
        if (f39692c.h() == false) goto L7;
        this.f39693a = new SecretKeySpec(r3, "AES");
        this.f39694b = r4;
        return;
    L7:
        throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
    }

    public static Prf b(AesCmacPrfKey r3) {
        Provider r4 = ConscryptUtil.a();
        if (r4 == null) goto L7;
        Mac.getInstance("AESCMAC", r4);
        return new PrfAesCmacConscrypt(r3.e().d(InsecureSecretKeyAccess.a()), r4);
    L7:
        throw new GeneralSecurityException("Conscrypt not available");
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] r3, int r4) {
        if (r4 > 16) goto L10;
        Mac r5 = Mac.getInstance("AESCMAC", this.f39694b);
        r5.init(this.f39693a);
        byte[] r6 = r5.doFinal(r3);
        if (r4 != r6.length) goto L8;
        return r6;
    L8:
        return Arrays.copyOf(r6, r4);
    L10:
        throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
    }
}
