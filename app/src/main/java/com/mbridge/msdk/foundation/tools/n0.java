package com.mbridge.msdk.foundation.tools;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static char[] f54208a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static MessageDigest f54209b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f54210c = "SameFileMD5";

    static {
        f54208a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        f54209b = MessageDigest.getInstance(SameMD5.TAG);     // Catch: NoSuchAlgorithmException -> L5
        return;
    L5:
        e = move-exception;
        System.err.println(n0.class.getName() + "初始化失败，MessageDigest不支持MD5Util.");
        e.printStackTrace();
    }

    public n0() {
    }

    public static String a(File r5) throws IOException {
        if (r5 != null) goto L5;
    L37:
        return "";
    L5:
        if (r5.exists() == false) goto L37;
        MessageDigest r3 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Throwable -> L21
        RandomAccessFile r4 = new RandomAccessFile(r5, "r");     // Catch: Throwable -> L21
        byte[] r6 = new byte[10485760];     // Catch: Throwable -> L13
    L10:
        int r7 = r4.read(r6);     // Catch: Throwable -> L13
        if (r7 == (-1)) goto L15;
        r3.update(r6, 0, r7);     // Catch: Throwable -> L13
        goto L10
    L15:
        String r8 = a(r3.digest());     // Catch: Throwable -> L13
        r4.close();     // Catch: IOException -> L18
        return r8;
    L18:
        e = move-exception;
        q0.b(f54210c, e.getMessage());
        return r8;
    L13:
        th = th;
    L48:
        q0.b(f54210c, th.getMessage());     // Catch: Throwable -> L30
        if (r4 != null) goto L46;
    L29:
        return "";
    L46:
        r4.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        q0.b(f54210c, e.getMessage());
    L30:
        th = move-exception;
        if (r4 != null) goto L42;
    L36:
        throw th;
    L42:
        r4.close();     // Catch: IOException -> L34
    L34:
        e = move-exception;
        q0.b(f54210c, e.getMessage());
    L21:
        th = th;
        r4 = null;
        goto L48
    }

    private static String a(byte[] r3) {
        return a(r3, 0, r3.length);
    }

    private static String a(byte[] r3, int r4, int r5) {
        StringBuffer r6 = new StringBuffer(r5 * 2);
        int r7 = r5 + r4;
    L3:
        if (r4 >= r7) goto L6;
        a(r3[r4], r6);
        r4 = r4 + 1;
        goto L3
    L6:
        return r6.toString();
    }

    private static void a(byte r3, StringBuffer r4) {
        char[] r5 = f54208a;
        char r6 = r5[(r3 & 240) >> 4];
        char r7 = r5[r3 & 15];
        r4.append(r6);
        r4.append(r7);
    }
}
