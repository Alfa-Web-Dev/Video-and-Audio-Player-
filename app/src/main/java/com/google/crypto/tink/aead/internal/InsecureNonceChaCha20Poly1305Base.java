package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;

/* JADX INFO: loaded from: classes4.dex */
abstract class InsecureNonceChaCha20Poly1305Base {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f38740c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InsecureNonceChaCha20Base f38741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InsecureNonceChaCha20Base f38742b;

    static {
        f38740c = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    public InsecureNonceChaCha20Poly1305Base(byte[] r3) {
        if (f38740c.h() == false) goto L7;
        this.f38741a = f(r3, 1);
        this.f38742b = f(r3, 0);
        return;
    L7:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    private byte[] d(byte[] r3) {
        ByteBuffer r4 = this.f38742b.a(r3, 0);
        byte[] r5 = new byte[32];
        r4.get(r5);
        return r5;
    }

    private static byte[] e(byte[] r5, ByteBuffer r6) {
        if ((r5.length % 16) != 0) goto L5;
        int r3 = r5.length;
    L6:
        int r4 = r6.remaining();
        int r7 = r4 % 16;
        if (r7 != 0) goto L9;
        int r8 = r4;
    L10:
        int r9 = r8 + r3;
        ByteBuffer r10 = ByteBuffer.allocate(r9 + 16).order(ByteOrder.LITTLE_ENDIAN);
        r10.put(r5);
        r10.position(r3);
        r10.put(r6);
        r10.position(r9);
        r10.putLong(r5.length);
        r10.putLong(r4);
        return r10.array();
    L9:
        r8 = (r4 + 16) - r7;
        goto L10
    L5:
        r3 = (r5.length + 16) - (r5.length % 16);
        goto L6
    }

    public byte[] a(ByteBuffer r5, byte[] r6, byte[] r7) {
        if (r5.remaining() < 16) goto L14;
        int r3 = r5.position();
        byte[] r4 = new byte[16];
        r5.position(r5.limit() - 16);
        r5.get(r4);
        r5.position(r3);
        r5.limit(r5.limit() - 16);
        if (r7 != null) goto L15;
        r7 = new byte[0];
    L15:
        Poly1305.f(d(r6), e(r7, r5), r4);     // Catch: GeneralSecurityException -> L10
        r5.position(r3);
        return this.f38741a.c(r6, r5);
    L10:
        e = move-exception;
        throw new AEADBadTagException(e.toString());
    L14:
        throw new GeneralSecurityException("ciphertext too short");
    }

    public void b(ByteBuffer r4, byte[] r5, byte[] r6, byte[] r7) {
        if (r4.remaining() < (r6.length + 16)) goto L10;
        int r3 = r4.limit();
        int r8 = r4.position();
        this.f38741a.d(r4, r5, r6);
        int r9 = r4.position();
        r4.position(r8);
        r4.limit(r9);
        if (r7 != null) goto L7;
        r7 = new byte[0];
    L7:
        byte[] r10 = Poly1305.a(d(r5), e(r7, r4));
        r4.limit(r3);
        r4.position(r9);
        r4.put(r10);
        return;
    L10:
        throw new IllegalArgumentException("Given ByteBuffer output is too small");
    }

    public byte[] c(byte[] r3, byte[] r4, byte[] r5) {
        if (r4.length > 2147483631) goto L7;
        ByteBuffer r6 = ByteBuffer.allocate(r4.length + 16);
        b(r6, r3, r4, r5);
        return r6.array();
    L7:
        throw new GeneralSecurityException("plaintext too long");
    }

    abstract InsecureNonceChaCha20Base f(byte[] r3, int r4);
}
