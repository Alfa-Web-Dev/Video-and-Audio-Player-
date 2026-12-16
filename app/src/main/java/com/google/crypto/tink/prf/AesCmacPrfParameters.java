package com.google.crypto.tink.prf;

import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCmacPrfParameters extends PrfParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39618a;

    private AesCmacPrfParameters(int r3) {
        this.f39618a = r3;
    }

    public static AesCmacPrfParameters b(int r3) {
        if (r3 == 16) goto L10;
        if (r3 == 32) goto L10;
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", new Object[]{Integer.valueOf(r3 * 8)}));
    L10:
        return new AesCmacPrfParameters(r3);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return false;
    }

    public int c() {
        return this.f39618a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof AesCmacPrfParameters) == true) goto L6;
        return false;
    L6:
        if (((AesCmacPrfParameters) r3).c() != c()) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesCmacPrfParameters.class, Integer.valueOf(this.f39618a)});
    }

    public String toString() {
        return "AesCmac PRF Parameters (" + this.f39618a + "-byte key)";
    }
}
