package com.pgl.ssdk;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public class af {
    public static synchronized String a(Context r9) {
        monitor-enter(af.class);
        String r3 = r9.getFilesDir().getAbsolutePath() + "/dic";     // Catch: Throwable -> L27
        if (new File(r3).exists() == false) goto L12;
        a("chmod 777 ".concat(String.valueOf(r3)));     // Catch: Throwable -> L27
        String r4 = a(r3);     // Catch: Throwable -> L27
        a("chmod 600 ".concat(String.valueOf(r3)));     // Catch: Throwable -> L27
        if (r4 == null) goto L12;
        if (r4.length() <= 0) goto L12;
        monitor-exit(af.class);
        return r4;
    L12:
        InputStream r10 = r9.getResources().getAssets().open("dic");     // Catch: Throwable -> L27
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: Throwable -> L27
        byte[] r6 = new byte[4096];     // Catch: Throwable -> L27
    L13:
        int r7 = r10.read(r6, 0, 4096);     // Catch: Throwable -> L27
        if (r7 == (-1)) goto L20;
        a(r6, r7, "dic".getBytes(Charset.forName("UTF-8")));     // Catch: Throwable -> L27
        r5.write(r6, 0, r7);     // Catch: Throwable -> L27
        goto L13
    L20:
        FileOutputStream r11 = new FileOutputStream(r3);     // Catch: Throwable -> L27
        r11.write(r5.toByteArray());     // Catch: Throwable -> L27
        r11.close();     // Catch: Throwable -> L27
        a("chmod 777 ".concat(String.valueOf(r3)));     // Catch: Throwable -> L27
        String r12 = a(r3);     // Catch: Throwable -> L27
        if (r12 != null) goto L23;
    L24:
        RandomAccessFile r13 = new RandomAccessFile(r3, "rw");     // Catch: Throwable -> L27
        r13.seek(16);     // Catch: Throwable -> L27
        r13.write(new byte[]{2});     // Catch: Throwable -> L27
        r13.close();     // Catch: Throwable -> L27
        r12 = a(r3);     // Catch: Throwable -> L27
    L25:
        a("chmod 600 ".concat(String.valueOf(r3)));     // Catch: Throwable -> L27
    L28:
        if (r12 != null) goto L36;
    L31:
        r12 = "0[<!>]ERROR[<!>]";
    L32:
        monitor-exit(af.class);
        return r12;
    L36:
        if (r12.length() != 0) goto L32;
    L18:
        th = move-exception;
        throw th;
    L23:
        if (r12.length() != 0) goto L25;
    L27:
        r12 = "0[<!>]EXCEPTION[<!>]";
        goto L28
    }

    private static String a(BufferedInputStream r6) {
        if (r6 != null) goto L5;
        return "";
    L5:
        byte[] r3 = new byte[4096];
        StringBuilder r4 = new StringBuilder();
    L13:
        int r5 = r6.read(r3);     // Catch: Exception -> L12
        if (r5 <= 0) goto L9;
        r4.append(new String(r3, 0, r5));     // Catch: Exception -> L12
    L9:
        if (r5 >= 4096) goto L13;
    L11:
        return r4.toString();
    }

    private static String a(String r5) {
        BufferedOutputStream r3 = null;
        String r4 = null;
        r4 = null;
        Process r6 = Runtime.getRuntime().exec(com.mbridge.msdk.foundation.entity.b.JSON_KEY_SH);     // Catch: Throwable -> L17 Exception -> L27
        BufferedOutputStream r7 = new BufferedOutputStream(r6.getOutputStream());     // Catch: Throwable -> L15 Exception -> L44
        BufferedInputStream r8 = new BufferedInputStream(r6.getInputStream());     // Catch: Throwable -> L12 Exception -> L14
    L63:
        r7.write(r5.getBytes());     // Catch: Throwable -> L10 Exception -> L41
        r7.write(10);     // Catch: Throwable -> L10 Exception -> L41
        r7.flush();     // Catch: Throwable -> L10 Exception -> L41
        r7.close();     // Catch: Throwable -> L10 Exception -> L41
        r6.waitFor();     // Catch: Throwable -> L10 Exception -> L41
        r4 = a(r8);     // Catch: Throwable -> L10 Exception -> L41
        r7.close();     // Catch: IOException -> L37
    L51:
        r8.close();     // Catch: IOException -> L38
    L35:
        r6.destroy();
    L36:
        return r4;
    L10:
        th = th;
    L11:
        r3 = r7;
    L20:
        if (r3 != null) goto L49;
    L22:
        if (r8 != null) goto L47;
    L24:
        if (r6 == null) goto L65;
        r6.destroy();
        throw th;
    L65:
        throw th;
    L47:
        r8.close();     // Catch: IOException -> L40
        goto L24
    L49:
        r3.close();     // Catch: IOException -> L39
    L29:
        if (r7 != null) goto L55;
    L31:
        if (r8 != null) goto L53;
    L33:
        if (r6 != null) goto L35;
    L53:
        r8.close();     // Catch: IOException -> L43
        goto L33
    L55:
        r7.close();     // Catch: IOException -> L42
    L14:
        r8 = null;
    L12:
        th = th;
        r8 = null;
        goto L11
    L15:
        th = th;
    L19:
        r8 = null;
    L28:
        r7 = null;
        r8 = null;
        goto L29
    L27:
        r6 = null;
    L17:
        th = th;
        r6 = null;
        goto L19
    }

    private static void a(byte[] r3, int r4, byte[] r5) {
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3[r6] = (byte) (r3[r6] ^ r5[r6 % r5.length]);
        r6 = r6 + 1;
        goto L3
    }
}
