package com.google.crypto.tink.integration.android;

import com.google.crypto.tink.Aead;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class AndroidKeystore {

    private static final class AeadImpl implements Aead {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SecretKey f39048a;

        public AeadImpl(String r3, KeyStore r4) {
            SecretKey r5 = (SecretKey) r4.getKey(r3, null);
            this.f39048a = r5;
            if (r5 == null) goto L6;
            return;
        L6:
            throw new InvalidKeyException("Keystore cannot load the key with ID: " + r3);
        }

        @Override // com.google.crypto.tink.Aead
        public byte[] a(byte[] r8, byte[] r9) {
            if (r8.length > 2147483619) goto L15;
            byte[] r5 = new byte[r8.length + 28];
            Cipher r3 = Cipher.getInstance("AES/GCM/NoPadding");
            r3.init(1, this.f39048a);
            r3.updateAAD(r9);
            if (r3.doFinal(r8, 0, r8.length, r5, 12) != (r8.length + 16)) goto L13;
            byte[] r10 = r3.getIV();
            if (r10.length != 12) goto L11;
            System.arraycopy(r10, 0, r5, 0, 12);
            return r5;
        L11:
            throw new GeneralSecurityException("IV has unexpected length");
        L13:
            throw new GeneralSecurityException("encryption failed: bytesWritten is wrong");
        L15:
            throw new GeneralSecurityException("plaintext too long");
        }

        @Override // com.google.crypto.tink.Aead
        public byte[] b(byte[] r6, byte[] r7) {
            if (r6.length < 28) goto L7;
            GCMParameterSpec r3 = new GCMParameterSpec(128, r6, 0, 12);
            Cipher r4 = Cipher.getInstance("AES/GCM/NoPadding");
            r4.init(2, this.f39048a, r3);
            r4.updateAAD(r7);
            return r4.doFinal(r6, 12, r6.length - 12);
        L7:
            throw new BadPaddingException("ciphertext too short");
        }
    }

    public static Aead a(String r3) {
        return new AeadImpl(r3, b());
    }

    private static KeyStore b() {
        if (c() == false) goto L10;
        KeyStore r3 = KeyStore.getInstance("AndroidKeyStore");     // Catch: IOException -> L6
        r3.load(null);     // Catch: IOException -> L6
        return r3;
    L6:
        e = move-exception;
        throw new GeneralSecurityException(e);
    L10:
        throw new IllegalStateException("Need Android Keystore on Android M or newer");
    }

    private static boolean c() {
        return true;
    }
}
