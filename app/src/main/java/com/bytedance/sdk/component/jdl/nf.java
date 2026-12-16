package com.bytedance.sdk.component.jdl;

import android.util.Log;
import com.bytedance.sdk.openadsdk.gow.lej;
import java.security.SecureRandom;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private static final Random qam = null;

    static {
        qam = new SecureRandom();
    }

    public static byte[] nf(byte[] r5, byte[] r6) {
        SecretKeySpec r3 = new SecretKeySpec(r6, "AES");
        Cipher r7 = Cipher.getInstance("AES/GCM/NoPadding");     // Catch: Throwable -> L5
        byte[] r4 = new byte[12];     // Catch: Throwable -> L5
        qam.nextBytes(r4);     // Catch: Throwable -> L5
        r7.init(1, r3, new GCMParameterSpec(128, r4));     // Catch: Throwable -> L5
        byte[] r8 = r7.doFinal(r5);     // Catch: Throwable -> L5
        byte[] r9 = new byte[r8.length + 12];     // Catch: Throwable -> L5
        System.arraycopy(r4, 0, r9, 0, 12);     // Catch: Throwable -> L5
        System.arraycopy(r8, 0, r9, 12, r8.length);     // Catch: Throwable -> L5
        return r9;
    L5:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kfozpC/jk=", "essesiCR", "XuAuhxqsfeWZa/JuqzKN", 45);
        Log.e("AESGCM", "encryptByAESGCM: ", th);
        return null;
    }

    public static byte[] qam(byte[] r5, byte[] r6) {
        SecretKeySpec r3 = new SecretKeySpec(r6, "AES");
        Cipher r7 = Cipher.getInstance("AES/GCM/NoPadding");     // Catch: Throwable -> L5
        byte[] r4 = new byte[12];     // Catch: Throwable -> L5
        System.arraycopy(r5, 0, r4, 0, 12);     // Catch: Throwable -> L5
        r7.init(2, r3, new GCMParameterSpec(128, r4));     // Catch: Throwable -> L5
        return r7.doFinal(r5, 12, r5.length - 12);
    L5:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kfozpC/jk=", "essesiCR", "X+suhxqsfeWZa/JuqzKN", 27);
        Log.e("AESGCM", "decryptByAESGCM: ", th);
        return null;
    }
}
