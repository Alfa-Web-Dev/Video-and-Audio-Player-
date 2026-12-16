package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesCtrHmacAeadKey;
import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class AesCtrHmacAeadProtoSerialization {
    public static AesCtrHmacAeadKey a(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.aead.internal.AesCtrHmacAeadProtoSerialization.b(r3, r4);
    }

    public static AesCtrHmacAeadParameters b(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.aead.internal.AesCtrHmacAeadProtoSerialization.c(r3);
    }

    public static ProtoKeySerialization c(AesCtrHmacAeadKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.aead.internal.AesCtrHmacAeadProtoSerialization.f(r3, r4);
    }

    public static ProtoParametersSerialization d(AesCtrHmacAeadParameters r3) {
        return com.google.crypto.tink.aead.internal.AesCtrHmacAeadProtoSerialization.g(r3);
    }
}
