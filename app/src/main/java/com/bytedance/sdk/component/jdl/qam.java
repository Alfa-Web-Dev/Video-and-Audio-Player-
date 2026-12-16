package com.bytedance.sdk.component.jdl;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.openadsdk.gow.lej;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private static String qam;

    public static String nf(String r3, String r4, String r5) {
        if (TextUtils.isEmpty(r3) == false) goto L11;
        return null;
    L11:
        byte[] r6 = Base64.decode(r3, 0);     // Catch: Throwable -> L8
        SecretKeySpec r7 = new SecretKeySpec(r5.getBytes(), "AES");     // Catch: Throwable -> L8
        Cipher r8 = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L8
        r8.init(2, r7, new IvParameterSpec(r4.getBytes()));     // Catch: Throwable -> L8
        return new String(r8.doFinal(r6));
    L8:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kfozpC/jk=", "esse", "X+suhxqsffCJXt9+rjI=", 88);
        th.getMessage();
        return null;
    }

    public static String qam(String r3, String r4) {
        SecretKeySpec r5 = new SecretKeySpec(r4.getBytes(), "AES");     // Catch: Throwable -> L7
        if (TextUtils.isEmpty(qam) == false) goto L5;
        qam = qam("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L7
    L5:
        Cipher r6 = Cipher.getInstance(qam);     // Catch: Throwable -> L7
        r6.init(1, r5);     // Catch: Throwable -> L7
        return Base64.encodeToString(r6.doFinal(r3.getBytes("utf-8")), 0);
    L7:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kfozpC/jk=", "esse", "XuAuhxqsfQ==", 39);
        th.getMessage();
        return null;
    }

    public static String nf(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L15;
        return null;
    L15:
        byte[] r6 = Base64.decode(r4, 0);     // Catch: Exception -> L9
        SecretKeySpec r3 = new SecretKeySpec(r5.getBytes(), "AES");     // Catch: Exception -> L9
        if (TextUtils.isEmpty(qam) == false) goto L11;
        qam = qam("AES/CBC/PKCS5Padding");     // Catch: Exception -> L9
    L11:
        Cipher r7 = Cipher.getInstance(qam);     // Catch: Exception -> L9
        r7.init(2, r3);     // Catch: Exception -> L9
        return new String(r7.doFinal(r6));
    L9:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kfozpC/jk=", "esse", "X+suhxqsfQ==", 129);
        return null;
    }

    public static String qam(String r3, String r4, String r5) {
        SecretKeySpec r6 = new SecretKeySpec(r5.getBytes(), "AES");
        Cipher r7 = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L5
        r7.init(1, r6, new IvParameterSpec(r4.getBytes()));     // Catch: Throwable -> L5
        return Base64.encodeToString(r7.doFinal(r3.getBytes("utf-8")), 0);
    L5:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4kfozpC/jk=", "esse", "XuAuhxqsffCJXt9+rjI=", 60);
        th.getMessage();
        return null;
    }

    public static String qam(String r4) {
        int[] r3 = new int[r4.length()];
        r3[4] = 6;
        r3[5] = 1;
        r3[6] = 1;
        return new String(qam(r4.getBytes(), r3));
    }

    public static byte[] qam(byte[] r4, int[] r5) {
        if (r4 != null) goto L4;
    L14:
        return r4;
    L4:
        if (r4.length == 0) goto L14;
        if (r5 == null) goto L14;
        if (r5.length == 0) goto L14;
        byte[] r3 = new byte[r4.length];
        int r6 = 0;
    L11:
        if (r6 >= r4.length) goto L13;
        r3[r6] = (byte) (r4[r6] ^ r5[r6 % r5.length]);
        r6 = r6 + 1;
        goto L11
    L13:
        return r3;
    }
}
