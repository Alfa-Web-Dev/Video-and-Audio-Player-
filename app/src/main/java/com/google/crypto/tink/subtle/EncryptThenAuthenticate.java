package com.google.crypto.tink.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Mac;
import com.google.crypto.tink.aead.AesCtrHmacAeadKey;
import com.google.crypto.tink.internal.Util;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class EncryptThenAuthenticate implements Aead {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IndCpaCipher f41513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Mac f41514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f41515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f41516d;

    private EncryptThenAuthenticate(IndCpaCipher r3, Mac r4, int r5, byte[] r6) {
        this.f41513a = r3;
        this.f41514b = r4;
        this.f41515c = r5;
        this.f41516d = r6;
    }

    public static Aead c(AesCtrHmacAeadKey r9) {
        return new EncryptThenAuthenticate(new AesCtrJceCipher(r9.f().d(InsecureSecretKeyAccess.a()), r9.h().f()), new PrfMac(new PrfHmacJce("HMAC" + String.valueOf(r9.h().d()), new SecretKeySpec(r9.g().d(InsecureSecretKeyAccess.a()), "HMAC")), r9.h().g()), r9.h().g(), r9.c().d());
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r7, byte[] r8) {
        byte[] r9 = this.f41513a.a(r7);
        if (r8 != null) goto L5;
        r8 = new byte[0];
    L5:
        byte[] r3 = Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) r8.length) * 8).array(), 8);
        byte[] r10 = this.f41514b.b(Bytes.a(new byte[][]{r8, r9, r3}));
        return Bytes.a(new byte[][]{this.f41516d, r9, r10});
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r8, byte[] r9) {
        int r3 = r8.length;
        int r4 = this.f41515c;
        byte[] r5 = this.f41516d;
        if (r3 < (r4 + r5.length)) goto L14;
        if (Util.f(r5, r8) == false) goto L12;
        byte[] r6 = Arrays.copyOfRange(r8, this.f41516d.length, r8.length - this.f41515c);
        byte[] r10 = Arrays.copyOfRange(r8, r8.length - this.f41515c, r8.length);
        if (r9 != null) goto L9;
        r9 = new byte[0];
    L9:
        byte[] r7 = Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) r9.length) * 8).array(), 8);
        this.f41514b.a(r10, Bytes.a(new byte[][]{r9, r6, r7}));
        return this.f41513a.b(r6);
    L12:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L14:
        throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
    }
}
