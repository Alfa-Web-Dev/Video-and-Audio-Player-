package com.bykv.vk.openvk.preload.geckox.utils;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.InputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static char[] f25837a;

    static {
        f25837a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static void a(InputStream r7, String r8) throws Exception {
        if (r8 == null) goto L33;
        MessageDigest r3 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Exception -> L29
        byte[] r4 = new byte[4096];     // Catch: Throwable -> L11 Exception -> L13
    L7:
        int r5 = r7.read(r4, 0, 4096);     // Catch: Throwable -> L11 Exception -> L13
        if (r5 == (-1)) goto L15;
        r3.update(r4, 0, r5);     // Catch: Throwable -> L11 Exception -> L13
    L15:
        CloseableUtils.close(r7);
        byte[] r9 = r3.digest();     // Catch: Exception -> L22
        String r10 = a(r9, r9.length);     // Catch: Exception -> L22
        if (r8.equals(r10) == false) goto L21;
        return;
    L21:
        throw new RuntimeException("md5 check failed file: local md5:" + r10 + " expect md5:" + r8);
    L22:
        e = move-exception;
        throw new RuntimeException("md5 check failed:" + e.getMessage(), e);
    L13:
        e = move-exception;
        throw new RuntimeException("md5 check failed:" + e.getMessage(), e);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        CloseableUtils.close(r7);
        throw th;
    L29:
        e = move-exception;
        throw new RuntimeException("md5 check failed:" + e.getMessage(), e);
    L33:
        throw new RuntimeException("md5 check failed: md5 == null");
    }

    private static String a(byte[] r9, int r10) {
        if (r9 == null) goto L13;
        if (r10 > r9.length) goto L11;
        int r3 = r10 << 1;
        char[] r4 = new char[r3];
        int r5 = 0;
        int r6 = 0;
    L6:
        if (r5 >= r10) goto L9;
        byte r7 = r9[r5];
        int r8 = r7 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r11 = r6 + 1;
        char[] r12 = f25837a;
        r4[r6] = r12[r8 >> 4];
        r6 = r6 + 2;
        r4[r11] = r12[r7 & 15];
        r5 = r5 + 1;
        goto L6
    L9:
        return new String(r4, 0, r3);
    L11:
        throw new IndexOutOfBoundsException();
    L13:
        throw new NullPointerException("bytes is null");
    }
}
