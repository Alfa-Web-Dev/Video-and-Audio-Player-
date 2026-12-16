package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.XAesGcmKey;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.subtle.PrfAesCmac;
import com.google.crypto.tink.subtle.Random;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class XAesGcm implements Aead {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f38754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Prf f38756c;

    private XAesGcm(byte[] r3, Bytes r4, int r5) {
        this.f38756c = d(r3);
        this.f38754a = r4.d();
        this.f38755b = r5;
    }

    public static Aead c(XAesGcmKey r3) {
        if (r3.h().c() < 8) goto L9;
        if (r3.h().c() > 12) goto L9;
        return new XAesGcm(r3.f().d(InsecureSecretKeyAccess.a()), r3.c(), r3.h().c());
    L9:
        throw new GeneralSecurityException("invalid salt size");
    }

    private static Prf d(byte[] r3) {
        return PrfAesCmac.b(AesCmacPrfKey.d(AesCmacPrfParameters.b(r3.length), SecretBytes.a(r3, InsecureSecretKeyAccess.a())));
    }

    private byte[] e(byte[] r7) {
        byte[] r3 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] r4 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (r7.length > 12) goto L9;
        if (r7.length < 8) goto L9;
        System.arraycopy(r7, 0, r3, 4, r7.length);
        System.arraycopy(r7, 0, r4, 4, r7.length);
        byte[] r8 = new byte[32];
        System.arraycopy(this.f38756c.a(r3, 16), 0, r8, 0, 16);
        System.arraycopy(this.f38756c.a(r4, 16), 0, r8, 16, 16);
        return r8;
    L9:
        throw new GeneralSecurityException("invalid salt size");
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r6, byte[] r7) {
        if (r6 == null) goto L6;
        byte[] r3 = Random.a(this.f38755b + 12);
        byte[] r4 = Arrays.copyOf(r3, this.f38755b);
        int r5 = this.f38755b;
        byte[] r8 = Arrays.copyOfRange(r3, r5, r5 + 12);
        byte[] r9 = new InsecureNonceAesGcmJce(e(r4)).b(r8, r6, (this.f38754a.length + this.f38755b) + r8.length, r7);
        byte[] r10 = this.f38754a;
        System.arraycopy(r10, 0, r9, 0, r10.length);
        System.arraycopy(r3, 0, r9, this.f38754a.length, r3.length);
        return r9;
    L6:
        throw new NullPointerException("plaintext is null");
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r5, byte[] r6) {
        if (r5 == null) goto L14;
        int r3 = r5.length;
        byte[] r4 = this.f38754a;
        if (r3 < ((r4.length + this.f38755b) + 28)) goto L12;
        if (Util.f(r4, r5) == false) goto L10;
        int r7 = this.f38754a.length + this.f38755b;
        InsecureNonceAesGcmJce r8 = new InsecureNonceAesGcmJce(e(Arrays.copyOfRange(r5, this.f38754a.length, r7)));
        int r9 = r7 + 12;
        return r8.a(Arrays.copyOfRange(r5, r7, r9), r5, r9, r6);
    L10:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L12:
        throw new GeneralSecurityException("ciphertext too short");
    L14:
        throw new NullPointerException("ciphertext is null");
    }
}
