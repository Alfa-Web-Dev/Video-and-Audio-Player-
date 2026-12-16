package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class X25519Conscrypt implements X25519 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f39019b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f39020c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Provider f39021a;

    static {
        f39019b = new byte[]{48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 110, 4, 34, 4, 32};
        f39020c = new byte[]{48, 42, 48, 5, 6, 3, 43, 101, 110, 3, 33, 0};
    }

    private X25519Conscrypt(Provider r3) {
        this.f39021a = r3;
    }

    public static X25519 c() {
        Provider r3 = ConscryptUtil.a();
        if (r3 == null) goto L7;
        KeyFactory.getInstance("XDH", r3);
        KeyAgreement.getInstance("XDH", r3);
        X25519Conscrypt r4 = new X25519Conscrypt(r3);
        r4.a();
        return r4;
    L7:
        throw new GeneralSecurityException("Conscrypt is not available.");
    }

    @Override // com.google.crypto.tink.hybrid.internal.X25519
    public X25519.KeyPair a() {
        KeyPairGenerator r3 = KeyPairGenerator.getInstance("XDH", this.f39021a);
        r3.initialize(255);
        KeyPair r4 = r3.generateKeyPair();
        byte[] r5 = r4.getPrivate().getEncoded();
        int r6 = r5.length;
        byte[] r7 = f39019b;
        if (r6 != (r7.length + 32)) goto L19;
        if (Util.f(r7, r5) == false) goto L17;
        byte[] r8 = Arrays.copyOfRange(r5, r7.length, r5.length);
        byte[] r9 = r4.getPublic().getEncoded();
        int r10 = r9.length;
        byte[] r11 = f39020c;
        if (r10 != (r11.length + 32)) goto L15;
        if (Util.f(r11, r9) == false) goto L13;
        return new X25519.KeyPair(r8, Arrays.copyOfRange(r9, r11.length, r9.length));
    L13:
        throw new GeneralSecurityException("Invalid encoded public key prefix");
    L15:
        throw new GeneralSecurityException("Invalid encoded public key length");
    L17:
        throw new GeneralSecurityException("Invalid encoded private key prefix");
    L19:
        throw new GeneralSecurityException("Invalid encoded private key length");
    }

    @Override // com.google.crypto.tink.hybrid.internal.X25519
    public byte[] b(byte[] r6, byte[] r7) {
        KeyFactory r3 = KeyFactory.getInstance("XDH", this.f39021a);
        if (r6.length != 32) goto L11;
        PrivateKey r8 = r3.generatePrivate(new PKCS8EncodedKeySpec(Bytes.a(new byte[][]{f39019b, r6})));
        if (r7.length != 32) goto L9;
        PublicKey r9 = r3.generatePublic(new X509EncodedKeySpec(Bytes.a(new byte[][]{f39020c, r7})));
        KeyAgreement r4 = KeyAgreement.getInstance("XDH", this.f39021a);
        r4.init(r8);
        r4.doPhase(r9, true);
        return r4.generateSecret();
    L9:
        throw new InvalidKeyException("Invalid X25519 public key");
    L11:
        throw new InvalidKeyException("Invalid X25519 private key");
    }
}
