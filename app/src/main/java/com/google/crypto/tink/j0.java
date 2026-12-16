package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.subtle.RsaSsaPssProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ j0() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return RsaSsaPssProtoSerialization.d((RsaSsaPssParameters) r3);
    }
}
