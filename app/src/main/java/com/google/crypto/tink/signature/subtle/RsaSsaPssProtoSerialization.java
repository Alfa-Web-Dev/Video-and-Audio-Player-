package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class RsaSsaPssProtoSerialization {
    public static RsaSsaPssParameters a(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.signature.internal.RsaSsaPssProtoSerialization.g(r3);
    }

    public static RsaSsaPssPrivateKey b(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.RsaSsaPssProtoSerialization.h(r3, r4);
    }

    public static RsaSsaPssPublicKey c(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.RsaSsaPssProtoSerialization.i(r3, r4);
    }

    public static ProtoParametersSerialization d(RsaSsaPssParameters r3) {
        return com.google.crypto.tink.signature.internal.RsaSsaPssProtoSerialization.l(r3);
    }

    public static ProtoKeySerialization e(RsaSsaPssPrivateKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.RsaSsaPssProtoSerialization.m(r3, r4);
    }

    public static ProtoKeySerialization f(RsaSsaPssPublicKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.signature.internal.RsaSsaPssProtoSerialization.n(r3, r4);
    }
}
