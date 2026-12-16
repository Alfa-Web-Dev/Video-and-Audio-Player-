package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.AesGcmSivKey;
import com.google.crypto.tink.annotations.Alpha;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.subtle.EngineFactory;
import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
@Alpha
public final class AesGcmSiv implements Aead {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Provider f38771b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal f38772c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Aead f38773a;

    static {
        f38771b = ConscryptUtil.b();
        f38772c = new AnonymousClass1();
    }

    public static /* synthetic */ Cipher c() {
        return e();
    }

    static /* bridge */ /* synthetic */ Cipher d() {
        return g();
    }

    private static Cipher e() {
        Cipher r3 = (Cipher) f38772c.get();
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.");
    }

    public static Aead f(AesGcmSivKey r3) {
        return com.google.crypto.tink.aead.internal.AesGcmSiv.c(r3, new a());
    }

    private static Cipher g() {
        Cipher r3 = (Cipher) EngineFactory.f41517b.a("AES/GCM-SIV/NoPadding");     // Catch: GeneralSecurityException -> L13
        if (com.google.crypto.tink.aead.internal.AesGcmSiv.f(r3) == false) goto L6;
        return r3;
    L6:
        Provider r4 = f38771b;
        if (r4 != null) goto L17;
        return null;
    L17:
        Cipher r5 = Cipher.getInstance("AES/GCM-SIV/NoPadding", r4);     // Catch: GeneralSecurityException -> L14
        if (com.google.crypto.tink.aead.internal.AesGcmSiv.f(r5) == false) goto L19;
        return r5;
    L19:
        return null;
    L20:
        return null;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r3, byte[] r4) {
        return this.f38773a.a(r3, r4);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r3, byte[] r4) {
        return this.f38773a.b(r3, r4);
    }
}
