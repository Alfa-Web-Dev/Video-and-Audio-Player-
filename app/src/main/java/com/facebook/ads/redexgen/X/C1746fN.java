package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import androidx.core.view.ViewCompat;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1746fN implements Serializable {
    public static byte[] A0A = null;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public static final int A0G = 0;
    public static final long serialVersionUID = 8946536326456653736L;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 92);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A0A = new byte[]{37, 52, 53, 52, 49, 52, 64, 84, 67, 21, 67, 17, 66, 65, 4, 30, 23, 30, 19, 30, 68, 82, 23, 71, 23, 70, 23, 72, 58, 127, 127, 45, 41, 33, 41, 127, 127, 59, 57, 57, 63, 52, 46, 5, 57, 53, 54, 53, 40, 110, 107, 83, 111, 99, 96, 99, 126, 57, 52, 63, 34, 4, 56, 52, 55, 52, 41, 13, 26, 15, 49, 13, 1, 2, 1, 28, 105, 126, 107, 85, 105, 101, 102, 101, 120, 85, 101, 124, 111, 120, 85, 103, 111, 110, 99, 107, 1, 22, 3, 61, 6, 27, 12, 3, 15, 11, 1, 61, 1, 13, 14, 13, 16, 31, 8, 29, 35, 8, 25, 4, 8, 35, 31, 19, 16, 19, 14, 59, 44, 57, 7, 44, 61, 32, 44, 7, 59, 55, 52, 55, 42, 7, 55, 46, 61, 42, 7, 53, 61, 60, 49, 57, 84, 82, 69, 83, 78, 83, 75, 66, 120, 68, 72, 75, 72, 85, 98, 127, 98, 122, 115, 73, 117, 121, 122, 121, 100};
    }

    static {
        A03();
        A0B = Color.parseColor(A02(14, 7, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
        A0C = Color.parseColor(A02(7, 7, 43));
        A0D = Color.parseColor(A02(21, 7, 45));
        String r3 = A02(28, 9, 69);
        A0E = Color.parseColor(r3);
        A0F = Color.parseColor(A02(0, 7, 90));
        A0G = Color.parseColor(r3);
    }

    public C1746fN(int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12) {
        this.A00 = r3;
        this.A01 = r4;
        this.A02 = r5;
        this.A03 = r6;
        this.A04 = r7;
        this.A05 = r8;
        this.A07 = r9;
        this.A08 = r10;
        this.A09 = r11;
        this.A06 = r12;
    }

    public static int A00(JSONObject r3, String r4, int r5) {
        if (r3 != null) goto L4;
        return r5;
    L4:
        if (r3.has(r4) == true) goto L6;
        return r5;
    L6:
        return Color.parseColor(r3.optString(r4));
    }

    public static C1746fN A01(JSONObject r15) {
        int r3 = A0B;
        int r6 = A00(r15, A02(37, 12, 6), r3);
        int r4 = A0C;
        int r7 = A00(r15, A02(57, 10, 7), r4);
        int r8 = A00(r15, A02(152, 14, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE), ViewCompat.MEASURED_STATE_MASK);
        int r5 = A0D;
        int r9 = A00(r15, A02(49, 8, 80), r5);
        int r10 = A0E;
        int r11 = A00(r15, A02(67, 9, 50), r10);
        int r12 = A00(r15, A02(76, 20, 86), -1);
        int r13 = A00(r15, A02(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 14, 32), -1);
        int r14 = A0G;
        int r16 = A00(r15, A02(127, 25, 4), r14);
        int r17 = A00(r15, A02(WebmConstants.MkvEbmlElement.BLOCK_MORE, 11, 74), ViewCompat.MEASURED_STATE_MASK);
        int r18 = A0E;
        return new C1746fN(r6, r7, r8, r9, r11, r12, r13, r16, r17, A00(r15, A02(96, 17, 62), r18));
    }

    public final int A04() {
        return this.A06;
    }

    public final int A05(boolean r3) {
        if (r3 == false) goto L6;
        return -1;
    L6:
        return this.A00;
    }

    public final int A06(boolean r3) {
        if (r3 == false) goto L6;
        return -1;
    L6:
        return this.A01;
    }

    public final int A07(boolean r3) {
        if (r3 == false) goto L6;
        return -1;
    L6:
        return this.A02;
    }

    public final int A08(boolean r3) {
        if (r3 == false) goto L6;
        return A0F;
    L6:
        return this.A03;
    }

    public final int A09(boolean r3) {
        if (r3 == false) goto L6;
        return this.A05;
    L6:
        return this.A04;
    }

    public final int A0A(boolean r3) {
        if (r3 == false) goto L6;
        return this.A08;
    L6:
        return this.A07;
    }

    public final int A0B(boolean r3) {
        if (r3 == false) goto L6;
        return -1;
    L6:
        return this.A09;
    }
}
