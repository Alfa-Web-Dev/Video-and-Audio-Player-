package com.google.crypto.tink;

import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@CheckReturnValue
public final class SecretKeyAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SecretKeyAccess f38474a = null;

    static {
        f38474a = new SecretKeyAccess();
    }

    private SecretKeyAccess() {
    }

    static SecretKeyAccess a() {
        return f38474a;
    }

    public static SecretKeyAccess b(SecretKeyAccess r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
