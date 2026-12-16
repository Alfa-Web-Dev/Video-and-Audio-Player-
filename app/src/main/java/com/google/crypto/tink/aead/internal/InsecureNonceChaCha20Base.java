package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.subtle.Bytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes4.dex */
abstract class InsecureNonceChaCha20Base {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int[] f38738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38739b;

    public InsecureNonceChaCha20Base(byte[] r3, int r4) {
        if (r3.length != 32) goto L7;
        this.f38738a = ChaCha20Util.h(r3);
        this.f38739b = r4;
        return;
    L7:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    }

    private void f(byte[] r7, ByteBuffer r8, ByteBuffer r9) {
        if (r7.length != e()) goto L13;
        int r3 = r9.remaining();
        int r4 = r3 / 64;
        int r5 = r4 + 1;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L11;
        ByteBuffer r10 = a(r7, this.f38739b + r6);
        if (r6 != r4) goto L9;
        Bytes.c(r8, r9, r10, r3 % 64);
    L10:
        r6 = r6 + 1;
        goto L5
    L9:
        Bytes.c(r8, r9, r10, 64);
        goto L10
    L11:
        return;
    L13:
        throw new GeneralSecurityException("The nonce length (in bytes) must be " + e());
    }

    ByteBuffer a(byte[] r5, int r6) {
        int[] r7 = b(ChaCha20Util.h(r5), r6);
        int[] r8 = (int[]) r7.clone();
        ChaCha20Util.f(r8);
        int r3 = 0;
    L4:
        if (r3 >= r7.length) goto L6;
        r7[r3] = r7[r3] + r8[r3];
        r3 = r3 + 1;
        goto L4
    L6:
        ByteBuffer r9 = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        r9.asIntBuffer().put(r7, 0, 16);
        return r9;
    }

    abstract int[] b(int[] r3, int r4);

    public byte[] c(byte[] r3, ByteBuffer r4) {
        ByteBuffer r5 = ByteBuffer.allocate(r4.remaining());
        f(r3, r5, r4);
        return r5.array();
    }

    public void d(ByteBuffer r3, byte[] r4, byte[] r5) {
        if (r3.remaining() < r5.length) goto L7;
        f(r4, r3, ByteBuffer.wrap(r5));
        return;
    L7:
        throw new IllegalArgumentException("Given ByteBuffer output is too small");
    }

    abstract int e();
}
