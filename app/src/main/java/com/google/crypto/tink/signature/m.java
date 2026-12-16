package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.signature.internal.MlDsaKeyCreator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements KeyCreator {
    public /* synthetic */ m() {
    }

    @Override // com.google.crypto.tink.internal.KeyCreator
    public final Key a(Parameters r3, Integer r4) {
        return MlDsaKeyCreator.a((MlDsaParameters) r3, r4);
    }
}
