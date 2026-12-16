package com.bykv.vk.openvk.qam.qam.qam.no;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final MessageDigest f25960a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f25961b = null;

    static {
        f25960a = c();
        f25961b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public static String a(String r3) {
        MessageDigest r4 = f25960a;
        if (r4 != null) goto L5;
        return "";
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L20;
        byte[] r5 = r3.getBytes(Charset.forName("UTF-8"));
        monitor-enter(nf.class);
        byte[] r6 = r4.digest(r5);     // Catch: Throwable -> L13
        monitor-exit(nf.class);     // Catch: Throwable -> L13
        return b(r6);
    L13:
        th = move-exception;
        throw th;
    L20:
        return "";
    }

    public static String b(byte[] r8) {
        if (r8 != null) goto L4;
        return null;
    L4:
        if (r8.length == 0) goto L14;
        char[] r3 = new char[r8.length << 1];
        int r4 = r8.length;
        int r5 = 0;
        int r6 = 0;
    L7:
        if (r5 >= r4) goto L10;
        byte r7 = r8[r5];
        int r9 = r6 + 1;
        char[] r10 = f25961b;
        r3[r6] = r10[(r7 & 240) >> 4];
        r6 = r6 + 2;
        r3[r9] = r10[r7 & 15];
        r5 = r5 + 1;
        goto L7
    L10:
        return new String(r3);
    L14:
        return null;
    }

    private static MessageDigest c() {
        return MessageDigest.getInstance("md5");
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "dsp4", "XOs5uAfp", 17);
        return null;
    }
}
