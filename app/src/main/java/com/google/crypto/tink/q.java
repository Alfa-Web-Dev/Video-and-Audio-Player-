package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.subtle.EcdsaProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ q() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return EcdsaProtoSerialization.d((EcdsaParameters) r3);
    }
}
