package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C06785w extends D7 {
    public static byte[] A03;
    public static final C2500rm A04 = null;
    public static final D6 A05 = null;
    public C6L A00;
    public final int A01;
    public final D5 A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 23);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{80, 82, 69, 88, 71, 88, 69, 72, 112, 65, 88, 37, 32, 6, 33, 44, 37, 50, 45, 43, 54, 95, 90, 125, 95, 93, 86, 91, 115, 95, 80, 95, 89, 91, 76, 47, 42, 13, 33, 32, 58, 43, 54, 58, 25, 60, 47, 62, 62, 43, 60, 59, 62, 30, 59, 46, 59, 24, 47, 52, 62, 54, 63, 82, 87, 118, 69, 86, 93, 71, 126, 82, 93, 82, 84, 86, 65, 78, 66, 67, 75, 68, 74, 16, 18, 3, 39, 24, 5, 3, 5, 22, 30, 3, 52, 24, 27, 24, 5, 62, 25, 17, 24, 95, 89, 89, 89, 94, 101, 96, 122, 125, 108, 103, 108, 123, 57, 21, 48, 22, 49, 60, 53, 34, 61, 59, 38, 118, 90, 127, 88, 122, 120, 115, 126, 86, 122, 117, 122, 124, 126, 105, 74, 102, 67, 100, 72, 73, 83, 66, 95, 83, 112, 85, 70, 87, 87, 66, 85, 83, 127, 90, 122, 95, 74, 95, 124, 75, 80, 90, 82, 91, 21, 57, 28, 61, 14, 29, 22, 12, 53, 25, 22, 25, 31, 29, 10, 6, 45, 30, 5, 5, 14, 7, 39, 4, 12, 12, 2, 5, 12, 35, 10, 5, 15, 7, 14, 25, 77, 108, 73, 83, 84, 69, 78, 69, 82, 104, 81, 106, 106, 105, 103, 100, 119};
    }

    static {
        A01();
        A04 = new C2500rm(null);
        A05 = new D6();
    }

    public C06785w(C0952Hc r4, InterfaceC2517s3 r5, InterfaceC2226nG r6, AbstractC1043Ks r7, C2088kz r8, InterfaceC2461r9 r9) {
        C1g.A09(r4, A00(35, 16, 89));
        C1g.A09(r5, A00(11, 10, 83));
        C1g.A09(r6, A00(63, 14, 36));
        C1g.A09(r7, A00(51, 12, 77));
        C1g.A09(r8, A00(21, 14, 41));
        C1g.A09(r9, A00(108, 8, 30));
        super(r4, r5, r6, r7, r8, r9);
        if (r7.A32().A0T() == false) goto L7;
        int r3 = r7.A32().A0I().A03();
    L5:
        this.A01 = r3;
        this.A02 = new D5(this);
        return;
    L7:
        r3 = r7.A32().A0I().A04();
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.D7
    public final void A0p() {
        C6L r3 = this.A00;
        if (r3 == null) goto L6;
        r3.A1x();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.D7
    public final void A0q() {
        C6L r3 = this.A00;
        if (r3 == null) goto L6;
        r3.A1m();
    L6:
        if (this.A01 > 0) goto L9;
        this.A09.setToolbarActionMode(0);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.D7
    public final void A0s(C2000jY r21) {
        C1g.A09(r21, A00(0, 11, 38));
        r21.A0B(this.A02);
        C0952Hc r5 = this.A05;
        C1g.A08(r5, A00(142, 17, 48));
        InterfaceC2517s3 r6 = this.A0B;
        C1g.A08(r6, A00(116, 11, 67));
        InterfaceC2226nG r8 = this.A06;
        C1g.A08(r8, A00(TsExtractor.TS_STREAM_TYPE_AC4, 15, 111));
        AbstractC1043Ks r9 = this.A03;
        C1g.A08(r9, A00(WebmConstants.MkvEbmlElement.CHANNELS, 13, 41));
        InterfaceC2461r9 r10 = this.A0A;
        C1g.A08(r10, A00(Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 9, 55));
        AbstractC2454r2 r11 = this.A09;
        C1g.A08(r11, A00(Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 8, 18));
        C2234nO r12 = this.A07;
        C1g.A08(r12, A00(WebmConstants.MkvEbmlElement.CUE_POINT, 21, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        C2088kz r13 = this.A04;
        C1g.A08(r13, A00(127, 15, 12));
        this.A00 = new C6L(r5, r6, 0, r8, r9, r10, r11, r12, r13, false, false, A05, this.A01, 1, false);
        C1746fN r7 = this.A03.A31().A01();
        C1g.A08(r7, A00(83, 25, 96));
        AbstractC2428qc.A0O(this, r7.A08(false));
        addView(this.A00, D7.A0H);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -2);
        r3.setMargins(0, AbstractC2386pv.A0u, 0, 0);
        addView(this.A09, r3);
        setUpFullscreenMode(true);
    }

    @Override // com.facebook.ads.redexgen.X.D7
    public final boolean A0t() {
        C6L r3 = this.A00;
        if (r3 != null) goto L5;
    L10:
        boolean r4 = false;
    L7:
        if (r4 == false) goto L11;
        this.A05.A0F().ABl();
        this.A0A.A5C(this.A0B.A7L());
        return false;
    L11:
        return true;
    L5:
        if (r3.A1y() == true) goto L10;
        r4 = true;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.D7
    public final boolean A0u() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AGG(boolean r3) {
        C6L r4 = this.A00;
        if (r4 == null) goto L6;
        r4.A1o(r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AGq(boolean r3) {
        C6L r4 = this.A00;
        if (r4 == null) goto L6;
        r4.A1p(r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.D7, android.view.View
    public final void onConfigurationChanged(Configuration r4) {
        C1g.A09(r4, A00(77, 6, 58));
        super.onConfigurationChanged(r4);
        C6L r3 = this.A00;
        if (r3 == null) goto L6;
        r3.onConfigurationChanged(r4);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.D7, com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void onDestroy() {
        C6L r3 = this.A00;
        if (r3 == null) goto L5;
        r3.A1g();
    L5:
        super.onDestroy();
    }
}
