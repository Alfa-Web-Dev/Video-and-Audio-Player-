package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.prf.subtle.HmacPrfProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ j() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return HmacPrfProtoSerialization.b(r3);
    }
}
