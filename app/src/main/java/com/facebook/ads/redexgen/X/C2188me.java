package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2188me {
    public static byte[] A01;
    public final File A00;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 41);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{-90, -60, -47, -47, -46, -41, -125, -56, -47, -42, -40, -43, -56, -125, -118, -120, -42, -118, -125, -52, -42, -125, -60, -125, -57, -52, -43, -56, -58, -41, -46, -43, -36, -118, -91, -83, -80, -87, -88, 100, -72, -77, 100, -89, -74, -87, -91, -72, -87, 100, -88, -83, -74, -87, -89, -72, -77, -74, -67, 100, 107, 105, -73, 107, -58, -62, -45, -60, -53, -65, -52, -49, -57};
    }

    public C2188me(File r3) {
        this.A00 = r3;
    }

    public static C2188me A00(String r4, Context r5) throws IOException {
        File filesDir = new File(r5.getFilesDir(), A01(64, 9, 55));
        A03(filesDir);
        File fbsdklogDir = new File(filesDir, r4);
        A03(fbsdklogDir);
        return new C2188me(fbsdklogDir);
    }

    public static void A03(File r5) throws IOException {
        if (r5.exists() == true) goto L7;
        if (r5.mkdir() == true) goto L7;
        throw new C2189mf(String.format(Locale.US, A01(33, 31, 27), new Object[]{r5.getCanonicalPath()}));
    L7:
        if (r5.isDirectory() == false) goto L10;
        return;
    L10:
        throw new C2189mf(String.format(Locale.US, A01(0, 33, 58), new Object[]{r5.getCanonicalPath()}));
    }

    public final C2188me A04(String r3) throws IOException {
        File r4 = new File(this.A00, r3);
        A03(r4);
        return new C2188me(r4);
    }

    public final File A05() {
        return this.A00;
    }
}
