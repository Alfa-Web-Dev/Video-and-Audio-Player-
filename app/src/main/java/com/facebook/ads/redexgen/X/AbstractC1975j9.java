package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.j9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1975j9 {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public View A01;
    public AbstractC1962iw A02;
    public C7N A03;
    public boolean A04;
    public boolean A05;
    public final C1973j7 A06;

    public static String A08(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 28);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        byte[] r3 = {78, 105, 113, 102, 107, 110, 99, 39, 115, 102, 117, 96, 98, 115, 39, 119, 104, 116, 110, 115, 110, 104, 105, 22, 39, 53, 53, 35, 34, 102, 41, 48, 35, 52, 102, 50, 39, 52, 33, 35, 50, 102, 54, 41, 53, 47, 50, 47, 41, 40, 102, 49, 46, 47, 42, 35, 102, 53, 43, 41, 41, 50, 46, 102, 53, 37, 52, 41, 42, 42, 47, 40, 33, 104, 78, 121, 127, 101, 127, 112, 121, 110, 74, 117, 121, 107};
        String[] r4 = A08;
        String r5 = r4[4];
        String r6 = r4[1];
        if (r5.length() != r6.length()) goto L5;
        A08[7] = "8BqCBekg5p6xdwXQXpIxknueaPhzjw";
        A07 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    public abstract void A0G();

    public abstract void A0I(int r3, int r4, C1977jB r5, C1973j7 r6);

    public abstract void A0L(View r3, C1977jB r4, C1973j7 r5);

    static {
        A08 = new String[]{"ffTcX10Z9", "veDPHJ", "R", "iWatF5LLo", "0slLts", "p92m", "9", "eFvKPH9TFpfstHyCObyNN72zUjBGeH"};
        A09();
    }

    public AbstractC1975j9() {
        this.A00 = -1;
        this.A06 = new C1973j7(0, 0);
    }

    private final int A06(View r3) {
        return this.A03.A1D(r3);
    }

    private final View A07(int r3) {
        return this.A03.A06.A1z(r3);
    }

    private void A0A(int r6, int r7) {
        C7N r3 = this.A03;
        if (this.A05 == true) goto L5;
    L7:
        A0F();
    L8:
        this.A04 = false;
        if (this.A01 == null) goto L20;
        int r4 = A06(this.A01);
        String[] r5 = A08;
        String r8 = r5[4];
        String r9 = r5[1];
        if (r8.length() != r9.length()) goto L13;
        String[] r10 = A08;
        r10[3] = "1zDtC4ICw";
        r10[0] = "WYaFIbeKL";
        if (r4 != this.A00) goto L29;
        A0L(this.A01, r3.A0s, this.A06);
        C1973j7 r11 = this.A06;
        if (A08[5].length() == 9) goto L28;
        String[] r12 = A08;
        r12[6] = "M";
        r12[2] = "Q";
        r11.A05(r3);
        A0F();
        goto L20
    L28:
        A08[5] = "sldJFA0K947j";
        r11.A05(r3);
        A0F();
        goto L20
    L29:
        Log.e(A08(74, 12, 0), A08(23, 51, 90));
        this.A01 = null;
        goto L20
    L13:
        throw new RuntimeException();
    L20:
        if (this.A05 == false) goto L30;
        A0I(r6, r7, r3.A0s, this.A06);
        boolean hadJumpTarget = this.A06.A06();
        this.A06.A05(r3);
        if (hadJumpTarget == true) goto L24;
        return;
    L24:
        if (this.A05 == false) goto L27;
        this.A04 = true;
        r3.A08.A07();
        return;
    L27:
        A0F();
        return;
    L30:
        return;
    L5:
        if (this.A00 == (-1)) goto L7;
        if (r3 != null) goto L8;
        goto L7
    }

    public static /* synthetic */ void A0B(AbstractC1975j9 r3, int r4, int r5) {
        r3.A0A(r4, r5);
    }

    public final int A0C() {
        return this.A03.A06.A1T();
    }

    public final int A0D() {
        return this.A00;
    }

    public final AbstractC1962iw A0E() {
        return this.A02;
    }

    public final void A0F() {
        if (this.A05 == true) goto L5;
        return;
    L5:
        A0G();
        C1977jB.A00(this.A03.A0s, -1);
        this.A01 = null;
        this.A00 = -1;
        this.A04 = false;
        this.A05 = false;
        AbstractC1962iw.A1F(this.A02, this);
        this.A02 = null;
        this.A03 = null;
    }

    public final void A0H(int r3) {
        this.A00 = r3;
    }

    public final void A0J(PointF r5) {
        float r3 = (float) Math.sqrt((r5.x * r5.x) + (r5.y * r5.y));
        float magnitude = r5.x;
        r5.x = magnitude / r3;
        float magnitude2 = r5.y;
        r5.y = magnitude2 / r3;
    }

    public final void A0K(View r3) {
        if (A06(r3) != A0D()) goto L6;
        this.A01 = r3;
        return;
    }

    public final void A0M(C7N r4, AbstractC1962iw r5) {
        this.A03 = r4;
        this.A02 = r5;
        if (this.A00 == (-1)) goto L7;
        C1977jB.A00(this.A03.A0s, this.A00);
        this.A05 = true;
        this.A04 = true;
        this.A01 = A07(A0D());
        this.A03.A08.A07();
        return;
    L7:
        throw new IllegalArgumentException(A08(0, 23, 27));
    }

    public final boolean A0N() {
        return this.A04;
    }

    public final boolean A0O() {
        return this.A05;
    }
}
