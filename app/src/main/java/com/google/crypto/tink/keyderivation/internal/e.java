package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.prf.HkdfPrfParameters;
import com.google.crypto.tink.prf.subtle.HkdfPrfProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ e() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return HkdfPrfProtoSerialization.d((HkdfPrfParameters) r3);
    }
}
