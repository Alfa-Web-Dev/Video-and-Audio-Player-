package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class RsaSsaPkcs1ProtoSerialization {
    public static RsaSsaPkcs1Parameters a(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.signature.internal.RsaSsaPkcs1ProtoSerialization.g(r3);
    }

    public static RsaSsaPkcs1PrivateKey b(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.RsaSsaPkcs1ProtoSerialization.h(r3, r4);
    }

    public static RsaSsaPkcs1PublicKey c(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.RsaSsaPkcs1ProtoSerialization.i(r3, r4);
    }

    public static ProtoParametersSerialization d(RsaSsaPkcs1Parameters r3) {
        return com.google.crypto.tink.signature.internal.RsaSsaPkcs1ProtoSerialization.l(r3);
    }

    public static ProtoKeySerialization e(RsaSsaPkcs1PrivateKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.RsaSsaPkcs1ProtoSerialization.m(r3, r4);
    }

    public static ProtoKeySerialization f(RsaSsaPkcs1PublicKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.RsaSsaPkcs1ProtoSerialization.n(r3, r4);
    }
}
