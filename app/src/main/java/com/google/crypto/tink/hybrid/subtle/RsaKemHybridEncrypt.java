package com.google.crypto.tink.hybrid.subtle;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.aead.subtle.AeadFactory;
import com.google.crypto.tink.subtle.Hkdf;
import java.nio.ByteBuffer;
import java.security.interfaces.RSAPublicKey;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaKemHybridEncrypt implements HybridEncrypt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPublicKey f39043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f39045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AeadFactory f39046d;

    @Override // com.google.crypto.tink.HybridEncrypt
    public byte[] a(byte[] r6, byte[] r7) {
        byte[] r3 = RsaKem.b(this.f39043a.getModulus());
        byte[] r4 = RsaKem.c(this.f39043a, r3);
        byte[] r8 = Hkdf.b(this.f39044b, r3, this.f39045c, r7, this.f39046d.b());
        byte[] r9 = this.f39046d.a(r8).a(r6, RsaKem.f39042a);
        return ByteBuffer.allocate(r4.length + r9.length).put(r4).put(r9).array();
    }
}
