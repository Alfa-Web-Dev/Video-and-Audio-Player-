package com.google.crypto.tink;

import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.subtle.AesCtrHmacAeadProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ r0() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return AesCtrHmacAeadProtoSerialization.d((AesCtrHmacAeadParameters) r3);
    }
}
