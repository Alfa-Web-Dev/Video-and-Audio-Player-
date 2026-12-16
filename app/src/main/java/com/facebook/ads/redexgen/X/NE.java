package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class NE implements InterfaceC1617dG<Bitmap> {
    public static byte[] A06;
    public static String[] A07;
    public final int A00;
    public final int A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 8);
        if (A07[7].charAt(0) == 'p') goto L9;
        A07[6] = "rTtdlTA5qc3UePbll3p";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        if (A07[4].length() != 3) goto L5;
        A07[6] = "j2OKbozXXbIBudrsn6AX9zPsXXh";
        A06 = new byte[]{1, 91, 66, 95, 7, 44, 49, 40, 36, 53, 101, 44, 54, 101, 43, 48, 41, 41, 124, 65, 90, 92, 73, 77, 80, 86, 87, 25, 93, 76, 75, 80, 87, 94, 25, 95, 80, 85, 92, 25, 90, 86, 84, 73, 75, 92, 74, 74, 80, 86, 87};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A07 = new String[]{"O8BWLXPdzHA", "6sEzkrKiC7tSlAyzako7Jr1QeLTjq7r7", "buIAODYM5Oo034kKCIV4I7ZzRqvLqiIh", "ENOGp8Grp5cb6hByXNSQMpF2JyONyocp", "tnh", "2Zn0DxkDz4CuR43sN", "3j1ga9q4MlHQ2cRzMN", "NuleDR7CXAFlpWhCDunnHJWIhrQ2pSEs"};
        A02();
    }

    public NE(int r3, int r4, boolean r5, boolean r6, boolean r7) {
        this.A02 = NE.class.getSimpleName();
        this.A01 = r3;
        this.A00 = r4;
        this.A05 = r5;
        this.A03 = r6;
        this.A04 = r7;
    }

    public static C1616dF<Bitmap> A00(Throwable r3) {
        return new C1616dF(false, null, r3);
    }

    private void A03(File r9, Bitmap r10) throws IOException {
        if (r10 != null) goto L4;
        return;
    L4:
        ByteArrayOutputStream r7 = null;
        FileOutputStream r6 = null;
        FileInputStream r5 = null;
        FileOutputStream r4 = null;
        ByteArrayOutputStream compressedBitmapOS = new ByteArrayOutputStream();     // Catch: Throwable -> L16
        r7 = compressedBitmapOS;
        r10.compress(Bitmap.CompressFormat.PNG, 100, r7);     // Catch: Throwable -> L16
        if (r7.size() < 3145728) goto L9;
        AbstractC1636dZ.A07(r7);
        AbstractC1636dZ.A07(null);
        AbstractC1636dZ.A07(null);
        AbstractC1636dZ.A07(null);
        return;
    L9:
        String r3 = r9.getCanonicalPath() + A01(0, 4, 39);     // Catch: Throwable -> L16
        File r8 = new File(r3);     // Catch: Throwable -> L16
        r8.createNewFile();     // Catch: Throwable -> L16
        r6 = new FileOutputStream(r3);     // Catch: Throwable -> L16
        r7.writeTo(r6);     // Catch: Throwable -> L16
        r6.flush();     // Catch: Throwable -> L16
        r5 = new FileInputStream(r3);     // Catch: Throwable -> L16
        r4 = new FileOutputStream(r9);     // Catch: Throwable -> L16
        byte[] r11 = new byte[1024];     // Catch: Throwable -> L16
    L10:
        int r12 = r5.read(r11);     // Catch: Throwable -> L16
        if (r12 <= 0) goto L13;
        r4.write(r11, 0, r12);     // Catch: Throwable -> L16
        goto L10
    L13:
        r8.delete();     // Catch: Throwable -> L16
        AbstractC1636dZ.A07(r7);
        AbstractC1636dZ.A07(r6);
        AbstractC1636dZ.A07(r5);
        AbstractC1636dZ.A07(r4);
        return;
    L16:
        th = move-exception;
        AbstractC1636dZ.A07(r7);
        AbstractC1636dZ.A07(r6);
        AbstractC1636dZ.A07(r5);
        AbstractC1636dZ.A07(r4);
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1617dG
    public final C1616dF<Bitmap> A4N(File r7, InterfaceC1635dY r8) {
        if (this.A04 == false) goto L5;
        Bitmap r3 = AbstractC1636dZ.A03(r7.getCanonicalPath(), this.A01, this.A00, this.A05);     // Catch: Throwable -> L12
        if (r3 != null) goto L9;
        r8.ABp(new N2(A01(4, 14, 77)));     // Catch: Throwable -> L12
        return A00(null);
    L9:
        return new C1616dF(true, r3);
    L12:
        t = move-exception;
        r7.delete();
        r8.ABp(t);
        return A00(t);
    L5:
        return new C1616dF(true, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1617dG
    public final void A5m(File r5, InterfaceC1635dY r6) throws N2 {
        if (this.A03 == true) goto L16;
        return;
    L16:
        Bitmap bitmap = AbstractC1636dZ.A03(r5.getCanonicalPath(), this.A01, this.A00, this.A05);     // Catch: Throwable -> L9 N2 -> L12
        if (bitmap == null) goto L7;
        A03(r5, bitmap);     // Catch: Throwable -> L9 N2 -> L12
        return;
    L7:
        r5.delete();     // Catch: Throwable -> L9 N2 -> L12
        throw new N2(A01(4, 14, 77));     // Catch: Throwable -> L9 N2 -> L12
    L12:
        e = move-exception;
        r6.AC6(e);
        throw e;
    L9:
        th = move-exception;
        r6.AC6(th);
        Throwable t2 = new N2(A01(18, 33, 49), th);
        throw t2;
    }
}
