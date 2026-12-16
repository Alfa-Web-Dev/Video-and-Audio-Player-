package com.bytedance.sdk.component.utils;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class rmk {
    private static final char[] qam = null;

    static {
        qam = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static String qam(String r5) {
        if (r5 != null) goto L12;
    L11:
        return null;
    L12:
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "dsp4oBe1ZQ==", "Vup4vQak", 25);
        goto L11
    L5:
        if (r5.length() == 0) goto L11;
        MessageDigest r3 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Exception -> L9
        r3.update(r5.getBytes("UTF-8"));     // Catch: Exception -> L9
        return qam(r3.digest());
    }

    public static String qam(byte[] r3) {
        if (r3 == null) goto L6;
        return qam(r3, 0, r3.length);
    L6:
        throw new NullPointerException("bytes is null");
    }

    public static String qam(byte[] r9, int r10, int r11) {
        if (r9 == null) goto L14;
        if (r10 < 0) goto L12;
        if ((r10 + r11) > r9.length) goto L12;
        int r3 = r11 * 2;
        char[] r4 = new char[r3];
        int r5 = 0;
        int r6 = 0;
    L7:
        if (r5 >= r11) goto L10;
        byte r7 = r9[r5 + r10];
        int r8 = r7 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r12 = r6 + 1;
        char[] r13 = qam;
        r4[r6] = r13[r8 >> 4];
        r6 = r6 + 2;
        r4[r12] = r13[r7 & 15];
        r5 = r5 + 1;
        goto L7
    L10:
        return new String(r4, 0, r3);
    L12:
        throw new IndexOutOfBoundsException();
    L14:
        throw new NullPointerException("bytes is null");
    }
}
