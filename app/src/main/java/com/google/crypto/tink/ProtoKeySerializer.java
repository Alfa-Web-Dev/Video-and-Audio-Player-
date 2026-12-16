package com.google.crypto.tink;

/* JADX INFO: loaded from: classes4.dex */
public interface ProtoKeySerializer {
    ProtoKeySerialization a(Key r3, SecretKeyAccess r4);

    ProtoParametersSerialization b(Parameters r3);

    Key c(ProtoKeySerialization r3, SecretKeyAccess r4);

    Parameters d(ProtoParametersSerialization r3);
}
