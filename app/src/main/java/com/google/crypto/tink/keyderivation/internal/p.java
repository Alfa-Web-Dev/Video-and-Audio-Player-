package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.prf.subtle.HkdfPrfProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ p() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return HkdfPrfProtoSerialization.b(r3);
    }
}
