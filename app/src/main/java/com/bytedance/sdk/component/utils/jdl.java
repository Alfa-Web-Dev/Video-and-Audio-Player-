package com.bytedance.sdk.component.utils;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    private static final char[] qam = null;

    static {
        qam = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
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

    public static String qam(File r10) {
        MessageDigest r5 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Throwable -> L20
        if (r5 != null) goto L6;
        return null;
    L6:
        FileInputStream r6 = new FileInputStream(r10);     // Catch: Throwable -> L20
        byte[] r7 = new byte[8192];     // Catch: Throwable -> L12
    L9:
        int r9 = r6.read(r7, 0, 8192);     // Catch: Throwable -> L12
        if (r9 <= 0) goto L14;
        r5.update(r7, 0, r9);     // Catch: Throwable -> L12
        goto L9
    L14:
        String r11 = qam(r5.digest());     // Catch: Throwable -> L12
        r6.close();     // Catch: Exception -> L17
        return r11;
    L17:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 82);
        return r11;
    L12:
        th = th;
    L43:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 76);     // Catch: Throwable -> L30
        if (r6 != null) goto L41;
    L29:
        return null;
    L41:
        r6.close();     // Catch: Exception -> L27
    L27:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 82);
    L30:
        th = move-exception;
        if (r6 != null) goto L47;
    L36:
        throw th;
    L47:
        r6.close();     // Catch: Exception -> L34
    L34:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 82);
    L20:
        th = th;
        r6 = null;
        goto L43
    }

    public static String qam(String r5) {
        if (r5 != null) goto L12;
    L11:
        return null;
    L12:
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 99);
        goto L11
    L5:
        if (r5.length() == 0) goto L11;
        MessageDigest r3 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Throwable -> L9
        r3.update(r5.getBytes("UTF-8"));     // Catch: Throwable -> L9
        return qam(r3.digest());
    }
}
