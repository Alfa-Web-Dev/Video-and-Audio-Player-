package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.signature.internal.Ed25519KeyCreator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements KeyCreator {
    public /* synthetic */ k() {
    }

    @Override // com.google.crypto.tink.internal.KeyCreator
    public final Key a(Parameters r3, Integer r4) {
        return Ed25519KeyCreator.a((Ed25519Parameters) r3, r4);
    }
}
