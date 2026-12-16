package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.media3.muxer.MuxerUtil;
import androidx.mediarouter.media.MediaRouter;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.by, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1537by {
    public static byte[] A0A;
    public static String[] A0B;
    public final float A00;
    public final int A01;
    public final int A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 22);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A0A = new byte[]{-122, -88, -125, 95, -106, -79, -71, -68, -75, -76, 112, -60, -65, 112, -64, -79, -62, -61, -75, 112, -78, -65, -65, -68, -75, -79, -66, 112, -58, -79, -68, -59, -75, -118, 112, 119, -87, -60, -52, -49, -56, -57, -125, -41, -46, -125, -45, -60, -43, -42, -56, -125, -58, -46, -49, -46, -43, -125, -56, -37, -45, -43, -56, -42, -42, -52, -46, -47, -99, -125, -118, -53, -26, -18, -15, -22, -23, -91, -7, -12, -91, -11, -26, -9, -8, -22, -91, -21, -12, -13, -7, -91, -8, -18, -1, -22, -65, -91, -84, -75, -45, -38, -37, -34, -43, -38, -45, -116, -31, -38, -41, -38, -37, -29, -38, -116, -82, -37, -34, -48, -47, -34, -65, -32, -27, -40, -47, -90, -116, -44, -14, -7, -6, -3, -12, -7, -14, -85, 0, -7, -10, -7, -6, 2, -7, -85, -20, -9, -12, -14, -7, -8, -16, -7, -1, -59, -85, -113, -89, -91, -84, -84, -91, -86, -93, 92, -87, -99, -88, -94, -85, -82, -87, -95, -96, 92, 99, -113, -80, -75, -88, -95, 118, 99, 92, -88, -91, -86, -95, 92, 100, -95, -76, -84, -95, -97, -80, -95, -96, 92, 97, -81, 92, -78, -99, -88, -79, -95, -81, 104, 92, -94, -85, -79, -86, -96, 92, 97, -81, 101, 118, 92, 99, 97, -81, 99, -90, -66, -68, -61, -61, -68, -63, -70, 115, -64, -76, -65, -71, -62, -59, -64, -72, -73, 115, 122, -90, -57, -52, -65, -72, -115, 122, 115, -65, -68, -63, -72, -115, 115, 122, -112, -80, -98, -112, -79, -74, -87, -94, -128, -95, -90, -103, -110, 103};
    }

    static {
        A0B = new String[]{"rFPevkwTuZ0W6hNnnJOVKiBDeaH9oyQa", "1lLJC7xzDA", "pYm2FnuT90skV59", "8Jipc19VElkOYP4Jv1R1tbykTtjf9wfV", "AAI36Et5hktrHm6zGrKJcbfPeZXIVfDt", "2NFnsj8BUU3DYCZ5nnWhiq", "6oEMeAUdfm4SSZpj8CBvNYZOVOOgIiwL", "9UGUqZP3TW"};
        A07();
    }

    public C1537by(String r3, int r4, Integer r5, Integer r6, float r7, boolean r8, boolean r9, boolean r10, boolean r11, int r12) {
        this.A05 = r3;
        this.A01 = r4;
        this.A04 = r5;
        this.A03 = r6;
        this.A00 = r7;
        this.A06 = r8;
        this.A07 = r9;
        this.A09 = r10;
        this.A08 = r11;
        this.A02 = r12;
    }

    public static float A00(String r5) {
        return Float.parseFloat(r5);
    L4:
        e = move-exception;
        MV.A0A(A06(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 8, 39), A06(71, 28, 111) + r5 + A06(2, 1, 70), e);
        return -3.4028235E38f;
    }

    public static int A01(String r4) {
        int r3 = Integer.parseInt(r4.trim());     // Catch: NumberFormatException -> L7
        if (A08(r3) == false) goto L5;
        return r3;
    L5:
        MV.A07(A06(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 8, 39), A06(129, 28, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) + r4);
        return -1;
    }

    public static int A02(String r4) {
        int r3 = Integer.parseInt(r4.trim());     // Catch: NumberFormatException -> L7
        if (A09(r3) == false) goto L5;
        return r3;
    L5:
        MV.A07(A06(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 8, 39), A06(99, 30, 86) + r4);
        return -1;
    }

    public static /* synthetic */ int A03(String r3) {
        return A01(r3);
    }

    public static C1537by A04(String r20, C1533bu r21) {
        String r3 = A06(269, 6, 23);
        AbstractC1062Ln.A07(r20.startsWith(r3));
        String[] r4 = TextUtils.split(r20.substring(r3.length()), A06(3, 1, 29));
        int r7 = r4.length;
        int r6 = r21.A05;
        String r5 = A06(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 8, 39);
        if (r7 == r6) goto L60;
        Integer r8 = Integer.valueOf(r21.A05);
        Integer r9 = Integer.valueOf(r4.length);
        String[] r10 = A0B;
        if (r10[0].charAt(21) == r10[4].charAt(21)) goto L9;
        String[] r11 = A0B;
        r11[0] = "VidcKNq39x86Bjo0oiNCcmxKxZFHFTKu";
        r11[4] = "FWpgL70kHanP5rDXgWfpR1R1Bb15FL2y";
        MV.A07(r5, N1.A0n(A06(157, 69, 38), new Object[]{r8, r9, r20}));
        return null;
    L9:
        throw new RuntimeException();
    L60:
        String r12 = r4[r21.A06].trim();     // Catch: RuntimeException -> L57
        if (r21.A00 == (-1)) goto L30;
        int r13 = A01(r4[r21.A00].trim());     // Catch: RuntimeException -> L57
    L14:
        if (r21.A08 == (-1)) goto L29;
        Integer r14 = A05(r4[r21.A08].trim());     // Catch: RuntimeException -> L57
    L17:
        if (r21.A07 == (-1)) goto L28;
        Integer r15 = A05(r4[r21.A07].trim());     // Catch: RuntimeException -> L57
    L20:
        if (r21.A03 == (-1)) goto L27;
        float r16 = A00(r4[r21.A03].trim());     // Catch: RuntimeException -> L57
    L23:
        if (r21.A01 != (-1)) goto L25;
    L32:
        boolean r17 = false;
    L34:
        if (r21.A04 != (-1)) goto L36;
    L38:
        boolean r18 = false;
    L40:
        if (r21.A0A != (-1)) goto L42;
    L44:
        boolean r19 = false;
    L46:
        if (r21.A09 != (-1)) goto L48;
    L50:
        boolean r22 = false;
    L52:
        if (r21.A02 == (-1)) goto L55;
        int r23 = A02(r4[r21.A02].trim());     // Catch: RuntimeException -> L57
    L54:
        return new C1537by(r12, r13, r14, r15, r16, r17, r18, r19, r22, r23);
    L55:
        r23 = -1;
        goto L54
    L48:
        if (A0A(r4[r21.A09].trim()) == false) goto L50;
        r22 = true;
        goto L52
    L42:
        if (A0A(r4[r21.A0A].trim()) == false) goto L44;
        r19 = true;
        goto L46
    L36:
        if (A0A(r4[r21.A04].trim()) == false) goto L38;
        r18 = true;
        goto L40
    L25:
        if (A0A(r4[r21.A01].trim()) == false) goto L32;
        r17 = true;
        goto L34
    L27:
        r16 = -3.4028235E38f;
        goto L23
    L28:
        r15 = null;
        goto L20
    L29:
        r14 = null;
        goto L17
    L30:
        r13 = -1;
    L57:
        e = move-exception;
        MV.A0A(r5, A06(Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 35, 61) + r20 + A06(2, 1, 70), e);
        return null;
    }

    public static Integer A05(String r9) {
    L13:
        e = move-exception;
        MV.A0A(A06(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 8, 39), A06(36, 35, 77) + r9 + A06(2, 1, 70), e);
        return null;
    L3:
        if (r9.startsWith(A06(0, 2, 74)) == false) goto L5;
        long r6 = Long.parseLong(r9.substring(2), 16);     // Catch: IllegalArgumentException -> L13
    L7:
        if (r6 > MuxerUtil.UNSIGNED_INT_MAX_VALUE) goto L9;
        boolean r3 = true;
    L10:
        AbstractC1062Ln.A07(r3);     // Catch: IllegalArgumentException -> L13
        int r4 = AnonymousClass18.A02(((r6 >> 24) & 255) ^ 255);
        int r5 = AnonymousClass18.A02((r6 >> 16) & 255);
        int b3 = AnonymousClass18.A02((r6 >> 8) & 255);
        int a3 = AnonymousClass18.A02(r6 & 255);
        return Integer.valueOf(Color.argb(r4, a3, b3, r5));
    L9:
        r3 = false;
        goto L10
    L5:
        r6 = Long.parseLong(r9);     // Catch: IllegalArgumentException -> L13
        goto L7
    }

    public static boolean A08(int r3) {
        switch(r3) {
            case 1: goto L5;
            case 2: goto L5;
            case 3: goto L5;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        return true;
    }

    public static boolean A09(int r3) {
        switch(r3) {
            case 1: goto L5;
            case 2: goto L3;
            case 3: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        return true;
    }

    public static boolean A0A(String r6) {
        int value = Integer.parseInt(r6);     // Catch: NumberFormatException -> L9
        if (value != 1) goto L6;
    L7:
        return true;
    L6:
        if (value == (-1)) goto L7;
        return false;
    L9:
        e = move-exception;
        MV.A0A(A06(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 8, 39), A06(4, 32, 58) + r6 + A06(2, 1, 70), e);
        return false;
    }
}
