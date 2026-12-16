package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.jwt.internal.JwtMlDsaKeyCreator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 implements KeyCreator {
    public /* synthetic */ e0() {
    }

    @Override // com.google.crypto.tink.internal.KeyCreator
    public final Key a(Parameters r3, Integer r4) {
        return JwtMlDsaKeyCreator.a((JwtMlDsaParameters) r3, r4);
    }
}
