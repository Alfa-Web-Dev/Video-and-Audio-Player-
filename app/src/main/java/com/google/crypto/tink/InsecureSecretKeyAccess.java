package com.google.crypto.tink;

import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@CheckReturnValue
public final class InsecureSecretKeyAccess {
    public static SecretKeyAccess a() {
        return SecretKeyAccess.a();
    }
}
