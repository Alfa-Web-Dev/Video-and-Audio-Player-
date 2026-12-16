package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.XChaCha20Poly1305Key;
import com.google.crypto.tink.aead.XChaCha20Poly1305Parameters;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class XChaCha20Poly1305ProtoSerialization {
    public static XChaCha20Poly1305Key a(ProtoKeySerialization r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.aead.internal.XChaCha20Poly1305ProtoSerialization.a(r3, r4);
    }

    public static XChaCha20Poly1305Parameters b(ProtoParametersSerialization r3) {
        return com.google.crypto.tink.aead.internal.XChaCha20Poly1305ProtoSerialization.b(r3);
    }

    public static ProtoKeySerialization c(XChaCha20Poly1305Key r3, SecretKeyAccess r4) {
        return com.google.crypto.tink.aead.internal.XChaCha20Poly1305ProtoSerialization.e(r3, r4);
    }

    public static ProtoParametersSerialization d(XChaCha20Poly1305Parameters r3) {
        return com.google.crypto.tink.aead.internal.XChaCha20Poly1305ProtoSerialization.f(r3);
    }
}
