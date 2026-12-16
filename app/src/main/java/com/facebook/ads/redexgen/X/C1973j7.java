package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.animation.Interpolator;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.j7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1973j7 {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Interpolator A05;
    public boolean A06;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 35);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A07 = new byte[]{111, 64, 6, 95, 73, 83, 6, 86, 84, 73, 80, 79, 66, 67, 6, 71, 72, 6, 79, 72, 82, 67, 84, 86, 73, 74, 71, 82, 73, 84, 10, 6, 95, 73, 83, 6, 75, 83, 85, 82, 6, 85, 67, 82, 6, 71, 6, 86, 73, 85, 79, 82, 79, 80, 67, 6, 66, 83, 84, 71, 82, 79, 73, 72, 8, 63, 57, 35, 57, 54, 63, 40, 12, 51, 63, 45, 30, 46, 63, 34, 33, 33, 109, 41, 56, 63, 44, 57, 36, 34, 35, 109, 32, 56, 62, 57, 109, 47, 40, 109, 44, 109, 61, 34, 62, 36, 57, 36, 59, 40, 109, 35, 56, 32, 47, 40, 63, 102, 88, 90, 90, 65, 93, 21, 102, 86, 71, 90, 89, 89, 21, 84, 86, 65, 92, 90, 91, 21, 92, 70, 21, 87, 80, 92, 91, 82, 21, 64, 69, 81, 84, 65, 80, 81, 21, 65, 90, 90, 21, 83, 71, 80, 68, 64, 80, 91, 65, 89, 76, 27, 21, 120, 84, 94, 80, 21, 70, 64, 71, 80, 21, 76, 90, 64, 21, 84, 71, 80, 21, 91, 90, 65, 21, 86, 93, 84, 91, 82, 92, 91, 82, 21, 92, 65, 21, 64, 91, 89, 80, 70, 70, 21, 91, 80, 86, 80, 70, 70, 84, 71, 76};
    }

    static {
        A08 = new String[]{"mhxsSpCIE", "HPHd8ajTElCt4xjey", "7Zb31Oi", "DD", "BNYok10xEf4gIs6uNCWHihSbJqoYG9kt", "IDmLc2m45tKSy5LkWISCl9o5476O0eoP", "nkkzGeiOD1wUj3jYejs7CProiVmlcOmv", "T15Acsoxou"};
        A02();
    }

    public C1973j7(int r3, int r4) {
        this(r3, r4, Integer.MIN_VALUE, null);
    }

    public C1973j7(int r3, int r4, int r5, Interpolator r6) {
        this.A04 = -1;
        this.A06 = false;
        this.A00 = 0;
        this.A02 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A05 = r6;
    }

    private void A01() {
        if (this.A05 == null) goto L7;
        if (this.A01 >= 1) goto L7;
        throw new IllegalStateException(A00(0, 64, 5));
    L7:
        if (this.A01 < 1) goto L10;
        return;
    L10:
        throw new IllegalStateException(A00(76, 41, 110));
    }

    public final void A03(int r3) {
        this.A04 = r3;
    }

    public final void A04(int r3, int r4, int r5, Interpolator r6) {
        this.A02 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A05 = r6;
        this.A06 = true;
    }

    public final void A05(C7N r7) {
        if (this.A04 < 0) goto L6;
        int r3 = this.A04;
        this.A04 = -1;
        r7.A1W(r3);
        this.A06 = false;
        return;
    L6:
        boolean r4 = this.A06;
        String[] r5 = A08;
        if (r5[0].length() == r5[7].length()) goto L29;
        String[] r6 = A08;
        r6[2] = "212KLvw";
        r6[1] = "ScHRjLy9POjuhpXgs";
        if (r4 == false) goto L27;
        A01();
        if (this.A05 != null) goto L26;
        int r8 = this.A01;
        if (A08[5].charAt(7) == 'm') goto L22;
        String[] r9 = A08;
        r9[6] = "zRXbG2Pg2WQl47tw6BDwFwXd2KU4dPOe";
        r9[4] = "nOulwAzWUzM6mtcilc92MTdFBYoxfopf";
        if (r8 != Integer.MIN_VALUE) goto L25;
    L16:
        r7.A08.A0A(this.A02, this.A03);
    L17:
        this.A00++;
        if (this.A00 <= 10) goto L20;
        Log.e(A00(64, 12, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), A00(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 104, 22));
    L20:
        this.A06 = false;
        return;
    L25:
        r7.A08.A0B(this.A02, this.A03, this.A01);
        goto L17
    L22:
        String[] r10 = A08;
        r10[0] = "ZgMLwAgsg";
        r10[7] = "4bf8d9ADjt";
        if (r8 != Integer.MIN_VALUE) goto L25;
    L26:
        r7.A08.A0C(this.A02, this.A03, this.A01, this.A05);
        goto L17
    L27:
        this.A00 = 0;
        return;
    L29:
        throw new RuntimeException();
    }

    public final boolean A06() {
        if (this.A04 < 0) goto L6;
        return true;
    L6:
        return false;
    }
}
