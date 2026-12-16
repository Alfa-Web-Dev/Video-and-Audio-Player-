package com.bytedance.sdk.component.utils;

import android.content.Context;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class no {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.no$1, reason: invalid class name */
    static class AnonymousClass1 implements Comparator<File> {
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(File r3, File r4) {
            throw null;
        }
    }

    private static final class qam implements Comparator<File> {
        private qam() {
        }

        private int qam(long r3, long r4) {
            if (r3 >= r4) goto L6;
            return -1;
        L6:
            if (r3 != r4) goto L9;
            return 0;
        L9:
            return 1;
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(File r3, File r4) {
            return qam(r3, r4);
        }

        /* synthetic */ qam(AnonymousClass1 r3) {
            this();
        }

        public int qam(File r3, File r4) {
            return qam(r3.lastModified(), r4.lastModified());
        }
    }

    private static void jdl(File r6) throws IOException {
        long r3 = r6.length();
        if (r3 != 0) goto L6;
        wc(r6);
        return;
    L6:
        RandomAccessFile r4 = null;
        RandomAccessFile r5 = new RandomAccessFile(r6, "rwd");     // Catch: Throwable -> L14
        long r7 = r3 - 1;
        r5.seek(r7);     // Catch: Throwable -> L12
        byte r8 = r5.readByte();     // Catch: Throwable -> L12
        r5.seek(r7);     // Catch: Throwable -> L12
        r5.write(r8);     // Catch: Throwable -> L12
        r5.close();
        return;
    L12:
        th = th;
        r4 = r5;
    L27:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "VuEpnAWl", 206);     // Catch: Throwable -> L19
        if (r4 == null) goto L29;
        r4.close();
        return;
    L29:
        return;
    L19:
        th = move-exception;
        if (r4 == null) goto L22;
        r4.close();
    L22:
        throw th;
    L14:
        th = th;
        goto L27
    }

    public static void lej(File r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.exists() == true) goto L7;
        return;
    L7:
        if (r8.isFile() == true) goto L32;
        File[] r3 = r8.listFiles();
        if (r3 != null) goto L16;
    L34:
        r8.delete();     // Catch: Throwable -> L29
        return;
    L29:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "X+shkBe5Tc6S", TsExtractor.TS_PACKET_SIZE);
        return;
    L16:
        if (r3.length <= 0) goto L34;
        int r4 = r3.length;
        int r5 = 0;
    L18:
        if (r5 >= r4) goto L34;
        File r6 = r3[r5];
        if (r6.isDirectory() == false) goto L36;
        lej(r6);
    L26:
        r5 = r5 + 1;
        goto L18
    L36:
        r6.delete();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "X+shkBe5Tc6S", 180);
        goto L26
    L32:
        r8.delete();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "X+shkBe5Tc6S", 169);
    }

    public static File nf(Context r3, String r4) {
        String r5 = r3.getCacheDir().getAbsolutePath();
        if (r5 == null) goto L7;
        String r6 = File.separator;
        if (r5.endsWith(r6) == true) goto L7;
        r5 = r5 + r6;
    L7:
        File r7 = new File(r5 + r4);
        if (r7.exists() == true) goto L10;
        r7.mkdirs();
    L10:
        return r7;
    }

    public static File qam(Context r4, File r5, String r6) {
        if (r5 == null) goto L9;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "XOs5uAK1Z+iSecJfvAOvK179PrMKsGw=", 45);
        return new File(r5, r6);
    L4:
        if (r5.exists() == true) goto L9;
        r5.mkdirs();     // Catch: Throwable -> L6
    L9:
        if (jgs.qam(r4) == false) goto L13;
        return new File(r5, r6);
    L13:
        return new File(r5, r6 + "_" + jgs.lej(r4));
    }

    public static byte[] sh(File r11) {
        if (r11 != null) goto L5;
    L33:
        return null;
    L5:
        if (r11.isFile() == false) goto L33;
        if (r11.exists() == false) goto L33;
        if (r11.canRead() == false) goto L33;
        if (r11.length() <= 0) goto L33;
        long r5 = r11.length();     // Catch: Throwable -> L28
        Long r7 = Long.valueOf(r5);     // Catch: Throwable -> L28
        FileInputStream r8 = new FileInputStream(r11);     // Catch: Throwable -> L28
        byte[] r12 = new byte[r7.intValue()];     // Catch: Throwable -> L26
        if (r8.read(r12) == r5) goto L38;
    L34:
        r8.close();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "SesskSW1ZcI=", 250);
        goto L33
    L38:
        r8.close();     // Catch: Throwable -> L19
        return r12;
    L19:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "SesskSW1ZcI=", 250);
        return r12;
    L26:
        th = th;
    L30:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "SesskSW1ZcI=", 245);
        if (r8 == null) goto L33;
    L28:
        th = th;
        r8 = null;
        goto L30
    }

    private static void wc(File r3) throws IOException {
        if (r3.delete() == false) goto L8;
        if (r3.createNewFile() == false) goto L8;
        return;
    L8:
        throw new IOException("Error recreate zero-size file ".concat(String.valueOf(r3)));
    }

    public static void nf(File r4) throws IOException {
        if (r4.exists() == false) goto L10;
        long r3 = System.currentTimeMillis();
        if (r4.setLastModified(r3) == true) goto L11;
        jdl(r4);
        if (r4.lastModified() >= r3) goto L12;
        new Date(r4.lastModified()).toString();
        r4.getAbsolutePath();
        return;
    L12:
        return;
    L11:
        return;
    }

    public static File qam(Context r3, String r4, String r5) {
        String r6 = qam(r3);
        if (jgs.qam(r3) == true) goto L6;
        r4 = r4 + "_" + jgs.lej(r3);
    L6:
        if (r6 == null) goto L10;
        String r7 = File.separator;
        if (r6.endsWith(r7) == true) goto L10;
        r6 = r6 + r7;
    L10:
        String r8 = r6 + r4;
        File r9 = new File(r8);
        if (r9.exists() == true) goto L14;
        r9.mkdirs();
    L14:
        return new File(r8, r5);
    }

    public static File qam(Context r3, String r4) {
        String r5 = r3.getCacheDir().getAbsolutePath();
        if (jgs.qam(r3) == true) goto L6;
        r4 = r4 + "_" + jgs.lej(r3);
    L6:
        if (r5 == null) goto L10;
        String r6 = File.separator;
        if (r5.endsWith(r6) == true) goto L10;
        r5 = r5 + r6;
    L10:
        File r7 = new File(r5 + r4);
        if (r7.exists() == true) goto L13;
        r7.mkdirs();
    L13:
        return r7;
    }

    private static String qam(Context r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        File r4 = r3.getCacheDir();
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.getPath();
    }

    public static List<File> qam(File r3) {
        LinkedList r4 = new LinkedList();
        File[] r5 = r3.listFiles();
        if (r5 == null) goto L6;
        List<File> r6 = Arrays.asList(r5);
        Collections.sort(r6, new qam(null));
        return r6;
    L6:
        return r4;
    }

    public static boolean qam(File r8, File r9) {
        if (r8 != null) goto L5;
    L55:
        return false;
    L5:
        if (r8.exists() == false) goto L55;
        if (r8.isFile() == false) goto L55;
        if (r8.canRead() == false) goto L55;
        if (r9 == null) goto L55;
        FileInputStream r4 = null;
    L16:
        th = th;
        FileOutputStream r6 = null;
    L56:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "WOE9jCW1ZcI=", 278);     // Catch: Throwable -> L45
        if (r4 != null) goto L60;
    L40:
        if (r6 == null) goto L44;
        r6.close();     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "WOE9jCW1ZcI=", 288);
    L44:
        return false;
    L60:
        r4.close();     // Catch: Throwable -> L38
    L45:
        th = move-exception;
        if (r4 != null) goto L62;
    L50:
        if (r6 == null) goto L54;
        r6.close();     // Catch: Throwable -> L48
    L48:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "WOE9jCW1ZcI=", 288);
    L54:
        throw th;
    L62:
        r4.close();     // Catch: Throwable -> L48
        goto L50
    L14:
        if (r9.exists() == false) goto L18;
        r9.delete();     // Catch: Throwable -> L16
    L18:
        r9.createNewFile();     // Catch: Throwable -> L16
        r6 = new FileOutputStream(r9);     // Catch: Throwable -> L16
        byte[] r10 = new byte[1024];     // Catch: Throwable -> L33
        FileInputStream r7 = new FileInputStream(r8);     // Catch: Throwable -> L33
    L64:
        int r11 = r7.read(r10);     // Catch: Throwable -> L25
        if (r11 == (-1)) goto L58;
        r6.write(r10, 0, r11);     // Catch: Throwable -> L25
        goto L64
    L58:
        r7.close();     // Catch: Throwable -> L29
        r6.close();     // Catch: Throwable -> L29
        return true;
    L29:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "fechkDaoYMuT", "WOE9jCW1ZcI=", 288);
        return true;
    L25:
        th = th;
        r4 = r7;
    L33:
        th = th;
        goto L56
    }
}
