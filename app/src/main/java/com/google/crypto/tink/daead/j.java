package com.google.crypto.tink.daead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.daead.subtle.AesSivProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ j() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return AesSivProtoSerialization.d((AesSivParameters) r3);
    }
}
