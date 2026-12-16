package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.subtle.Ed25519ProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ k() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return Ed25519ProtoSerialization.d((Ed25519Parameters) r3);
    }
}
