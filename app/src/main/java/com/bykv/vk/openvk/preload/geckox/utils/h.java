package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f25839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static byte[] f25840b;

    static {
        f25839a = new byte[]{80, 75, 3, 4};
        f25840b = new byte[]{80, 75, 5, 6};
    }

    public static void a(InputStream r6, String r7, String r8) throws Exception {
        Closeable r3 = null;
        String r9 = new File(r7).getCanonicalPath();     // Catch: Throwable -> L50
        ZipInputStream r4 = new ZipInputStream(r6);     // Catch: Throwable -> L50
        boolean r5 = false;
    L55:
        ZipEntry r10 = r4.getNextEntry();     // Catch: Throwable -> L21
        if (r10 == null) goto L41;
        String r11 = r10.getName();     // Catch: Throwable -> L21
        if (r11.startsWith("__MACOSX/") == true) goto L40;
        if (r11.equals(".DS_Store") == true) goto L40;
        if (r11.contains("../") == true) goto L40;
        if (r11.startsWith(r8 + File.separator) == false) goto L39;
        if (r10.isDirectory() == false) goto L25;
        File r12 = new File(r9, r11);     // Catch: Throwable -> L21
        if (r12.getCanonicalPath().startsWith(r9) == false) goto L24;
        r12.mkdirs();     // Catch: Throwable -> L21
        goto L40
    L24:
        throw new RuntimeException("directory traversal, dir:" + r11 + ", channel:" + r8);     // Catch: Throwable -> L21
    L25:
        String r13 = new File(r9, r11).getCanonicalPath();     // Catch: Throwable -> L21
        if (r13.startsWith(r9) == false) goto L37;
        File r14 = new File(r13);     // Catch: Throwable -> L21
        r14.getParentFile().mkdirs();     // Catch: Throwable -> L21
        FileOutputStream r15 = new FileOutputStream(r14);     // Catch: Throwable -> L33
        b.a(r4, r15);     // Catch: Throwable -> L31
        CloseableUtils.close(r15);     // Catch: Throwable -> L21
    L31:
        th = th;
        r3 = r15;
    L34:
        CloseableUtils.close(r3);     // Catch: Throwable -> L21
        throw th;     // Catch: Throwable -> L21
    L33:
        th = th;
        goto L34
    L37:
        throw new RuntimeException("directory traversal, file name:".concat(r11));     // Catch: Throwable -> L21
    L39:
        throw new RuntimeException("the zip package outermost folder is not named by channel channel:".concat(String.valueOf(r8)));     // Catch: Throwable -> L21
    L40:
        r5 = true;
        goto L55
    L41:
        if (r5 == true) goto L48;
        r6.reset();     // Catch: Throwable -> L21
        if (a(r6) == true) goto L47;
        throw new RuntimeException("not zip file  channel:".concat(String.valueOf(r8)));     // Catch: Throwable -> L21
    L47:
        throw new RuntimeException("unzip file: channel:".concat(String.valueOf(r8)));     // Catch: Throwable -> L21
    L48:
        CloseableUtils.close(r4);
        return;
    L21:
        th = th;
        r3 = r4;
    L51:
        CloseableUtils.close(r3);
        throw th;
    L50:
        th = th;
        goto L51
    }

    private static boolean a(InputStream r4) throws Exception {
        byte[] r3 = new byte[4];     // Catch: Throwable -> L10
        boolean r5 = false;
        if (r4.read(r3, 0, 4) == 4) goto L6;
        CloseableUtils.close(r4);
        return false;
    L6:
        if (Arrays.equals(f25839a, r3) == true) goto L12;
        if (Arrays.equals(f25840b, r3) == true) goto L12;
    L13:
        CloseableUtils.close(r4);
        return r5;
    L12:
        r5 = true;
    L10:
        th = move-exception;
        CloseableUtils.close(r4);
        throw th;
    }
}
