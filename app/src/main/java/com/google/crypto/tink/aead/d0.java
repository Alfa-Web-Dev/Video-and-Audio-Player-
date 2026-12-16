package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.aead.subtle.AesGcmSivProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ d0() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return AesGcmSivProtoSerialization.b(r3);
    }
}
