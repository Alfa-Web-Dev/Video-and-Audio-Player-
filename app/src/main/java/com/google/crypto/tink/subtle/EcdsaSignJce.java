package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class EcdsaSignJce implements PublicKeySign {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKeySign f41468a;

    public static PublicKeySign b(EcdsaPrivateKey r3) {
        return com.google.crypto.tink.signature.internal.EcdsaSignJce.b(r3);
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] r3) {
        return this.f41468a.a(r3);
    }
}
