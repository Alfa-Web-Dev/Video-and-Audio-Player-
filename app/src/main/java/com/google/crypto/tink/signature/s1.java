package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.signature.internal.SlhDsaKeyCreator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s1 implements KeyCreator {
    public /* synthetic */ s1() {
    }

    @Override // com.google.crypto.tink.internal.KeyCreator
    public final Key a(Parameters r3, Integer r4) {
        return SlhDsaKeyCreator.a((SlhDsaParameters) r3, r4);
    }
}
