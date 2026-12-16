package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmKey;
import com.google.crypto.tink.aead.AesGcmParameters;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class AesGcmProtoSerialization {
    public static AesGcmKey a(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.aead.internal.AesGcmProtoSerialization.a(r3, r4);
    }

    public static AesGcmParameters b(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.aead.internal.AesGcmProtoSerialization.b(r3);
    }

    public static ProtoKeySerialization c(AesGcmKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.aead.internal.AesGcmProtoSerialization.e(r3, r4);
    }

    public static ProtoParametersSerialization d(AesGcmParameters r3) {
        return com.google.crypto.tink.aead.internal.AesGcmProtoSerialization.f(r3);
    }
}
