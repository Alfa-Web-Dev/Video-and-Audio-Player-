package com.google.crypto.tink.integration.android;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.KmsClient;
import com.google.crypto.tink.subtle.Random;
import com.google.crypto.tink.subtle.Validators;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class AndroidKeystoreKmsClient implements KmsClient {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f39051b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39052a;

    public static final class Builder {
    }

    static {
        f39051b = new Object();
    }

    private static Aead c(Aead r3) {
        byte[] r4 = Random.a(10);
        byte[] r5 = new byte[0];
        if (Arrays.equals(r4, r3.b(r3.a(r4, r5), r5)) == false) goto L6;
        return r3;
    L6:
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // com.google.crypto.tink.KmsClient
    public boolean a(String r3) {
        String r4 = this.f39052a;
        if (r4 == null) goto L8;
        if (r4.equals(r3) == false) goto L8;
        return true;
    L8:
        if (this.f39052a == null) goto L10;
        return false;
    L10:
        if (r3.toLowerCase(Locale.US).startsWith("android-keystore://") == false) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // com.google.crypto.tink.KmsClient
    public Aead b(String r4) {
        String r3 = this.f39052a;
        if (r3 != null) goto L5;
    L22:
        Object r5 = f39051b;     // Catch: IOException -> L17
        monitor-enter(r5);     // Catch: IOException -> L17
        Aead r6 = c(new AndroidKeystoreAesGcm(Validators.b("android-keystore://", r4)));     // Catch: Throwable -> L14
        monitor-exit(r5);     // Catch: Throwable -> L14
        return r6;
    L14:
        th = move-exception;
        throw th;     // Catch: IOException -> L17
    L17:
        e = move-exception;
        throw new GeneralSecurityException(e);
    L5:
        if (r3.equals(r4) == true) goto L22;
        throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", new Object[]{this.f39052a, r4}));
    }
}
