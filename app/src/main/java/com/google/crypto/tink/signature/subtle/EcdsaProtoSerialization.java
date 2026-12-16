package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.signature.EcdsaPublicKey;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class EcdsaProtoSerialization {
    public static EcdsaParameters a(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.signature.internal.EcdsaProtoSerialization.d(r3);
    }

    public static EcdsaPrivateKey b(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.EcdsaProtoSerialization.e(r3, r4);
    }

    public static EcdsaPublicKey c(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.EcdsaProtoSerialization.f(r3, r4);
    }

    public static ProtoParametersSerialization d(EcdsaParameters r3) {
        return com.google.crypto.tink.signature.internal.EcdsaProtoSerialization.i(r3);
    }

    public static ProtoKeySerialization e(EcdsaPrivateKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.EcdsaProtoSerialization.j(r3, r4);
    }

    public static ProtoKeySerialization f(EcdsaPublicKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.EcdsaProtoSerialization.k(r3, r4);
    }
}
