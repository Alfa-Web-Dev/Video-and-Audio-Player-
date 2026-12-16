package com.google.crypto.tink.prf.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.prf.HmacPrfKey;
import com.google.crypto.tink.prf.HmacPrfParameters;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class HmacPrfProtoSerialization {
    public static HmacPrfKey a(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.prf.internal.HmacPrfProtoSerialization.b(r3, r4);
    }

    public static HmacPrfParameters b(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.prf.internal.HmacPrfProtoSerialization.c(r3);
    }

    public static ProtoKeySerialization c(HmacPrfKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.prf.internal.HmacPrfProtoSerialization.f(r3, r4);
    }

    public static ProtoParametersSerialization d(HmacPrfParameters r3) {
        return com.google.crypto.tink.prf.internal.HmacPrfProtoSerialization.g(r3);
    }
}
