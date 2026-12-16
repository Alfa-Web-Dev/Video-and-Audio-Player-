package com.google.crypto.tink.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.ChaCha20Poly1305Key;
import com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305;
import com.google.crypto.tink.internal.Util;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ChaCha20Poly1305 implements Aead {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InsecureNonceChaCha20Poly1305 f41466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f41467b;

    private ChaCha20Poly1305(byte[] r3, byte[] r4) {
        this.f41466a = new InsecureNonceChaCha20Poly1305(r3);
        this.f41467b = r4;
    }

    public static Aead c(ChaCha20Poly1305Key r3) {
        return new ChaCha20Poly1305(r3.f().d(InsecureSecretKeyAccess.a()), r3.c().d());
    }

    private byte[] d(byte[] r4, byte[] r5) {
        if (r4.length < 28) goto L7;
        byte[] r3 = Arrays.copyOf(r4, 12);
        ByteBuffer r6 = ByteBuffer.wrap(r4, 12, r4.length - 12);
        return this.f41466a.a(r6, r3, r5);
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }

    private byte[] e(byte[] r4, byte[] r5) {
        ByteBuffer r3 = ByteBuffer.allocate(r4.length + 28);
        byte[] r6 = Random.a(12);
        r3.put(r6);
        this.f41466a.b(r3, r6, r4, r5);
        return r3.array();
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r3, byte[] r4) {
        byte[] r5 = e(r3, r4);
        byte[] r6 = this.f41467b;
        if (r6.length != 0) goto L6;
        return r5;
    L6:
        return Bytes.a(new byte[][]{r6, r5});
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r3, byte[] r4) {
        byte[] r5 = this.f41467b;
        if (r5.length != 0) goto L7;
        return d(r3, r4);
    L7:
        if (Util.f(r5, r3) == false) goto L11;
        return d(Arrays.copyOfRange(r3, this.f41467b.length, r3.length), r4);
    L11:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }
}
