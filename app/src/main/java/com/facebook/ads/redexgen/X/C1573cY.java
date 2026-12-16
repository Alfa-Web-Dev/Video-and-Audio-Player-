package com.facebook.ads.redexgen.X;

import android.text.Layout;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1573cY {
    public static byte[] A0B;
    public static String[] A0C;
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public CharSequence A0A;

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 93);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A0B = new byte[]{-16, 9, 6, 9, 10, 18, 9, -69, 15, 0, 19, 15, -36, 7, 4, 2, 9, 8, 0, 9, 15, -43, -69, 38, 52, 49, 69, 67, 67, 18, 68, 52, 31, 48, 65, 66, 52, 65};
    }

    static {
        A0C = new String[]{"KNc2hdRQInPkvAdwvsVpsb99LufFiSRR", "dZDEfuxfUqYPvIq", "gHZhwAF9WaVK0LTtLC65p1", "DJJP", "YK8MlXejr35lC06DePh64YZonpwrHbW6", "J26EBe1f9Yh4Wqq1LsnGLaZnDVdqLaCD", "IvKViWGbLRbd8GYaH6BKwEyxqHOw5", "sRSoLOyVtLtjPIC"};
        A06();
    }

    public C1573cY() {
        this.A09 = 0;
        this.A08 = 0;
        this.A06 = 2;
        this.A00 = -3.4028235E38f;
        this.A04 = 1;
        this.A03 = 0;
        this.A01 = -3.4028235E38f;
        this.A05 = Integer.MIN_VALUE;
        this.A02 = 1.0f;
        this.A07 = Integer.MIN_VALUE;
    }

    public static float A00(float r3, int r4) {
        if (r3 == (-3.4028235E38f)) goto L11;
        if (r4 != 0) goto L11;
        if (r3 >= 0.0f) goto L8;
    L9:
        return 1.0f;
    L8:
        if (r3 > 1.0f) goto L9;
    L11:
        if (r3 == (-3.4028235E38f)) goto L13;
        return r3;
    L13:
        if (r4 != 0) goto L15;
        return 1.0f;
    L15:
        return -3.4028235E38f;
    }

    public static float A01(int r3) {
        switch(r3) {
            case 4: goto L7;
            case 5: goto L5;
            default: goto L3;
        };
    L3:
        return 0.5f;
    L5:
        return 1.0f;
    L7:
        return 0.0f;
    }

    public static float A02(int r5, float r6) {
        switch(r5) {
            case 0: goto L18;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L5;
        };
    L6:
        return r6;
    L5:
        throw new IllegalStateException(String.valueOf(r5));
    L8:
        if (r6 <= 0.5f) goto L10;
        float r4 = 1.0f - r6;
        if (A0C[5].charAt(26) == 'j') goto L16;
        A0C[2] = "QaaknMwN1rjCGrnOaZLPGx";
        return r4 * 2.0f;
    L16:
        throw new RuntimeException();
    L10:
        return 2.0f * r6;
    L18:
        return 1.0f - r6;
    }

    public static int A03(int r3) {
        switch(r3) {
            case 1: goto L7;
            case 2: goto L3;
            case 3: goto L5;
            case 4: goto L7;
            case 5: goto L5;
            default: goto L3;
        };
    L3:
        return 1;
    L5:
        return 2;
    L7:
        return 0;
    }

    public static Layout.Alignment A04(int r4) {
        switch(r4) {
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            case 4: goto L10;
            case 5: goto L6;
            default: goto L3;
        };
    L3:
        MV.A07(A05(23, 15, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), A05(0, 23, 62) + r4);
        return null;
    L6:
        return Layout.Alignment.ALIGN_OPPOSITE;
    L8:
        return Layout.Alignment.ALIGN_CENTER;
    L10:
        return Layout.Alignment.ALIGN_NORMAL;
    }

    public final C1052Ld A07() {
        if (this.A01 == (-3.4028235E38f)) goto L13;
        float r3 = this.A01;
    L6:
        if (this.A05 == Integer.MIN_VALUE) goto L12;
        int r4 = this.A05;
    L8:
        C1052Ld r5 = new C1052Ld().A0F(A04(this.A06)).A07(A00(this.A00, this.A04), this.A04).A09(this.A03).A04(r3).A0A(r4);
        float r6 = this.A02;
        float position = A02(r4, r3);
        C1052Ld r7 = r5.A06(Math.min(r6, position)).A0B(this.A07);
        if (this.A0A == null) goto L11;
        r7.A0G(this.A0A);
    L11:
        return r7;
    L12:
        r4 = A03(this.A06);
        goto L8
    L13:
        r3 = A01(this.A06);
        goto L6
    }

    public final C1566cR A08() {
        return new C1566cR(A07().A0H(), this.A09, this.A08);
    }
}
