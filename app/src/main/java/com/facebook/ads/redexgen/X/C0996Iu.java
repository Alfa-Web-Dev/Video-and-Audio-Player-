package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Iu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0996Iu extends AbstractC1975j9 {
    public static byte[] A06;
    public int A00;
    public int A01;
    public PointF A02;
    public final float A03;
    public final DecelerateInterpolator A04;
    public final LinearInterpolator A05;

    static {
        A04();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final int A02(View r9, int r10) {
        AbstractC1962iw r3 = A0E();
        if (r3 != null) goto L5;
        return 0;
    L5:
        if (r3.A2w() == false) goto L10;
        C1963ix r4 = (C1963ix) r9.getLayoutParams();
        return A0T(r3.A1n(r9) - r4.topMargin, r3.A1i(r9) + r4.bottomMargin, r3.A1d(), r3.A1U() - r3.A1a(), r10);
    L10:
        return 0;
    }

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 35);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A06 = new byte[]{41, 12, 11, 0, 4, 23, 54, 8, 10, 10, 17, 13, 54, 6, 23, 10, 9, 9, 0, 23, 21, 35, 57, 108, 63, 36, 35, 57, 32, 40, 108, 35, 58, 41, 62, 62, 37, 40, 41, 108, 47, 35, 33, 60, 57, 56, 41, 31, 47, 62, 35, 32, 32, 26, 41, 47, 56, 35, 62, 10, 35, 62, 28, 35, 63, 37, 56, 37, 35, 34, 108, 59, 36, 41, 34, 108, 56, 36, 41, 108, 0, 45, 53, 35, 57, 56, 1, 45, 34, 45, 43, 41, 62, 108, 40, 35, 41, 63, 108, 34, 35, 56, 108, 37, 33, 60, 32, 41, 33, 41, 34, 56, 108, 42, 55, 56, 41, 121, 41, 43, 60, 63, 60, 43, 60, 55, 58, 60, 121, 42, 49, 54, 44, 53, 61, 121, 59, 60, 121, 54, 55, 60, 121, 54, 63, 121, 45, 49, 60, 121, 58, 54, 55, 42, 45, 56, 55, 45, 42, 121, 61, 60, 63, 48, 55, 60, 61, 121, 48, 55, 121, 10, 52, 54, 54, 45, 49, 10, 58, 43, 54, 53, 53, 60, 43, 117, 121, 42, 45, 56, 43, 45, 48, 55, 62, 121, 46, 48, 45, 49, 121, 10, 23, 24, 9, 6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public int A0U(View r9, int r10) {
        AbstractC1962iw r3 = A0E();
        if (r3 != null) goto L5;
        return 0;
    L5:
        if (r3.A2v() == false) goto L10;
        C1963ix r4 = (C1963ix) r9.getLayoutParams();
        return A0T(r3.A1j(r9) - r4.leftMargin, r3.A1m(r9) + r4.rightMargin, r3.A1b(), r3.A1e() - r3.A1c(), r10);
    L10:
        return 0;
    }

    public C0996Iu(Context r3) {
        this.A05 = new LinearInterpolator();
        this.A04 = new DecelerateInterpolator();
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = A0P(r3.getResources().getDisplayMetrics());
    }

    private final int A00() {
        if (this.A02 != null) goto L5;
    L6:
        return 0;
    L5:
        if (this.A02.y == 0.0f) goto L6;
        if (this.A02.y <= 0.0f) goto L11;
        return 1;
    L11:
        return -1;
    }

    private int A01(int r3, int r4) {
        int before = r3 - r4;
        if ((r3 * before) > 0) goto L6;
        return 0;
    L6:
        return before;
    }

    private final void A05(C1973j7 r6) {
        PointF r3 = A0V(A0D());
        if (r3 != null) goto L5;
    L8:
        r6.A03(A0D());
        A0F();
        return;
    L5:
        if (r3.x == 0.0f) goto L7;
    L10:
        A0J(r3);
        this.A02 = r3;
        this.A00 = (int) (r3.x * 10000.0f);
        this.A01 = (int) (r3.y * 10000.0f);
        int r4 = A0R(10000);
        int time = (int) (r4 * 1.2f);
        r6.A04((int) (this.A00 * 1.2f), (int) (this.A01 * 1.2f), time, this.A05);
        return;
    L7:
        if (r3.y != 0.0f) goto L10;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1975j9
    public final void A0G() {
        this.A01 = 0;
        this.A00 = 0;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1975j9
    public final void A0I(int r3, int r4, C1977jB r5, C1973j7 r6) {
        if (A0C() != 0) goto L6;
        A0F();
        return;
    L6:
        this.A00 = A01(this.A00, r3);
        this.A01 = A01(this.A01, r4);
        if (this.A00 == 0) goto L9;
        return;
    L9:
        if (this.A01 != 0) goto L13;
        A05(r6);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1975j9
    public void A0L(View r7, C1977jB r8, C1973j7 r9) {
        int r5 = A0U(r7, A0Q());
        int dx = A00();
        int r4 = A02(r7, dx);
        int dy = r5 * r5;
        int dx2 = r4 * r4;
        int time = A0S((int) Math.sqrt(dy + dx2));
        if (time <= 0) goto L6;
        int distance = -r5;
        int dy2 = -r4;
        r9.A04(distance, dy2, time, this.A04);
        return;
    }

    public float A0P(DisplayMetrics r3) {
        return 25.0f / r3.densityDpi;
    }

    public int A0Q() {
        if (this.A02 != null) goto L5;
    L6:
        return 0;
    L5:
        if (this.A02.x == 0.0f) goto L6;
        if (this.A02.x <= 0.0f) goto L11;
        return 1;
    L11:
        return -1;
    }

    public int A0R(int r4) {
        return (int) Math.ceil(Math.abs(r4) * this.A03);
    }

    public final int A0S(int r5) {
        return (int) Math.ceil(((double) A0R(r5)) / 0.3356d);
    }

    public final int A0T(int r4, int r5, int r6, int r7, int r8) {
        switch(r8) {
            case -1: goto L16;
            case 0: goto L7;
            case 1: goto L6;
            default: goto L4;
        };
    L7:
        int r9 = r6 - r4;
        if (r9 <= 0) goto L10;
        return r9;
    L10:
        int r10 = r7 - r5;
        if (r10 >= 0) goto L13;
        return r10;
    L13:
        return 0;
    L4:
        throw new IllegalArgumentException(A03(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 93, 122));
    L6:
        return r7 - r5;
    L16:
        return r6 - r4;
    }

    public PointF A0V(int r5) {
        Object r3 = A0E();
        if ((r3 instanceof InterfaceC1974j8) == true) goto L5;
        Log.w(A03(0, 20, 70), A03(20, 93, 111) + InterfaceC1974j8.class.getCanonicalName());
        return null;
    L5:
        return ((InterfaceC1974j8) r3).A5f(r5);
    }
}
