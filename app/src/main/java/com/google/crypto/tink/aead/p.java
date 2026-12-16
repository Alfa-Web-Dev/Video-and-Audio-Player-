package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.aead.subtle.XChaCha20Poly1305ProtoSerialization;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements ProtoBasedConfigurationBuilder.ParametersSerializer {
    public /* synthetic */ p() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.ParametersSerializer
    public final ProtoParametersSerialization b(Parameters r3) {
        return XChaCha20Poly1305ProtoSerialization.d((XChaCha20Poly1305Parameters) r3);
    }
}
