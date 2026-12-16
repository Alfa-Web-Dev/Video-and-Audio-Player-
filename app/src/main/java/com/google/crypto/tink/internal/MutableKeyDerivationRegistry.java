package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public final class MutableKeyDerivationRegistry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MutableKeyDerivationRegistry f39136b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f39137a;

    public interface InsecureKeyCreator<ParametersT extends Parameters> {
        Key a(Parameters r3, InputStream r4, Integer r5, SecretKeyAccess r6);
    }

    static {
        f39136b = new MutableKeyDerivationRegistry();
    }

    public MutableKeyDerivationRegistry() {
        this.f39137a = new ConcurrentHashMap();
    }

    private Key c(Parameters r3, InputStream r4, Integer r5, SecretKeyAccess r6) {
        InsecureKeyCreator r7 = (InsecureKeyCreator) this.f39137a.get(r3.getClass());
        if (r7 == null) goto L7;
        return r7.a(r3, r4, r5, r6);
    L7:
        throw new GeneralSecurityException("Cannot use key derivation to derive key for parameters " + String.valueOf(r3) + ": no key creator for this class was registered.");
    }

    public static MutableKeyDerivationRegistry d() {
        return f39136b;
    }

    public void a(InsecureKeyCreator r3, Class r4) {
        InsecureKeyCreator r5 = (InsecureKeyCreator) this.f39137a.putIfAbsent(r4, r3);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.equals(r3) == false) goto L8;
        return;
    L8:
        throw new GeneralSecurityException("Different key creator for parameters class already inserted");
    }

    public Key b(Parameters r3, InputStream r4, Integer r5, SecretKeyAccess r6) {
        return c(r3, r4, r5, r6);
    }
}
