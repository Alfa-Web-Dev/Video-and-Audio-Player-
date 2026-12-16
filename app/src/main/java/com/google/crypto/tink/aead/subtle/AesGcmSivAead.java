package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.AesGcmSivKey;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class AesGcmSivAead {
    public static Aead a(AesGcmSivKey r3) {
        if (TinkFipsUtil.AlgorithmFipsCompatibility.f38783a.h() == false) goto L7;
        return AesGcmSiv.f(r3);
    L7:
        throw new GeneralSecurityException("Cannot use AesGcmSiv in FIPS mode");
    }
}
