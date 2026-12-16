package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class PrfBasedKeyDerivationKeyConfigBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProtoBasedConfigurationBuilder f39489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39490b;

    @FunctionalInterface
    public interface KeyFromRandomness<P extends Parameters> {
        Key a(Parameters r3, InputStream r4, Integer r5, SecretKeyAccess r6);
    }

    public PrfBasedKeyDerivationKeyConfigBuilder() {
        this.f39489a = new ProtoBasedConfigurationBuilder();
        this.f39490b = new HashMap();
    }

    public PrfBasedKeyDerivationKeyConfigBuilder a(Class r3, KeyFromRandomness r4) {
        if (this.f39490b.containsKey(r3) == true) goto L7;
        this.f39490b.put(r3, r4);
        return this;
    L7:
        throw new IllegalArgumentException("KeyFromRandomness for " + r3.getName() + " already exists");
    }

    public PrfBasedKeyDerivationKeyConfigBuilder b(String r3, ProtoBasedConfigurationBuilder.KeyParser r4) {
        this.f39489a.b(r3, r4);
        return this;
    }

    public PrfBasedKeyDerivationKeyConfigBuilder c(Class r3, ProtoBasedConfigurationBuilder.KeySerializer r4) {
        this.f39489a.c(r3, r4);
        return this;
    }

    public PrfBasedKeyDerivationKeyConfigBuilder d(String r3, ProtoBasedConfigurationBuilder.ParametersParser r4) {
        this.f39489a.d(r3, r4);
        return this;
    }

    public PrfBasedKeyDerivationKeyConfigBuilder e(Class r3, ProtoBasedConfigurationBuilder.ParametersSerializer r4) {
        this.f39489a.e(r3, r4);
        return this;
    }

    public PrfBasedKeyDerivationKeyConfig f() {
        return new PrfBasedKeyDerivationKeyConfig(this.f39489a.h(), Collections.unmodifiableMap(new HashMap(this.f39490b)));
    }
}
