package com.google.crypto.tink.daead.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.daead.AesSivKey;
import com.google.crypto.tink.daead.AesSivParameters;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class AesSivProtoSerialization {
    public static AesSivKey a(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.daead.internal.AesSivProtoSerialization.b(r3, r4);
    }

    public static AesSivParameters b(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.daead.internal.AesSivProtoSerialization.c(r3);
    }

    public static ProtoKeySerialization c(AesSivKey r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.daead.internal.AesSivProtoSerialization.f(r3, r4);
    }

    public static ProtoParametersSerialization d(AesSivParameters r3) {
        return com.google.crypto.tink.daead.internal.AesSivProtoSerialization.g(r3);
    }
}
