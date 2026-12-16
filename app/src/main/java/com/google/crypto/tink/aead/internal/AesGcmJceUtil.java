package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.Validators;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class AesGcmJceUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f38707a = null;

    static {
        f38707a = new AnonymousClass1();
    }

    public static AlgorithmParameterSpec a(byte[] r3) {
        return b(r3, 0, r3.length);
    }

    public static AlgorithmParameterSpec b(byte[] r3, int r4, int r5) {
        Integer r6 = Util.c();
        if (r6 == null) goto L9;
        if (r6.intValue() > 19) goto L9;
        return new IvParameterSpec(r3, r4, r5);
    L9:
        return new GCMParameterSpec(128, r3, r4, r5);
    }

    public static SecretKey c(byte[] r3) {
        Validators.a(r3.length);
        return new SecretKeySpec(r3, "AES");
    }

    public static Cipher d() {
        return (Cipher) f38707a.get();
    }
}
