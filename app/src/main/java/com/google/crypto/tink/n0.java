package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.signature.subtle.RsaSsaPssProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n0 implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ n0() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return RsaSsaPssProtoSerialization.a(r3);
    }
}
