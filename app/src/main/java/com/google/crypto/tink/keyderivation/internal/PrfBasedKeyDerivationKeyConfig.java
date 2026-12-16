package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.Configuration;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.errorprone.annotations.Immutable;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class PrfBasedKeyDerivationKeyConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Configuration f39487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39488b;

    PrfBasedKeyDerivationKeyConfig(Configuration r3, Map r4) {
        this.f39487a = r3;
        this.f39488b = r4;
    }

    public Key a(Parameters r3, InputStream r4, Integer r5, SecretKeyAccess r6) {
        PrfBasedKeyDerivationKeyConfigBuilder.KeyFromRandomness r7 = (PrfBasedKeyDerivationKeyConfigBuilder.KeyFromRandomness) this.f39488b.get(r3.getClass());
        if (r7 == null) goto L7;
        return r7.a(r3, r4, r5, r6);
    L7:
        throw new GeneralSecurityException("Cannot use key derivation to derive key for parameters " + String.valueOf(r3) + ": unsupported parameters class");
    }

    public Configuration b() {
        return this.f39487a;
    }
}
