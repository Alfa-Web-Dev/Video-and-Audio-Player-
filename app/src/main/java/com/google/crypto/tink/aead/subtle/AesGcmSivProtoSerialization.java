package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmSivKey;
import com.google.crypto.tink.aead.AesGcmSivParameters;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class AesGcmSivProtoSerialization {
    public static AesGcmSivKey a(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.aead.internal.AesGcmSivProtoSerialization.a(r3, r4);
    }

    public static AesGcmSivParameters b(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.aead.internal.AesGcmSivProtoSerialization.b(r3);
    }

    public static ProtoKeySerialization c(AesGcmSivKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.aead.internal.AesGcmSivProtoSerialization.e(r3, r4);
    }

    public static ProtoParametersSerialization d(AesGcmSivParameters r3) {
        return com.google.crypto.tink.aead.internal.AesGcmSivProtoSerialization.f(r3);
    }
}
