package com.google.crypto.tink.util;

import com.google.crypto.tink.SecretKeyAccess;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class SecretBigInteger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BigInteger f41676a;

    private SecretBigInteger(BigInteger r3) {
        this.f41676a = r3;
    }

    public static SecretBigInteger a(BigInteger r3, SecretKeyAccess r4) {
        if (r4 == null) goto L6;
        return new SecretBigInteger(r3);
    L6:
        throw new NullPointerException("SecretKeyAccess required");
    }

    public BigInteger b(SecretKeyAccess r3) {
        if (r3 == null) goto L6;
        return this.f41676a;
    L6:
        throw new NullPointerException("SecretKeyAccess required");
    }
}
