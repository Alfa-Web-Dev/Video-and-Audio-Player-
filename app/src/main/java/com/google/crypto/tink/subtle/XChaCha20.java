package com.google.crypto.tink.subtle;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class XChaCha20 implements IndCpaCipher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InsecureNonceXChaCha20 f41656a;

    @Override // com.google.crypto.tink.subtle.IndCpaCipher
    public byte[] a(byte[] r4) {
        ByteBuffer r3 = ByteBuffer.allocate(r4.length + 24);
        byte[] r5 = Random.a(24);
        r3.put(r5);
        this.f41656a.d(r3, r5, r4);
        return r3.array();
    }

    @Override // com.google.crypto.tink.subtle.IndCpaCipher
    public byte[] b(byte[] r4) {
        if (r4.length < 24) goto L7;
        byte[] r3 = Arrays.copyOf(r4, 24);
        ByteBuffer r5 = ByteBuffer.wrap(r4, 24, r4.length - 24);
        return this.f41656a.c(r3, r5);
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
