package com.google.crypto.tink.util;

import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.subtle.Random;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class SecretBytes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bytes f41677a;

    private SecretBytes(Bytes r3) {
        this.f41677a = r3;
    }

    public static SecretBytes a(byte[] r3, SecretKeyAccess r4) {
        if (r4 == null) goto L6;
        return new SecretBytes(Bytes.a(r3));
    L6:
        throw new NullPointerException("SecretKeyAccess required");
    }

    public static SecretBytes b(int r3) {
        return new SecretBytes(Bytes.a(Random.a(r3)));
    }

    public int c() {
        return this.f41677a.c();
    }

    public byte[] d(SecretKeyAccess r3) {
        if (r3 == null) goto L6;
        return this.f41677a.d();
    L6:
        throw new NullPointerException("SecretKeyAccess required");
    }
}
