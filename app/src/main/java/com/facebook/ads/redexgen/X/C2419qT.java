package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2419qT {
    public static byte[] A0I;
    public static String[] A0J;
    public static final String A0K = null;
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public View A0F;
    public View A0G;
    public boolean A0H;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0I, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 45);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        byte[] r3 = {-48, -60, -124, 120, -69, -60, -63, -69, -61, -65, -51, -71, -54, -68, -84, -63, -59, -67, -110, 120, -8, -5, -25, 6, 10, 0, 11, 0, 6, 5, -17, -16, -13, -33, -2, 2, -8, 3, -8, -2, -3, -24, -79, -70, -73, -79, -71, -110, -77, -70, -81, -57, -94, -73, -69, -77, 5, 14, 11, 5, 13, -6, -4, 5, 2, -4, 4, -14, -88, -79, -82, -88, -80, -86, -87, -101, -82, -86, -68, -103, -90, -84, -69, -60, -70, -86, -65, -61, -69, -16, -7, -17, -29, -94, -85, -95, -106, -97, -88, -85, -100, -98, -91, -94, -90, -92, -91, -79, 10, 20, -28, 13, 10, 4, 12, -24, 22, 2, 19, 5, -26, 15, 2, 3, 13, 6, 5, -37, -63, -20, -37, -34, -29, -17, -19, -46, 20, 3, 6, 11, 23, 21, -5, -53, -66, -68, -56, -53, -67, -62, -57, -64, 121, -62, -58, -55, -53, -66, -52, -52, -62, -56, -57, -109, 121, -59, -58, -77, -60, -58, -90, -69, -65, -73, -52, -51, -70, -53, -51, -79, 7, 8, -11, 6, 8, -19, 4, -10, -15, 1, -11};
        if (A0J[6].length() == 24) goto L7;
        A0J[5] = "KWAi";
        A0I = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0J = new String[]{"UAfRYX1IJYK1F4gMurnkVir00q2Lzr", "W9rWnfjKrefpB8hDj8decpkzvyqzW", "KuE77vVQtzCska5bvEw0ie6MMkaH2LqI", "aCUXypAv16RVdaAbRrmoDPgF0pJQTLdN", "UhONC0e0tLrj", "Xpoa", "YCNHKjVOQFwEe4MjzAzWrTTEWfFYaS", "tXFOakpgFhvHBQhEUyJ4FZAKQx0U"};
        A02();
        A0K = C2419qT.class.getSimpleName();
    }

    public C2419qT() {
        this.A04 = -1;
        this.A05 = -1;
        this.A06 = -1;
        this.A03 = -1;
        this.A0C = -1;
        this.A09 = -1;
        this.A0E = -1;
        this.A0D = -1;
        this.A0A = -1;
        this.A0B = -1;
        this.A07 = -1;
        this.A08 = -1;
        this.A00 = -1.0f;
        this.A02 = -1.0f;
        this.A01 = -1.0f;
    }

    private EnumC2394q3 A00() {
        if (this.A0G == null) goto L7;
        if (this.A0F == null) goto L7;
        if (this.A0G != this.A0F) goto L11;
        Object r3 = this.A0G.getTag(EnumC2394q3.A02);
        if (r3 != null) goto L17;
        return EnumC2394q3.A0H;
    L17:
        if ((r3 instanceof EnumC2394q3) == true) goto L21;
        return EnumC2394q3.A0J;
    L21:
        return (EnumC2394q3) r3;
    L11:
        return EnumC2394q3.A0G;
    L7:
        return EnumC2394q3.A0I;
    }

    public final long A03() {
        if (A07() == false) goto L7;
        return System.currentTimeMillis() - this.A0C;
    L7:
        if (A0J[6].length() == 24) goto L11;
        A0J[5] = "dmN9";
        return -1;
    L11:
        throw new RuntimeException();
    }

    public final Map<String, String> A04() {
        if (this.A0H == true) goto L6;
        return null;
    L6:
        String r5 = String.valueOf((this.A02 * this.A01) / 2.0f);
        if (this.A0C > 0) goto L9;
    L13:
        long r3 = -1;
    L11:
        HashMap r4 = new HashMap();
        String r7 = String.valueOf(this.A04);
        String radius = A01(20, 11, 106);
        r4.put(radius, r7);
        String r8 = String.valueOf(this.A05);
        String radius2 = A01(31, 11, 98);
        r4.put(radius2, r8);
        String r9 = String.valueOf(this.A06);
        String radius3 = A01(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 5, 96);
        r4.put(radius3, r9);
        String r10 = String.valueOf(this.A03);
        String radius4 = A01(102, 6, 16);
        r4.put(radius4, r10);
        String r6 = A01(42, 14, 33);
        String radius5 = String.valueOf(r3);
        r4.put(r6, radius5);
        String r11 = String.valueOf(this.A0E);
        String radius6 = A01(WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL, 9, 37);
        r4.put(radius6, r11);
        String r12 = String.valueOf(this.A0D);
        String radius7 = A01(82, 7, 41);
        r4.put(radius7, r12);
        String r13 = String.valueOf(this.A0A);
        String radius8 = A01(WebmConstants.MkvEbmlElement.TRACK_ENTRY, 6, 44);
        r4.put(radius8, r13);
        String r14 = String.valueOf(this.A0B);
        String radius9 = A01(180, 6, 103);
        r4.put(radius9, r14);
        String r15 = String.valueOf(this.A07);
        String radius10 = A01(56, 6, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        r4.put(radius10, r15);
        String r16 = String.valueOf(this.A08);
        String radius11 = A01(62, 6, 108);
        r4.put(radius11, r16);
        String r17 = String.valueOf(this.A07);
        String radius12 = A01(89, 4, 94);
        r4.put(radius12, r17);
        String r18 = String.valueOf(this.A08);
        String radius13 = A01(93, 4, 16);
        r4.put(radius13, r18);
        String r19 = String.valueOf(this.A00);
        String radius14 = A01(97, 5, 12);
        r4.put(radius14, r19);
        String radius15 = A01(129, 7, 77);
        r4.put(radius15, r5);
        String radius16 = A01(136, 7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        r4.put(radius16, r5);
        String r20 = String.valueOf(A00().A06());
        String radius17 = A01(68, 14, 24);
        r4.put(radius17, r20);
        return r4;
    L9:
        if (this.A0D <= this.A0C) goto L13;
        r3 = this.A0D - this.A0C;
        goto L11
    }

    public final void A05() {
        this.A0C = System.currentTimeMillis();
        if (BuildConfigApi.isDebug() == false) goto L6;
        String r3 = A01(143, 22, 44) + this.A0C;
        return;
    }

    public final void A06(C0952Hc r8, MotionEvent r9, View r10, View r11) {
        if (r10 != null) goto L5;
        r8.A0F().AM6();
        return;
    L5:
        boolean r4 = this.A0H;
        if (A0J[5].length() != 4) goto L8;
        A0J[4] = "drnDCnvAjgSKiECIW4dLYcZdZ";
        if (r4 == true) goto L20;
        this.A0H = true;
        InputDevice touchDevice = r9.getDevice();
        if (touchDevice == null) goto L18;
        InputDevice.MotionRange r3 = touchDevice.getMotionRange(0);
        InputDevice.MotionRange r5 = touchDevice.getMotionRange(1);
        if (r3 == null) goto L18;
        if (r5 == null) goto L18;
        this.A01 = Math.min(r3.getRange(), r5.getRange());
    L18:
        if (this.A01 > 0.0f) goto L20;
        this.A01 = Math.min(r10.getMeasuredWidth(), r10.getMeasuredHeight());
    L20:
        int[] r6 = new int[2];
        r10.getLocationInWindow(r6);
        int[] r7 = new int[2];
        r11.getLocationInWindow(r7);
        switch(r9.getAction()) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L24;
            default: goto L22;
        };
    L22:
        return;
    L23:
        this.A00 -= this.A00 / this.A09;
        this.A00 += r9.getPressure() / this.A09;
        this.A02 -= this.A02 / this.A09;
        this.A02 += r9.getSize() / this.A09;
        this.A09++;
        return;
    L24:
        this.A0D = System.currentTimeMillis();
        this.A07 = (int) (((((int) (r9.getX() + 0.5f)) + r7[0]) - r6[0]) / AbstractC2388px.A02);
        int touchEndYInPx = (((int) (r9.getY() + 0.5f)) + r7[1]) - r6[1];
        this.A08 = (int) (touchEndYInPx / AbstractC2388px.A02);
        this.A0F = r11;
        return;
    L25:
        this.A04 = (int) (r6[0] / AbstractC2388px.A02);
        this.A05 = (int) (r6[1] / AbstractC2388px.A02);
        this.A06 = (int) (r10.getWidth() / AbstractC2388px.A02);
        this.A03 = (int) (r10.getHeight() / AbstractC2388px.A02);
        this.A09 = 1;
        this.A0E = System.currentTimeMillis();
        this.A0A = (int) (((((int) (r9.getX() + 0.5f)) + r7[0]) - r6[0]) / AbstractC2388px.A02);
        int touchStartYInPx = (((int) (r9.getY() + 0.5f)) + r7[1]) - r6[1];
        this.A0B = (int) (touchStartYInPx / AbstractC2388px.A02);
        this.A00 = r9.getPressure();
        this.A02 = r9.getSize();
        this.A0G = r11;
        return;
    L8:
        throw new RuntimeException();
    }

    public final boolean A07() {
        if (this.A0C == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A08() {
        return this.A0H;
    }

    public final boolean A09(Context r9) {
        int r7 = C2205mv.A05(r9);
        long r3 = A03();
        if (r7 >= 0) goto L5;
    L11:
        boolean r6 = false;
    L8:
        if (BuildConfigApi.isDebug() == false) goto L10;
        String r4 = A01(108, 21, 116) + r6 + A01(2, 18, 43) + r7 + A01(0, 2, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) + r3;
    L10:
        return r6;
    L5:
        if (r3 >= r7) goto L11;
        r6 = true;
        goto L8
    }
}
