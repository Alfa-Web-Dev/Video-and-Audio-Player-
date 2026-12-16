package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.ChunkedMac;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.Provider;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class ChunkedAesCmacImpl implements ChunkedMac {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f39591b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesCmacKey f39592a;

    static {
        f39591b = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    public ChunkedAesCmacImpl(AesCmacKey r3) {
        this.f39592a = r3;
    }

    public static ChunkedMac a(AesCmacKey r3) {
        if (f39591b.h() == false) goto L11;
        Provider r4 = ConscryptUtil.a();
        if (r4 == null) goto L9;
        return ChunkedAesCmacConscrypt.a(r3, r4);
    L9:
        return new ChunkedAesCmacImpl(r3);
    L11:
        throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
    }
}
