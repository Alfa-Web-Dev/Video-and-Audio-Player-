package com.bytedance.sdk.component.utils;

import androidx.media3.muxer.WebmConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class ssv {
    private static boolean nf(File r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.exists() == false) goto L10;
        return r5.isFile();
    L10:
        if (qam(r5.getParentFile()) == true) goto L17;
        return false;
    L17:
        return r5.createNewFile();
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "Yec9oBe1ZdQ=", "WPwolBe5RtWlUt5OmAKGIVfr", WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL);
        return false;
    }

    public static List<File> qam(String r3, String r4) throws IOException {
        return qam(r3, r4, null);
    }

    public static List<File> qam(String r3, String r4, String r5) throws IOException {
        return qam(qam(r3), qam(r4), r5);
    }

    public static List<File> qam(File r6, File r7, String r8) throws IOException {
        if (r6 == null) goto L35;
        if (r7 == null) goto L54;
        ArrayList r3 = new ArrayList();
        ZipFile r4 = new ZipFile(r6);
        Enumeration<? extends ZipEntry> r9 = r4.entries();
    L18:
        th = move-exception;
        r4.close();
        throw th;
    L8:
        if (nf(r8) == false) goto L21;
    L10:
        if (r9.hasMoreElements() == false) goto L31;
        ZipEntry r10 = r9.nextElement();     // Catch: Throwable -> L18
        String r5 = r10.getName();     // Catch: Throwable -> L18
        if (r5.contains("../") == true) goto L10;
        if (qam(r7, r3, r4, r10, r5) == true) goto L10;
        r4.close();
        return r3;
    L31:
        r4.close();
        return r3;
    L21:
        if (r9.hasMoreElements() == false) goto L31;
        ZipEntry r11 = r9.nextElement();     // Catch: Throwable -> L18
        String r12 = r11.getName();     // Catch: Throwable -> L18
        if (r12.contains("../") == true) goto L21;
        if (r12.contains(r8) == false) goto L21;
        if (qam(r7, r3, r4, r11, r12) == true) goto L21;
        r4.close();
        return r3;
    L54:
        return null;
    L35:
        return null;
    }

    private static boolean nf(String r5) {
        if (r5 != null) goto L5;
        return true;
    L5:
        int r3 = r5.length();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (Character.isWhitespace(r5.charAt(r4)) == false) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    private static boolean qam(File r3, List<File> r4, ZipFile r5, ZipEntry r6, String r7) throws IOException {
        File r8 = new File(r3, r7);
        r4.add(r8);
        if (r6.isDirectory() == false) goto L7;
        return qam(r8);
    L7:
        if (nf(r8) == true) goto L37;
        return false;
    L37:
        FileOutputStream r9 = new FileOutputStream(r8);     // Catch: Throwable -> L28
        BufferedInputStream r10 = new BufferedInputStream(r5.getInputStream(r6));     // Catch: Throwable -> L26
        BufferedOutputStream r11 = new BufferedOutputStream(r9);     // Catch: Throwable -> L23
        byte[] r12 = new byte[8192];     // Catch: Throwable -> L19
    L15:
        int r13 = r10.read(r12);     // Catch: Throwable -> L19
        if (r13 == (-1)) goto L21;
        r11.write(r12, 0, r13);     // Catch: Throwable -> L19
        goto L15
    L21:
        r10.close();
        r11.close();
        r9.close();
        return true;
    L19:
        Throwable th = th;
    L30:
        if (r10 == null) goto L32;
        r10.close();
    L32:
        if (r11 == null) goto L34;
        r11.close();
    L34:
        if (r9 == null) goto L36;
        r9.close();
    L36:
        throw th;
    L23:
        th = th;
        r11 = null;
    L25:
        th = th;
    L26:
        th = th;
        r11 = null;
        r10 = null;
    L28:
        th = th;
        r11 = null;
        r9 = null;
        r10 = null;
        goto L25
    }

    private static boolean qam(File r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.exists() == false) goto L9;
        if (r3.isDirectory() == false) goto L15;
        return true;
    L15:
        return false;
    L9:
        if (r3.mkdirs() == false) goto L16;
        return true;
    L16:
        return false;
    }

    private static File qam(String r3) {
        if (nf(r3) == false) goto L7;
        return null;
    L7:
        return new File(r3);
    }
}
