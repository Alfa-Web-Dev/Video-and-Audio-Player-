package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.MutableKeyDerivationRegistry;
import com.google.crypto.tink.keyderivation.internal.PrfBasedKeyDeriver;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements PrfBasedKeyDeriver.KeyFromRandomness {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MutableKeyDerivationRegistry f39477a;

    public /* synthetic */ c(MutableKeyDerivationRegistry r3) {
        this.f39477a = r3;
    }

    @Override // com.google.crypto.tink.keyderivation.internal.PrfBasedKeyDeriver.KeyFromRandomness
    public final Key a(Parameters r3, InputStream r4, Integer r5, SecretKeyAccess r6) {
        return this.f39477a.b(r3, r4, r5, r6);
    }
}
