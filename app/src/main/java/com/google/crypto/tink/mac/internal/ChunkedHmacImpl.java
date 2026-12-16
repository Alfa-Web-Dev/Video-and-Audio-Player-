package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.mac.ChunkedMac;
import com.google.crypto.tink.mac.HmacKey;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class ChunkedHmacImpl implements ChunkedMac {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f39594b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HmacKey f39595a;

    static {
        f39594b = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
    }

    public ChunkedHmacImpl(HmacKey r3) {
        if (f39594b.h() == false) goto L7;
        this.f39595a = r3;
        return;
    L7:
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
