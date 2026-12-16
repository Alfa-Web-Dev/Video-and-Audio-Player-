package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.mac.HmacParameters;
import com.google.crypto.tink.mac.subtle.HmacProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ b() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return HmacProtoSerialization.d((HmacParameters) r3);
    }
}
