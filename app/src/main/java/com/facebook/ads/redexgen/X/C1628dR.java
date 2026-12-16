package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1628dR {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 71);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{53, 124, 102, 53, 123, 122, 97, 53, 113, 124, 103, 112, 118, 97, 122, 103, 108, 52, 7, 42, 49, 38, 32, 55, 44, 49, 58, 99, 102, 48, 99, 32, 34, 45, 100, 55, 99, 33, 38, 99, 32, 49, 38, 34, 55, 38, 39, 110, 89, 89, 68, 89, 11, 89, 78, 72, 89, 78, 74, 95, 78, 11, 81, 78, 89, 68, 6, 88, 66, 81, 78, 11, 77, 66, 71, 78, 11, 36, 19, 19, 14, 19, 65, 18, 4, 21, 65, 13, 0, 18, 21, 65, 12, 14, 5, 8, 7, 8, 4, 5, 65, 5, 0, 21, 4, 65, 21, 14, 65, 69, 106, 111, 102, 35, 99, 102, 117};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static synchronized void A06(File r6) throws IOException {
        monitor-enter(C1628dR.class);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (r6.exists() == false) goto L12;
        if (r6.isDirectory() == false) goto L10;
    L13:
        monitor-exit(C1628dR.class);
        return;
    L10:
        throw new IOException(A00(109, 5, 68) + r6 + A00(0, 18, 82));     // Catch: Throwable -> L17
    L12:
        if (r6.mkdirs() == true) goto L13;
        throw new IOException(String.format(Locale.US, A00(18, 29, 4), new Object[]{r6.getAbsolutePath()}));     // Catch: Throwable -> L17
    }

    public C1628dR() {
    }

    public static List<File> A01(File r3) {
        LinkedList r4 = new LinkedList();
        File[] r5 = r3.listFiles();
        if (r5 == null) goto L6;
        List<File> r6 = Arrays.asList(r5);
        Collections.sort(r6, new C1627dQ(null));
        return r6;
    L6:
        return r4;
    }

    public static void A03(File r5) throws IOException {
        if (r5.exists() == false) goto L8;
        long r3 = System.currentTimeMillis();
        if (r5.setLastModified(r3) == true) goto L11;
        A04(r5);
        if (r5.lastModified() < r3) goto L10;
        return;
    L10:
        throw new IOException(A00(77, 32, 38) + r5);
    L11:
        return;
    }

    public static void A04(File r7) throws IOException {
        long r4 = r7.length();
        if (r4 != 0) goto L6;
        A05(r7);
        return;
    L6:
        RandomAccessFile r6 = new RandomAccessFile(r7, A00(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 3, 86));
        long size = r4 - 1;
        r6.seek(size);
        byte r3 = r6.readByte();
        r6.seek(r4 - 1);
        r6.write(r3);
        r6.close();
    }

    public static void A05(File r4) throws IOException {
        if (r4.delete() == false) goto L8;
        if (r4.createNewFile() == false) goto L8;
        return;
    L8:
        throw new IOException(A00(47, 30, 108) + r4);
    }
}
