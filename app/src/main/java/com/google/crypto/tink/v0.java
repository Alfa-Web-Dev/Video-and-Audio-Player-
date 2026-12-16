package com.google.crypto.tink;

import com.google.crypto.tink.aead.subtle.AesGcmProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v0 implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ v0() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return AesGcmProtoSerialization.b(r3);
    }
}
