package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class VerifiedJwt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RawJwt f39411a;

    public String toString() {
        return "verified{" + String.valueOf(this.f39411a) + "}";
    }
}
