package com.google.crypto.tink.prf.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.prf.HkdfPrfKey;
import com.google.crypto.tink.prf.HkdfPrfParameters;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class HkdfPrfProtoSerialization {
    public static HkdfPrfKey a(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.prf.internal.HkdfPrfProtoSerialization.b(r3, r4);
    }

    public static HkdfPrfParameters b(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.prf.internal.HkdfPrfProtoSerialization.c(r3);
    }

    public static ProtoKeySerialization c(HkdfPrfKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.prf.internal.HkdfPrfProtoSerialization.f(r3, r4);
    }

    public static ProtoParametersSerialization d(HkdfPrfParameters r3) {
        return com.google.crypto.tink.prf.internal.HkdfPrfProtoSerialization.g(r3);
    }
}
