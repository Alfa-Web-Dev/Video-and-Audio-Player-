package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class l4 {
    public static byte[] A00;
    public static String[] A01;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 86);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{92, 88, 84, 82, 80};
    }

    static {
        A01 = new String[]{"saA", "gsu0V7M30A0NMF7CCSUYPh3cFWPt1hff", "hVxu2Q6ZShYzBI97SqaChGOYIegrj2bT", "iLekaVu0ssZ24ywI2n5i0", "ZQTLQEWltIyhgyN12SCZP", "FIPHcIP", "kvf5zj6hzySbenz4GqUtk8dS7ChHa1Hj", "NwuZH9dVnpyA530YX9Yk4gKqarhwm0Sh"};
        A04();
    }

    public static int A00(BitmapFactory.Options r3, int halfWidth, int r5) {
        int width = r3.outHeight;
        int height = r3.outWidth;
        int halfHeight = 1;
        if (width > r5) goto L5;
        if (height > halfWidth) goto L5;
    L11:
        return halfHeight;
    L5:
        int inSampleSize = width / 2;
        int width2 = height / 2;
    L7:
        if ((inSampleSize / halfHeight) < r5) goto L11;
        if ((width2 / halfHeight) < halfWidth) goto L11;
        halfHeight = halfHeight * 2;
        goto L7
    }

    public static Bitmap A01(InputStream r4, int r5, int r6) throws IOException {
        C1637da r3 = new C1637da(r4);
        r3.mark(8192);
        BitmapFactory.Options r7 = new BitmapFactory.Options();
        r7.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(r3, null, r7);
        r3.reset();
        if (r3.A00() == true) goto L6;
        r7.inSampleSize = A00(r7, r6, r5);
        r7.inJustDecodeBounds = false;
        return BitmapFactory.decodeStream(r3, null, r7);
    L6:
        Bitmap r8 = BitmapFactory.decodeStream(r3);
        String[] r9 = A01;
        String r10 = r9[2];
        String r11 = r9[6];
        if (r10.charAt(29) == r11.charAt(29)) goto L11;
        A01[7] = "VCmc3JPUbNaRwcggqLYvJLdbl9zvOrS8";
        return r8;
    L11:
        throw new RuntimeException();
    }

    public static Bitmap A02(String r3, int r4, int r5, C2097lA r6) {
        BitmapFactory.Options r7 = new BitmapFactory.Options();     // Catch: Throwable -> L4
        r7.inJustDecodeBounds = true;     // Catch: Throwable -> L4
        BitmapFactory.decodeFile(r3, r7);     // Catch: Throwable -> L4
        r7.inSampleSize = A00(r7, r5, r4);     // Catch: Throwable -> L4
        r7.inJustDecodeBounds = false;     // Catch: Throwable -> L4
        return BitmapFactory.decodeFile(r3, r7);
    L4:
        t = move-exception;
        InterfaceC2127le r8 = r6.A08();
        int r9 = AbstractC2128lf.A1h;
        C2129lg r10 = new C2129lg(t);
        r8.ABz(A03(0, 5, 99), r9, r10);
        return null;
    }
}
