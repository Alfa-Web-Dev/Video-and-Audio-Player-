package com.bytedance.sdk.openadsdk.cd.qam.qam;

import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    public static String nf(String r4, String r5) {
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PthqsYcKSfthSgA==", "X+suhxqsffSUWN5Tiw==", 64);
        return null;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return null;
    L6:
        if (r5 != null) goto L11;
        r5 = "";
    L11:
        if (r4.startsWith(r5) == false) goto L14;
        r4 = r4.substring(r5.length());     // Catch: Exception -> L8
    L14:
        if (TextUtils.isEmpty(r4) == false) goto L16;
        return null;
    L16:
        return new String(qam(Base64.decode(r4, 0)), StandardCharsets.UTF_8);
    }

    public static String qam(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        String r5 = Base64.encodeToString(qam(r3.getBytes(StandardCharsets.UTF_8)), 0);
        StringBuilder r6 = new StringBuilder();
        if (r4 != null) goto L10;
        r4 = "";
    L10:
        r6.append(r4);
        r6.append(r5);
        return r6.toString();
    }

    private static byte[] qam(byte[] r6) {
        int r3 = 0;
        if (r6 == null) goto L13;
        if (r6.length == 0) goto L13;
        byte[] r4 = "PAGAdSDK".getBytes(StandardCharsets.UTF_8);
        int r5 = r4.length;
        byte[] r7 = new byte[r6.length];
    L9:
        if (r3 >= r6.length) goto L11;
        r7[r3] = (byte) (r6[r3] ^ r4[r3 % r5]);
        r3 = r3 + 1;
        goto L9
    L11:
        return r7;
    L13:
        return new byte[0];
    }
}
