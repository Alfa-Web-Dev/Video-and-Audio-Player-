package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.signature.subtle.EcdsaProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ t() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return EcdsaProtoSerialization.a(r3);
    }
}
