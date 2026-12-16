package com.google.crypto.tink;

import com.google.crypto.tink.aead.subtle.AesCtrHmacAeadProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ l() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return AesCtrHmacAeadProtoSerialization.b(r3);
    }
}
