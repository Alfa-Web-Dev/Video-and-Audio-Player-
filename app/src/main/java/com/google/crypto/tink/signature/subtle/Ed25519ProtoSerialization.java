package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PrivateKey;
import com.google.crypto.tink.signature.Ed25519PublicKey;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class Ed25519ProtoSerialization {
    public static Ed25519Parameters a(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.signature.internal.Ed25519ProtoSerialization.b(r3);
    }

    public static Ed25519PrivateKey b(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.Ed25519ProtoSerialization.c(r3, r4);
    }

    public static Ed25519PublicKey c(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.Ed25519ProtoSerialization.d(r3, r4);
    }

    public static ProtoParametersSerialization d(Ed25519Parameters r3) {
        return com.google.crypto.tink.signature.internal.Ed25519ProtoSerialization.g(r3);
    }

    public static ProtoKeySerialization e(Ed25519PrivateKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.Ed25519ProtoSerialization.h(r3, r4);
    }

    public static ProtoKeySerialization f(Ed25519PublicKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.Ed25519ProtoSerialization.i(r3, r4);
    }
}
