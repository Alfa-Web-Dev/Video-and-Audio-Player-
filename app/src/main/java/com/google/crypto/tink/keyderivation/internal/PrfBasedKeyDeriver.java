package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.keyderivation.PrfBasedKeyDerivationKey;
import com.google.crypto.tink.subtle.prf.StreamingPrf;
import com.google.errorprone.annotations.Immutable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class PrfBasedKeyDeriver implements KeyDeriver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final StreamingPrf f39495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final KeyFromRandomness f39496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final PrfBasedKeyDerivationKey f39497c;

    @Immutable
    @FunctionalInterface
    public interface KeyFromRandomness {
        Key a(Parameters r3, InputStream r4, Integer r5, SecretKeyAccess r6);
    }

    @FunctionalInterface
    public interface PrfGetter {
        StreamingPrf a(Key r3);
    }

    private PrfBasedKeyDeriver(StreamingPrf r3, KeyFromRandomness r4, PrfBasedKeyDerivationKey r5) {
        this.f39495a = r3;
        this.f39496b = r4;
        this.f39497c = r5;
    }

    public static KeyDeriver b(PrfGetter r3, KeyFromRandomness r4, PrfBasedKeyDerivationKey r5) {
        PrfBasedKeyDeriver r6 = new PrfBasedKeyDeriver(r3.a(r5.f()), r4, r5);
        r6.a(new byte[]{1});
        return r6;
    }

    @Override // com.google.crypto.tink.keyderivation.internal.KeyDeriver
    public Key a(byte[] r5) {
        InputStream r6 = this.f39495a.a(r5);
        return this.f39496b.a(this.f39497c.e().b(), r6, this.f39497c.a(), InsecureSecretKeyAccess.a());
    }
}
