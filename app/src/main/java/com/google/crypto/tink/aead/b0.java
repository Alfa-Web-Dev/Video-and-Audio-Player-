package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.aead.subtle.AesGcmSivProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ b0() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return AesGcmSivProtoSerialization.d((AesGcmSivParameters) r3);
    }
}
