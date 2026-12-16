package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.aead.subtle.XChaCha20Poly1305ProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements ProtoBasedConfigurationBuilder.ParametersParser {
    public /* synthetic */ r() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersParser
    public final Parameters d(ProtoParametersSerialization r3) {
        return XChaCha20Poly1305ProtoSerialization.b(r3);
    }
}
