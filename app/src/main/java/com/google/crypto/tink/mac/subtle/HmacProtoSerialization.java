package com.google.crypto.tink.mac.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.HmacParameters;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class HmacProtoSerialization {
    public static HmacKey a(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.mac.internal.HmacProtoSerialization.b(r3, r4);
    }

    public static HmacParameters b(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.mac.internal.HmacProtoSerialization.c(r3);
    }

    public static ProtoKeySerialization c(HmacKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.mac.internal.HmacProtoSerialization.f(r3, r4);
    }

    public static ProtoParametersSerialization d(HmacParameters r3) {
        return com.google.crypto.tink.mac.internal.HmacProtoSerialization.g(r3);
    }
}
