package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.prf.HmacPrfParameters;
import com.google.crypto.tink.prf.subtle.HmacPrfProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ h() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return HmacPrfProtoSerialization.d((HmacPrfParameters) r3);
    }
}
