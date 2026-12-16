package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AA implements YJ {
    public static byte[] A02;
    public static String[] A03;
    public static final AA A04 = null;
    public int A00;
    public String A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 24);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A02 = new byte[]{-85, 2, -5, -8, -5, -4, 4, -5};
    }

    static {
        A03 = new String[]{"G7GEIFXQO0Z9knaD65J", "LU", "TxwOYA7", "YxevNS8bXFAH5VaKrygLNdh4CskJzyrt", "iEB1vloiw8ckhFihZ40QAJj64RoVIDAp", "bF73JiHdj0lnKvGtrwNOLewzjJHOG6S6", "kUa6UXYHdQtWxOz9IwH", "EgpdIffl5aQpLFffOrQPdrMOwEuEbyXi"};
        A05();
        A04 = new AA();
    }

    public AA() {
        this.A01 = A01(1, 7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        this.A00 = 5;
    }

    public static AA A00() {
        return A04;
    }

    private String A02(String r5) {
        if (this.A01 != null) goto L5;
        return r5;
    L5:
        return this.A01 + A01(0, 1, 89) + r5;
    }

    public static String A03(String r3, Throwable r4) {
        return r3 + '\n' + A04(r4);
    }

    public static String A04(Throwable r3) {
        if (r3 == null) goto L4;
        String r4 = Log.getStackTraceString(r3);
        if (A03[4].length() != 32) goto L8;
        A03[4] = "7efMYS04S7Ii4KLq2z2QBIFLiK16lV4b";
        return r4;
    L8:
        throw new RuntimeException();
    L4:
        return A01(0, 0, 77);
    }

    private void A06(int r3, String r4, String r5) {
        Log.println(r3, A02(r4), r5);
    }

    private void A07(int r3, String r4, String r5, Throwable r6) {
        Log.println(r3, A02(r4), A03(r5, r6));
    }

    @Override // com.facebook.ads.redexgen.X.YJ
    public final void AAX(String r3, String r4) {
        A06(4, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.YJ
    public final void AAY(String r3, String r4, Throwable r5) {
        A07(4, r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.YJ
    public final boolean ABG(int r3) {
        if (this.A00 > r3) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.YJ
    public final void AKr(int r3) {
        this.A00 = r3;
    }
}
