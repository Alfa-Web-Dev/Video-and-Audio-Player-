package com.google.crypto.tink;

import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.aead.subtle.AesGcmProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s0 implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ s0() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return AesGcmProtoSerialization.d((AesGcmParameters) r3);
    }
}
