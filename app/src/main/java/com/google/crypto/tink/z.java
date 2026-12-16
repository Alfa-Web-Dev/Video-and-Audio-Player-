package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.subtle.RsaSsaPkcs1ProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ z() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return RsaSsaPkcs1ProtoSerialization.d((RsaSsaPkcs1Parameters) r3);
    }
}
