package com.google.crypto.tink;

import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.mac.subtle.HmacProtoSerialization;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ e() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return HmacProtoSerialization.b(r3);
    }
}
