package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.signature.subtle.RsaSsaPkcs1ProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ d0() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return RsaSsaPkcs1ProtoSerialization.a(r3);
    }
}
