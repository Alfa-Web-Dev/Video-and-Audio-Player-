package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static boolean a(File r5) {
        if (r5 != null) goto L4;
        return true;
    L4:
        if (r5.exists() == false) goto L10;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"delete file，pid:", Integer.valueOf(Process.myPid()), ", thread:", Thread.currentThread().toString(), ", file:" + r5.getAbsolutePath()});
        return d(r5);
    L10:
        return true;
    }

    public static List<File> b(File r5) {
        if (r5.exists() == true) goto L5;
    L18:
        return null;
    L5:
        if (r5.isDirectory() == false) goto L18;
        File[] r6 = r5.listFiles();
        if (r6 == null) goto L18;
        if (r6.length == 0) goto L18;
        List<File> r7 = Arrays.asList(r6);
        final HashMap r3 = new HashMap();
        Iterator<File> r4 = r7.iterator();
    L14:
        if (r4.hasNext() == false) goto L16;
        File r8 = r4.next();
        r3.put(r8, Long.valueOf(r8.lastModified()));
        goto L14
    L16:
        Collections.sort(r7, new AnonymousClass1(r3));
        return r7;
    }

    public static boolean c(File r5) {
        if (r5.isDirectory() == false) goto L12;
        String[] r3 = r5.list();
        int r4 = 0;
    L6:
        if (r4 >= r3.length) goto L12;
        if (c(new File(r5, r3[r4])) == false) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return false;
    L12:
        return r5.delete();
    }

    private static boolean d(File r7) {
        if (r7 != null) goto L5;
    L26:
        return true;
    L5:
        if (r7.exists() == false) goto L26;
        if (r7.isDirectory() == false) goto L20;
        File[] r3 = r7.listFiles();
        if (r3 == null) goto L20;
        int r4 = r3.length;
        boolean r5 = true;
        int r6 = 0;
    L12:
        if (r6 >= r4) goto L21;
        File r8 = r3[r6];
        if (r5 == true) goto L16;
    L18:
        r5 = false;
    L19:
        r6 = r6 + 1;
        goto L12
    L16:
        if (d(r8) == false) goto L18;
        r5 = true;
    L21:
        if (r5 == true) goto L23;
    L25:
        return false;
    L23:
        if (r7.delete() == false) goto L25;
        return true;
    L20:
        r5 = true;
        goto L21
    }

    public static void a(InputStream r3, OutputStream r4) throws IOException {
        BufferedInputStream r5 = new BufferedInputStream(r3);
        BufferedOutputStream r6 = new BufferedOutputStream(r4);
        byte[] r7 = new byte[1024];
    L3:
        int r8 = r5.read(r7);
        if (r8 == (-1)) goto L6;
        r6.write(r7, 0, r8);
        goto L3
    L6:
        r6.flush();
    }

    public static String a(InputStream r4) {
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L12
        BufferedReader r5 = new BufferedReader(new InputStreamReader(r4));     // Catch: Throwable -> L12
    L31:
        String r6 = r5.readLine();     // Catch: Throwable -> L20
        if (r6 == null) goto L7;
        r3.append(r6);     // Catch: Throwable -> L20
        goto L31
    L7:
        String r7 = r3.toString();     // Catch: Throwable -> L20
        r5.close();     // Catch: Throwable -> L18
    L9:
        if (r4 != null) goto L27;
    L11:
        return r7;
    L27:
        r4.close();     // Catch: Throwable -> L19
    L13:
        if (r5 != null) goto L33;
    L15:
        if (r4 != null) goto L25;
    L17:
        return null;
    L25:
        r4.close();     // Catch: Throwable -> L22
        goto L17
    L33:
        r5.close();     // Catch: Throwable -> L21
    L12:
        r5 = null;
        goto L13
    }
}
