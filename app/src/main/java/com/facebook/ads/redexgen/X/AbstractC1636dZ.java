package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1636dZ {
    public static byte[] A00;
    public static String[] A01;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 61);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A00 = new byte[]{46, 33, 36, 45, 114, 103, 103};
    }

    static {
        A01 = new String[]{"4URjdcTGi", "po9yLUIJbjuRtvjPhj4uP8cF498HgQ7z", "A5AHd5fBub1PIS7BLeiOb31fcQ17YwU8", "7guNTFBtCQQPAQraYFx6g1j01ajqBsWs", "X9RV0REptiddGsEup40thUtqdeB8esnY", "0C3GUy", "3nXE0n0RsgZda9T4UBJMMBhHqECNX4hJ", "fMU9hpupPxlpGPmSXOlz6ZuRTfjSB1qP"};
        A06();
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
        r7.inSampleSize = A00(r7, r5, r6);
        r7.inJustDecodeBounds = false;
        return BitmapFactory.decodeStream(r3, null, r7);
    L6:
        Bitmap r8 = BitmapFactory.decodeStream(r3);
        String[] r9 = A01;
        String r10 = r9[1];
        String r11 = r9[3];
        if (r10.charAt(6) == r11.charAt(6)) goto L11;
        String[] r12 = A01;
        r12[1] = "xOKPhJohz1vwkifwSHBqQxwaG6oYsLRa";
        r12[3] = "yZ4TeTLFGP8GfQlVKCBWTEY5EmutY3CM";
        return r8;
    L11:
        throw new RuntimeException();
    }

    public static Bitmap A02(String r3, int r4, int r5) {
        BitmapFactory.Options r6 = new BitmapFactory.Options();
        r6.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(r3, r6);
        r6.inSampleSize = A00(r6, r4, r5);
        r6.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(r3, r6);
    }

    public static Bitmap A03(String r3, int r4, int r5, boolean r6) throws IOException {
        FileInputStream r7 = new FileInputStream(new File(r3));     // Catch: Throwable -> L16
        if (r4 <= 0) goto L13;
        if (r5 <= 0) goto L13;
        if (r6 == false) goto L10;
        Bitmap r8 = A01(r7, r4, r5);     // Catch: Throwable -> L16
        A07(r7);
        return r8;
    L10:
        Bitmap r9 = A02(r3, r4, r5);     // Catch: Throwable -> L16
        A07(r7);
        return r9;
    L13:
        Bitmap r10 = BitmapFactory.decodeStream(r7);     // Catch: Throwable -> L16
        A07(r7);
        return r10;
    L16:
        th = move-exception;
        A07(null);
        throw th;
    }

    public static String A05(File r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        return A04(0, 7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) + r4.getPath();
    }

    public static void A07(Closeable r3) {
        if (r3 != null) goto L7;
        return;
    L7:
        r3.close();     // Catch: IOException -> L6
        return;
    }
}
