package com.mbridge.msdk.foundation.tools;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
class d1 {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final char[] f54128a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final SecureRandom f54129b = null;

        static {
            f54128a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            f54129b = new SecureRandom();
        }
    }

    static int a(int[] r4, int r5) {
        int r3 = (r4.length >> 1) - 1;
        int r6 = 0;
    L3:
        if (r6 > r3) goto L10;
        int r7 = (r6 + r3) >>> 1;
        int r8 = r4[r7 << 1];
        if (r8 < r5) goto L6;
        if (r8 <= r5) goto L9;
        r3 = r7 - 1;
        goto L3
    L9:
        return r7;
    L6:
        r6 = r7 + 1;
        goto L3
    L10:
        return r3;
    }

    private static void b(File r4) {
        if (r4.isDirectory() == false) goto L9;
        File[] r3 = r4.listFiles();
        if (r3 == null) goto L9;
        int r5 = r3.length;
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L9;
        b(r3[r6]);
        r6 = r6 + 1;
    L9:
        r4.delete();
    }

    static byte[] c(File r6) throws IOException {
        if (r6.isFile() == true) goto L6;
        return null;
    L6:
        long r3 = r6.length();
        if ((r3 >> 32) != 0) goto L11;
        int r4 = (int) r3;
        byte[] r5 = new byte[r4];
        a(r6, r5, r4);
        return r5;
    L11:
        throw new IllegalArgumentException("file too large, path:" + r6.getPath());
    }

    static boolean d(File r3) throws IOException {
        if (r3.isFile() == false) goto L5;
        return true;
    L5:
        File r4 = r3.getParentFile();
        if (r4 != null) goto L8;
        return false;
    L8:
        if (r4.isDirectory() == true) goto L12;
        if (r4.mkdirs() == true) goto L12;
        return false;
    L12:
        if (r3.createNewFile() == false) goto L17;
        return true;
    L17:
        return false;
    }

    static void a(File r3) {
        if (r3.exists() == false) goto L9;
        b(r3);     // Catch: Exception -> L6
        return;
    L9:
        return;
    }

    static void a(File r3, byte[] r4, int r5) throws IOException {
        RandomAccessFile r6 = new RandomAccessFile(r3, "rw");
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L12;
        int r8 = r6.read(r4, r7, r5 - r7);     // Catch: Throwable -> L9
        if (r8 < 0) goto L12;
        r7 = r7 + r8;
    L9:
        th = move-exception;
        a(r6);
        throw th;
    L12:
        a(r6);
    }

    static String b() {
        byte[] r3 = new byte[16];
        a.f54129b.nextBytes(r3);
        char[] r4 = new char[32];
        int r5 = 0;
    L3:
        if (r5 >= 16) goto L6;
        byte r6 = r3[r5];
        int r7 = r5 << 1;
        char[] r8 = a.f54128a;
        r4[r7] = r8[(r6 >> 4) & 15];
        r4[r7 + 1] = r8[r6 & 15];
        r5 = r5 + 1;
        goto L3
    L6:
        return new String(r4);
    }

    static void a(Closeable r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    static int a() {
        Class<?> r3 = Class.forName("sun.misc.Unsafe");     // Catch: Throwable -> L4
        Field r4 = r3.getDeclaredField("theUnsafe");     // Catch: Throwable -> L4
        r4.setAccessible(true);     // Catch: Throwable -> L4
        Method r5 = r3.getDeclaredMethod("pageSize", null);     // Catch: Throwable -> L4
        r5.setAccessible(true);     // Catch: Throwable -> L4
        return ((Integer) r5.invoke(r4.get(null), null)).intValue();
    L4:
        return 4096;
    }

    static boolean a(File r5, byte[] r6) {
        File r3 = new File(r5.getParent(), r5.getName() + ".tmp");     // Catch: Exception -> L18
        if (d(r3) == true) goto L6;
        return false;
    L6:
        RandomAccessFile r4 = new RandomAccessFile(r3, "rw");     // Catch: Exception -> L18
        r4.setLength(r6.length);     // Catch: Throwable -> L14
        r4.write(r6);     // Catch: Throwable -> L14
        a(r4);     // Catch: Exception -> L18
        if (r5.exists() == false) goto L13;
        if (r5.delete() == false) goto L17;
    L13:
        return r3.renameTo(r5);
    L14:
        th = move-exception;
        a(r4);     // Catch: Exception -> L18
        throw th;     // Catch: Exception -> L18
    L17:
        return false;
    }
}
