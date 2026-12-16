package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.signature.subtle.Ed25519ProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ m() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return Ed25519ProtoSerialization.a(r3);
    }
}
