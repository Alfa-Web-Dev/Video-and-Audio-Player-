package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f54107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static byte[] f54108b;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.a$a, reason: collision with other inner class name */
    public static class C0263a extends Provider {
        public C0263a() {
            super("Crypto", 1.0d, "HARMONY (SHA1 digest; SecureRandom; SHA1withDSA signature)");
            put("SecureRandom.SHA1PRNG", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl");
            put("SecureRandom.SHA1PRNG ImplementedIn", ExifInterface.TAG_SOFTWARE);
        }
    }

    static {
        f54108b = new byte[32];
        f54107a = new byte[16];
        a(k0.a("HkzwDFeD4QuyLdx5igfZYcu9xTM9NN=="));
    }

    private static void a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L10;
        return;
    L10:
        byte[] r5 = MessageDigest.getInstance("sha-384").digest(r4.getBytes());     // Catch: Exception -> L7
        System.arraycopy(r5, 0, f54108b, 0, 32);     // Catch: Exception -> L7
        System.arraycopy(r5, 32, f54107a, 0, 16);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    public static String b(String r3) {
        return a(r3, f54108b, f54107a);
    }

    public static String a(String r3, byte[] r4, byte[] r5) {
        IvParameterSpec r6 = new IvParameterSpec(r5);     // Catch: Exception -> L4
        SecretKeySpec r7 = new SecretKeySpec(r4, "AES");     // Catch: Exception -> L4
        Security.addProvider(new C0263a());     // Catch: Exception -> L4
        Cipher r8 = Cipher.getInstance("AES/CBC/PKCS7PADDING");     // Catch: Exception -> L4
        r8.init(1, r7, r6);     // Catch: Exception -> L4
        return new String(Base64.encode(r8.doFinal(r3.getBytes()), 0));
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }
}
