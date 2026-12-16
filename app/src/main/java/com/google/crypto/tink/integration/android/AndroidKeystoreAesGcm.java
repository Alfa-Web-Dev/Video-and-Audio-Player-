package com.google.crypto.tink.integration.android;

import android.util.Log;
import com.google.crypto.tink.Aead;

/* JADX INFO: loaded from: classes4.dex */
public final class AndroidKeystoreAesGcm implements Aead {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f39049b = "AndroidKeystoreAesGcm";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Aead f39050a;

    static {
    }

    public AndroidKeystoreAesGcm(String r3) {
        this.f39050a = AndroidKeystore.a(r3);
    }

    private static void c() {
        Thread.sleep((int) (Math.random() * 100.0d));     // Catch: InterruptedException -> L5
        return;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r4, byte[] r5) {
        return this.f39050a.a(r4, r5);
    L6:
        e = move-exception;
        Log.w(f39049b, "encountered a potentially transient KeyStore error, will wait and retry", e);
        c();
        return this.f39050a.a(r4, r5);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r4, byte[] r5) {
        return this.f39050a.b(r4, r5);
    L4:
        e = e;
    L10:
        Log.w(f39049b, "encountered a potentially transient KeyStore error, will wait and retry", e);
        c();
        return this.f39050a.b(r4, r5);
    L6:
        e = e;
    L8:
        e = move-exception;
        throw e;
    }
}
