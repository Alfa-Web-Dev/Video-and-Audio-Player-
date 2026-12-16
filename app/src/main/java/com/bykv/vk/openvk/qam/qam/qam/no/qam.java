package com.bykv.vk.openvk.qam.qam.qam.no;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    public static String a(File r3) {
        return b(r3, null);
    }

    public static String b(File r7, String r8) {
        if (r7.isFile() == true) goto L5;
        return "";
    L5:
        byte[] r3 = new byte[1024];
        MessageDigest r4 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Exception -> L10
        BufferedInputStream r5 = new BufferedInputStream(new FileInputStream(r7));     // Catch: Exception -> L10
    L7:
        int r6 = r5.read(r3, 0, 1024);     // Catch: Exception -> L10
        if (r6 == (-1)) goto L13;
        r4.update(r3, 0, r6);     // Catch: Exception -> L10
        goto L7
    L13:
        if (TextUtils.isEmpty(r8) == true) goto L15;
        r4.update(r8.getBytes());     // Catch: Exception -> L10
    L15:
        r5.close();     // Catch: Exception -> L10
        return c(r4.digest());
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "fechkCu5ZdeFWA==", "XOs5swqwbOqkH+BUmBmTKVf6", 858);
        return "";
    }

    private static String c(byte[] r8) {
        if (r8 != null) goto L4;
        return "";
    L4:
        if (r8.length <= 0) goto L14;
        char[] r3 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] r4 = new char[r8.length * 2];
        int r5 = r8.length;
        int r6 = 0;
        int r7 = 0;
    L7:
        if (r6 >= r5) goto L10;
        byte r9 = r8[r6];
        int r10 = r7 + 1;
        r4[r7] = r3[(r9 >>> 4) & 15];
        r7 = r7 + 2;
        r4[r10] = r3[r9 & 15];
        r6 = r6 + 1;
        goto L7
    L10:
        return new String(r4);
    L14:
        return "";
    }
}
