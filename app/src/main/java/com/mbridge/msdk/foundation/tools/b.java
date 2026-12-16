package com.mbridge.msdk.foundation.tools;

import android.util.Base64;
import androidx.annotation.RequiresApi;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f54109a;

    static {
        f54109a = new byte[32];
        a(k0.a("HkzwDFeD4QuyLdx5igfZYcu9xTM9NN=="));
    }

    private static void a(String r3) {
        System.arraycopy(MessageDigest.getInstance("SHA-384").digest(r3.getBytes()), 0, f54109a, 0, 32);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    @RequiresApi(api = 19)
    public static String b(String r3, byte[] r4, byte[] r5) throws Exception {
        Cipher r6 = Cipher.getInstance("AES/GCM/NoPadding");
        r6.init(1, new SecretKeySpec(r4, "AES"), new GCMParameterSpec(128, r5));
        return Base64.encodeToString(r6.doFinal(r3.getBytes(StandardCharsets.UTF_8)), 2);
    }

    @RequiresApi(api = 19)
    public static String a(String r4, byte[] r5, byte[] r6) {
        byte[] r7 = Base64.decode(r4, 2);     // Catch: Exception -> L5
        SecretKeySpec r3 = new SecretKeySpec(r5, "AES");     // Catch: Exception -> L5
        Cipher r8 = Cipher.getInstance("AES/GCM/NoPadding");     // Catch: Exception -> L5
        r8.init(2, r3, new GCMParameterSpec(128, r6));     // Catch: Exception -> L5
        return new String(r8.doFinal(r7), "UTF-8");
    L5:
        e = move-exception;
        e.printStackTrace();
        return null;
    }
}
