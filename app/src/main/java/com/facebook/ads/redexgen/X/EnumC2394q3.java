package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.mediarouter.media.MediaRouter;
import com.facebook.ads.NativeAdBase;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2394q3 extends Enum<EnumC2394q3> {
    public static int A02;
    public static byte[] A03;
    public static final /* synthetic */ EnumC2394q3[] A04 = null;
    public static final EnumC2394q3 A05 = null;
    public static final EnumC2394q3 A06 = null;
    public static final EnumC2394q3 A07 = null;
    public static final EnumC2394q3 A08 = null;
    public static final EnumC2394q3 A09 = null;
    public static final EnumC2394q3 A0A = null;
    public static final EnumC2394q3 A0B = null;
    public static final EnumC2394q3 A0C = null;
    public static final EnumC2394q3 A0D = null;
    public static final EnumC2394q3 A0E = null;
    public static final EnumC2394q3 A0F = null;
    public static final EnumC2394q3 A0G = null;
    public static final EnumC2394q3 A0H = null;
    public static final EnumC2394q3 A0I = null;
    public static final EnumC2394q3 A0J = null;
    public final int A00;

    @Nullable
    public final NativeAdBase.NativeComponentTag A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 61);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{-9, -4, 2, -13, 0, -4, -17, -6, 13, -17, -14, 13, -16, -3, -14, 7, -81, -76, -70, -85, -72, -76, -89, -78, -59, -89, -86, -59, -87, -89, -78, -78, -59, -70, -75, -59, -89, -87, -70, -81, -75, -76, -116, -111, -105, -120, -107, -111, -124, -113, -94, -124, -121, -94, -122, -117, -110, -116, -122, -120, -106, -94, -116, -122, -110, -111, -56, -51, -45, -60, -47, -51, -64, -53, -34, -64, -61, -34, -62, -50, -43, -60, -47, -34, -56, -52, -64, -58, -60, -53, -48, -42, -57, -44, -48, -61, -50, -31, -61, -58, -31, -53, -59, -47, -48, -58, -53, -47, -62, -49, -53, -66, -55, -36, -66, -63, -36, -54, -62, -63, -58, -66, -105, -100, -94, -109, -96, -100, -113, -102, -83, -113, -110, -83, -99, -98, -94, -105, -99, -100, -95, -83, -92, -105, -109, -91, -28, -23, -17, -32, -19, -23, -36, -25, -6, -36, -33, -6, -18, -22, -34, -28, -36, -25, -6, -34, -22, -23, -17, -32, -13, -17, -60, -55, -49, -64, -51, -55, -68, -57, -38, -68, -65, -38, -50, -48, -67, -49, -60, -49, -57, -64, -8, -3, 3, -12, 1, -3, -16, -5, 14, -16, -13, 14, 3, -8, 3, -5, -12, -96, -91, -85, -100, -87, -91, -104, -93, -74, -104, -89, -96, -74, -85, -90, -90, -74, -93, -90, -82, -22, -17, -11, -26, -13, -17, -30, -19, 0, -17, -16, 0, -28, -19, -22, -28, -20, -70, -65, -59, -74, -61, -65, -78, -67, -48, -65, -64, -48, -59, -78, -72, -5, 0, 6, -9, 4, 0, -13, -2, 17, 0, 7, -2, -2, 17, 8, -5, -9, 9, -48, -43, -37, -52, -39, -43, -56, -45, -26, -34, -39, -42, -43, -50, -26, -37, -56, -50, -26, -54, -45, -56, -38, -38};
    }

    static {
        A02();
        A0H = new EnumC2394q3(A01(246, 15, 52), 0, 0);
        A0G = new EnumC2394q3(A01(229, 17, 100), 1, 1);
        A0F = new EnumC2394q3(A01(Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 20, 26), 2, 2);
        A0J = new EnumC2394q3(A01(279, 24, 74), 3, 3);
        A0I = new EnumC2394q3(A01(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 18, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), 4, 4);
        NativeAdBase.NativeComponentTag r3 = NativeAdBase.NativeComponentTag.AD_ICON;
        A09 = new EnumC2394q3(A01(89, 16, 69), 5, 5, r3);
        NativeAdBase.NativeComponentTag r4 = NativeAdBase.NativeComponentTag.AD_TITLE;
        A0E = new EnumC2394q3(A01(192, 17, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), 6, 6, r4);
        NativeAdBase.NativeComponentTag r5 = NativeAdBase.NativeComponentTag.AD_COVER_IMAGE;
        A08 = new EnumC2394q3(A01(66, 23, 66), 7, 7, r5);
        NativeAdBase.NativeComponentTag r6 = NativeAdBase.NativeComponentTag.AD_SUBTITLE;
        A0D = new EnumC2394q3(A01(TsExtractor.TS_STREAM_TYPE_AC4, 20, 62), 8, 8, r6);
        NativeAdBase.NativeComponentTag r7 = NativeAdBase.NativeComponentTag.AD_BODY;
        A05 = new EnumC2394q3(A01(0, 16, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), 9, 9, r7);
        NativeAdBase.NativeComponentTag r8 = NativeAdBase.NativeComponentTag.AD_CALL_TO_ACTION;
        A06 = new EnumC2394q3(A01(16, 26, 41), 10, 10, r8);
        NativeAdBase.NativeComponentTag r9 = NativeAdBase.NativeComponentTag.AD_SOCIAL_CONTEXT;
        A0C = new EnumC2394q3(A01(146, 26, 94), 11, 11, r9);
        NativeAdBase.NativeComponentTag r10 = NativeAdBase.NativeComponentTag.AD_CHOICES_ICON;
        A07 = new EnumC2394q3(A01(42, 24, 6), 12, 12, r10);
        NativeAdBase.NativeComponentTag r11 = NativeAdBase.NativeComponentTag.AD_MEDIA;
        A0A = new EnumC2394q3(A01(105, 17, 64), 13, 13, r11);
        NativeAdBase.NativeComponentTag r12 = NativeAdBase.NativeComponentTag.AD_OPTIONS_VIEW;
        A0B = new EnumC2394q3(A01(122, 24, 17), 14, 12, r12);
        A04 = A05();
        A02 = -1593835521;
    }

    public EnumC2394q3(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
        this.A01 = null;
    }

    public EnumC2394q3(String r3, int r4, int r5, NativeAdBase.NativeComponentTag r6) {
        super(r3, r4);
        this.A00 = r5;
        this.A01 = r6;
    }

    @Nullable
    public static EnumC2394q3 A00(NativeAdBase.NativeComponentTag r5) {
        EnumC2394q3[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        EnumC2394q3 r7 = r4[r6];
        if (r7.A01 == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    public static void A03(@Nullable View r3, NativeAdBase.NativeComponentTag r4) {
        EnumC2394q3 internalTag = A00(r4);
        if (r3 == null) goto L7;
        if (internalTag == null) goto L8;
        r3.setTag(A02, r4);
        return;
    L8:
        return;
    }

    public static void A04(@Nullable View r3, @Nullable EnumC2394q3 r4) {
        if (r3 == null) goto L6;
        if (r4 == null) goto L7;
        r3.setTag(A02, r4);
        return;
    L7:
        return;
    }

    public static /* synthetic */ EnumC2394q3[] A05() {
        return new EnumC2394q3[]{A0H, A0G, A0F, A0J, A0I, A09, A0E, A08, A0D, A05, A06, A0C, A07, A0A, A0B};
    }

    public final int A06() {
        return this.A00;
    }

    public static EnumC2394q3 valueOf(String r3) {
        return (EnumC2394q3) Enum.valueOf(EnumC2394q3.class, r3);
    }

    public static EnumC2394q3[] values() {
        return (EnumC2394q3[]) A04.clone();
    }
}
