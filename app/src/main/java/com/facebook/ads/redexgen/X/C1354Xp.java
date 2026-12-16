package com.facebook.ads.redexgen.X;

import android.view.Surface;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1354Xp {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[5].length() != 10) goto L6;
        String[] r9 = A01;
        r9[7] = "urIJOIyy4aevi5vEN5";
        r9[1] = "JLkAHhTV3YENb2sywu8n";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 86);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{90, 125, 117, 112, 121, 120, 60, 104, 115, 60, 127, 125, 112, 112, 60, 79, 105, 110, 122, 125, 127, 121, 50, 111, 121, 104, 90, 110, 125, 113, 121, 78, 125, 104, 121, 52, 11, 6, 7, 13, 36, 16, 3, 15, 7, 48, 7, 14, 7, 3, 17, 7, 42, 7, 14, 18, 7, 16};
    }

    static {
        A01 = new String[]{"B9TJqklarPRFtfXsOo6I58cUd9q9Kscm", "6UePzNsgB1ds96rs0ndO", "DTygtfV4bhaTAO5ZiHdZxQ27teMVSSX9", "rXjWUYna41IY7pcXCJJndleKYuaPVeYl", "DNwhpvkHSCgdUOCUEQDdrRjWuet3YdvQ", "kqess2NDGK", "qown7fUHytRGu6mVFVqi7Yf48PkFWs5k", "OhNFnmzff46Kq9n7rk"};
        A01();
    }

    public static void A02(Surface r3, float r4) {
        if (r4 != 0.0f) goto L5;
        int compatibility = 0;
    L10:
        r3.setFrameRate(r4, compatibility);     // Catch: IllegalStateException -> L7
        return;
    L7:
        e = move-exception;
        MV.A08(A00(35, 23, 52), A00(0, 35, 74), e);
        return;
    L5:
        compatibility = 1;
        goto L10
    }
}
