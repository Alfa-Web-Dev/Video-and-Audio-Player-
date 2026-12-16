package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.subtle.AesGcmJce;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class AesGcmFactory implements AeadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38770a;

    @Override // com.google.crypto.tink.aead.subtle.AeadFactory
    public Aead a(byte[] r3) {
        if (r3.length != b()) goto L7;
        return new AesGcmJce(r3);
    L7:
        throw new GeneralSecurityException(String.format("Symmetric key has incorrect length; expected %s, but got %s", new Object[]{Integer.valueOf(b()), Integer.valueOf(r3.length)}));
    }

    @Override // com.google.crypto.tink.aead.subtle.AeadFactory
    public int b() {
        return this.f38770a;
    }
}
