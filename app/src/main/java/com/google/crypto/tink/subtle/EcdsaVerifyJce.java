package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class EcdsaVerifyJce implements PublicKeyVerify {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41469b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKeyVerify f41470a;

    static {
        f41469b = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
    }

    public static PublicKeyVerify b(EcdsaPublicKey r3) {
        return com.google.crypto.tink.signature.internal.EcdsaVerifyJce.b(r3);
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r3, byte[] r4) {
        this.f41470a.a(r3, r4);
    }
}
