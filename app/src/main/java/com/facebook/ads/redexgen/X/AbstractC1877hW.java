package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1877hW {
    public static boolean A00;
    public static byte[] A01;
    public static String[] A02;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A02[2].charAt(4) == 'h') goto L11;
        A02[5] = "V4DWKv2CalsHghC0GoFw5ZQ5aRA0odCa";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] - r6) - 71);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A03() {
        A01 = new byte[]{-1, 36, 46, 43, 39, 28, 52, 8, 32, 47, 45, 36, 30, 46, -37, 36, 46, -37, 41, 48, 39, 39, -23, 9, 28, 42, 38, 44, 41, 26, 28, 42, -41, 32, 42, -41, 37, 44, 35, 35, -27, -65, -54, -43, -46, -51, -54, -35, -46, -40, -41, -119, -49, -54, -46, -43, -50, -51, -105, -34, -32, -35};
    }

    static {
        A02 = new String[]{"Y0rICHp14ARSNu9MlXOQlrQKpJ7V2hwf", "9bmfgm9m8nITbmWk0ICcMAG3MrS", "cwEc0HiI6y8ZhWJ4MUGuUSsWKgKIPOUb", "CeguwAwwe", "1UN8Pz5pD", "KG5kSs2s3o8nfvSCZiVMOrQyfdZTA2DP", "BO8EwxINC4bfwl9QwPIiUjcYWt5Jq71N", "VnsxrIf3KddrD6MinhDJfsdqz9CBs5tu"};
        A03();
        A00 = true;
    }

    public static BitmapDrawable A00(C0952Hc r7, String r8) {
    L22:
        th = move-exception;
        InterfaceC2127le r5 = r7.A08();
        int r4 = AbstractC2128lf.A1u;
        C2129lg r3 = new C2129lg(th);
        r5.ABz(A02(59, 3, 42), r4, r3);
        return null;
    L4:
        if (TextUtils.isEmpty(r8) == false) goto L6;
        return null;
    L6:
        byte[] r6 = Base64.decode(r8, 0);     // Catch: Throwable -> L22
        Bitmap overlayBm = BitmapFactory.decodeByteArray(r6, 0, r6.length);     // Catch: Throwable -> L22
        if (overlayBm != null) goto L9;
    L21:
        return null;
    L9:
        if (A00 == true) goto L11;
    L13:
        BitmapDrawable overlayRepeat = new BitmapDrawable(overlayBm);     // Catch: Throwable -> L22
        overlayRepeat.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);     // Catch: Throwable -> L22
        Resources r9 = r7.getResources();     // Catch: Throwable -> L22
        if (r9 == null) goto L19;
        DisplayMetrics r10 = r9.getDisplayMetrics();     // Catch: Throwable -> L22
        if (r10 == null) goto L18;
        overlayRepeat.setTargetDensity(r10.densityDpi);     // Catch: Throwable -> L22
    L20:
        return overlayRepeat;
    L18:
        A04(r7, A02(0, 23, 116));     // Catch: Throwable -> L22
        goto L20
    L19:
        A04(r7, A02(23, 18, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE));     // Catch: Throwable -> L22
        goto L20
    L11:
        if (A05(r7, overlayBm) == true) goto L13;
        goto L13
    }

    public static C1876hV A01(C0952Hc r7, String r8) {
    L11:
        th = move-exception;
        InterfaceC2127le r5 = r7.A08();
        int r4 = AbstractC2128lf.A1u;
        C2129lg r3 = new C2129lg(th);
        r5.ABz(A02(59, 3, 42), r4, r3);
        return null;
    L4:
        if (TextUtils.isEmpty(r8) == false) goto L6;
        return null;
    L6:
        BitmapDrawable r6 = A00(r7, r8);     // Catch: Throwable -> L11
        if (r6 != null) goto L9;
        return null;
    L9:
        C1876hV r9 = new C1876hV(r7);     // Catch: Throwable -> L11
        r9.setBackground(r6);     // Catch: Throwable -> L11
        r9.setClickable(false);     // Catch: Throwable -> L11
        r9.setFocusable(false);     // Catch: Throwable -> L11
        return r9;
    }

    public static void A04(C0952Hc r5, String r6) {
        InterfaceC2127le r7 = r5.A08();
        int r4 = AbstractC2128lf.A1u;
        C2129lg r3 = new C2129lg(r6);
        r7.ABz(A02(59, 3, 42), r4, r3);
    }

    public static boolean A05(C0952Hc r5, Bitmap r6) {
        int r3 = 0;
    L3:
        int r4 = r6.getWidth();
        if (A02[2].charAt(4) == 'h') goto L19;
        A02[2] = "44dBdHmZhYYzc5DiIB6SXSnn6xfqMO61";
        if (r3 >= r4) goto L16;
        int pixel = 0;
    L8:
        int x2 = r6.getHeight();
        if (pixel >= x2) goto L15;
        int x3 = r6.getPixel(r3, pixel);
        if ((Color.alpha(x3) / 255.0f) > 0.03f) goto L12;
        pixel = pixel + 1;
        goto L8
    L12:
        A04(r5, A02(41, 18, 34));
        return false;
    L15:
        r3 = r3 + 1;
        goto L3
    L16:
        return true;
    L19:
        throw new RuntimeException();
    }
}
