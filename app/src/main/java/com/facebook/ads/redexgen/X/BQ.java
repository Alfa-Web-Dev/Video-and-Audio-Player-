package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.ads.internal.util.common.Stateful<android.os.Bundle>] */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class BQ {
    public static byte[] A0L;
    public static String[] A0M;
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC1680eI A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final JS A0C;
    public final C0952Hc A0D;
    public final InterfaceC2226nG A0E;
    public final InterfaceC1684eM A0F;
    public final InterfaceC1660dy A0G;
    public final C1659dx A0H;
    public final Object A0I;
    public final String A0J;
    public final Map<String, String> A0K;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 34 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public BQ(C0952Hc r12, InterfaceC2226nG r13, InterfaceC1684eM r14, String r15, boolean r16, int r17, int r18, boolean r19, Bundle r20, Map<String, String> r21, InterfaceC1660dy r22) {
        this.A0I = new Object();
        this.A02 = 0;
        this.A01 = 0;
        this.A05 = false;
        this.A0B = false;
        this.A07 = false;
        this.A06 = false;
        this.A09 = false;
        this.A0A = false;
        this.A00 = 0;
        this.A04 = null;
        this.A0D = r12;
        this.A0E = r13;
        this.A0F = r14;
        this.A0J = r15;
        this.A0K = r21;
        this.A08 = r16;
        this.A07 = r19;
        this.A0G = r22;
        ArrayList r3 = new ArrayList();
        r3.add(new BS(this, 0.5d, -1.0d, 2.0d, true));
        r3.add(new BR(this, 1.0E-7d, -1.0d, 0.001d, false));
        if (r20 == null) goto L7;
        this.A0C = new JS(r3, r20.getBundle(A0H(6, 16, 29)), this.A0G);
        this.A02 = r20.getInt(A0H(97, 18, 63));
        this.A01 = r20.getInt(A0H(79, 18, 116));
        this.A06 = r20.getBoolean(A0H(146, 10, 26), false);
        this.A0A = r20.getBoolean(A0H(WebmConstants.MkvEbmlElement.PREV_SIZE, 20, 95), false);
        this.A09 = r20.getBoolean(A0H(156, 15, 100), false);
    L5:
        this.A05 = C2205mv.A2Y(this.A0D);
        this.A0B = C2205mv.A2c(this.A0D);
        this.A0H = new C1659dx(new Handler(), this);
        return;
    L7:
        this.A02 = r17;
        this.A01 = r18;
        this.A0C = new JS(r3, this.A0G);
        goto L5
    }

    public static String A0H(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0L, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 48);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0O() {
        A0L = new byte[]{11, 13, 30, 19, 25, 24, -82, -79, -98, -62, -82, -71, -74, -63, -58, -102, -82, -69, -82, -76, -78, -65, -18, 1, -10, -6, -14, -20, -6, 0, -98, -81, -92, -88, -96, -64, -63, -56, -69, -67, -48, -59, -55, -63, -69, -55, -49, -106, -105, -98, -111, -88, -90, -101, -97, -105, -111, -97, -91, -29, -12, -29, -20, -14, -35, -25, -20, -30, -29, -10, -31, -12, -21, -20, -24, -35, -11, -31, -18, 16, 5, 23, 24, -26, 19, 25, 18, 8, 5, 22, 29, -8, 13, 17, 9, -15, -9, -37, -48, -30, -29, -65, -31, -34, -42, -31, -44, -30, -30, -61, -40, -36, -44, -68, -62, -48, -58, -60, -41, -62, -48, -42, 23, 13, 32, 30, 9, 23, 29, 13, 5, 27, 23, -91, -89, -102, -91, 31, 35, -22, -18, -29, -25, -33, 13, 20, -67, -66, -85, -66, -81, -87, -82, -71, -72, -81, 7, 8, -11, 8, -7, -13, 1, 6, -9, -13, -6, -3, 6, -7, -8, 2, 3, -16, 3, -12, -18, 5, -8, -12, 6, -16, -15, -5, -12, -18, -11, -8, 1, -12, -13, -66, -77, -73, -81, 0, -10, -21, -9, -19, -18, 5, -5, -4, -16, 7, -74, -80, -88, -22, -28, -21, -1, -3, -14, -10, -18, -24, -10, -4, -26, -25, -49, -30, -29, -34, -13, -12, -34, -30, -29, -39, -74, -73, -83, -95, -72, -83, -97, -92, -102, -91, -83};
    }

    static {
        A0M = new String[]{"nkjKj1MvUJoP2SJPYcgbaBjYPy4EsWOF", "UEaFlSlVJfgDxU2HAGuUlGjRHCZL3UC5", "HKOtxcgqDUvcB7Zt0rEFxuoEqCvYEtNO", "rowCAjgGiKT2zEBSq3xmGSL0Kf3UrlyG", "EJAz0i2eNdRPLBpGYGjYpv17GQTuD6uU", "hVbT72qq2pp8XHiEw", "RwROuq5e2nKVw7hJaeybV0hHAIDx5UQQ", "neuOh54FNoDLqHEFUxNtW4G7fWRiy4GW"};
        A0O();
    }

    private final float A0F() {
        return AbstractC2424qY.A00(this.A0D) * this.A0F.getVolume();
    }

    public static /* synthetic */ C0952Hc A0G(BQ r3) {
        return r3.A0D;
    }

    public static /* synthetic */ String A0I(BQ r3) {
        return r3.A0J;
    }

    private Map<String, String> A0J(EnumC1677eF r3) {
        int r4 = this.A0F.getCurrentPositionInMillis();
        int r5 = this.A00 + 1;
        this.A00 = r5;
        return A0K(r3, r4, r5);
    }

    private Map<String, String> A0K(EnumC1677eF r6, int r7, int r8) {
        HashMap r4 = new HashMap();
        if (this.A0F.getVideoStartReason() != EnumC1658dw.A03) goto L7;
        boolean r3 = true;
    L5:
        AbstractC2424qY.A03(r4, r3, !this.A0F.ABD());
        A0U(r4);
        A0S(r4);
        A0W(r4, r7);
        A0V(r4);
        A0T(r4);
        A0n(r6, r4);
        r4.put(A0H(0, 6, 122), String.valueOf(r6.A00));
        r4.put(A0H(59, 11, 78), String.valueOf(r8));
        return r4;
    L7:
        r3 = false;
        goto L5
    }

    public static /* synthetic */ Map A0L(BQ r3, EnumC1677eF r4) {
        return r3.A0J(r4);
    }

    private void A0M() {
        if (this.A07 == true) goto L5;
    L7:
        A0R(this.A0J, A0J(EnumC1677eF.A04));
        return;
    L5:
        if (this.A06 == false) goto L7;
    }

    private void A0N() {
        if (this.A07 == true) goto L5;
    L7:
        A0R(this.A0J, A0J(EnumC1677eF.A0A));
        return;
    L5:
        if (this.A06 == false) goto L7;
    }

    private final void A0P(int r8, boolean r9, boolean r10) {
        if (r8 > 0.0d) goto L5;
        return;
    L5:
        if (r8 >= this.A02) goto L8;
        return;
    L8:
        if (r8 <= this.A02) goto L26;
        this.A0C.A06((r8 - this.A02) / 1000.0f, A0F());
        double r5 = this.A0G.AA9();
        if (r5 < 0.5d) goto L12;
    L16:
        this.A02 = r8;
        if (r10 == false) goto L19;
    L20:
        String r6 = this.A0J;
        EnumC1677eF r7 = EnumC1677eF.A09;
        int r3 = this.A00 + 1;
        this.A00 = r3;
        if (A0M[2].charAt(23) == 'D') goto L25;
        A0M[3] = "wbB4RsMYMdB1XlizYL2z4BWk89oMV6Tu";
        A0R(r6, A0K(r7, r8, r3));
        this.A01 = this.A02;
        this.A0C.A05();
        return;
    L25:
        throw new RuntimeException();
    L19:
        if ((r8 - this.A01) < 5000) goto L26;
    L12:
        if (C2205mv.A1i(this.A0D) == false) goto L16;
        InterfaceC1642df r4 = this.A0D.A0F();
        if (A0M[5].length() == 0) goto L25;
        String[] r11 = A0M;
        r11[1] = "IXDsMs8MiMzYVjpFmNZXbOdNx8hS7U1p";
        r11[6] = "KaqaEYbZ8TBX2kyM8fVmd1OK78kemUif";
        r4.AM5(String.valueOf(r5));
    L26:
        if (r9 == true) goto L28;
        return;
    L28:
        if (this.A07 == true) goto L30;
    L32:
        this.A06 = true;
        String r12 = this.A0J;
        EnumC1677eF r13 = EnumC1677eF.A09;
        int r14 = this.A00 + 1;
        this.A00 = r14;
        A0R(r12, A0K(r13, r8, r14));
        return;
    L30:
        if (this.A06 == false) goto L32;
    }

    public static /* synthetic */ void A0Q(BQ r3, String r4, Map r5) {
        r3.A0R(r4, r5);
    }

    private void A0R(String r3, Map<String, String> data) {
        this.A0E.AD1(r3, data);
        if (this.A03 == null) goto L6;
        this.A03.AFp();
        return;
    }

    private void A0S(Map<String, String> params) {
        C1819gZ r7 = this.A0C.A03();
        C1818gY r4 = r7.A00();
        String r3 = String.valueOf(r4.A00());
        params.put(A0H(Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 3, 77), r3);
        String r5 = String.valueOf(r4.A06());
        params.put(A0H(229, 3, 60), r5);
        String r6 = String.valueOf(r4.A03());
        params.put(A0H(232, 5, 16), r6);
        String r8 = String.valueOf(r4.A02() * 1000.0d);
        params.put(A0H(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, 8, 89), r8);
        String r9 = String.valueOf(r4.A01() * 1000.0d);
        params.put(A0H(47, 12, 2), r9);
        String r10 = String.valueOf(r4.A04() * 1000.0d);
        params.put(A0H(122, 7, 122), r10);
        if (this.A04 == null) goto L5;
        params.put(A0H(Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 6, 64), this.A04);
    L5:
        C1818gY r11 = r7.A01();
        String r12 = String.valueOf(r11.A00());
        params.put(A0H(195, 3, 90), r12);
        String r13 = String.valueOf(r11.A06());
        params.put(A0H(198, 3, 81), r13);
        String r14 = String.valueOf(r11.A03());
        params.put(A0H(201, 5, 95), r14);
        String r15 = String.valueOf(r11.A02() * 1000.0d);
        params.put(A0H(22, 8, 93), r15);
        String r16 = String.valueOf(r11.A01() * 1000.0d);
        params.put(A0H(35, 12, 44), r16);
        String r17 = String.valueOf(r11.A04() * 1000.0d);
        params.put(A0H(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 7, 51), r17);
    }

    private void A0T(Map<String, String> params) {
        if (this.A0K == null) goto L6;
        params.putAll(this.A0K);
        return;
    }

    private void A0U(Map<String, String> r5) {
        String r3 = String.valueOf(this.A0F.AB8());
        r5.put(A0H(70, 9, 76), r3);
        String r4 = Long.toString(this.A0F.getInitialBufferTime());
        r5.put(A0H(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 4, 5), r4);
    }

    private void A0V(Map<String, String> params) {
        Rect r4 = new Rect();
        this.A0F.getGlobalVisibleRect(r4);
        String r3 = String.valueOf(r4.top);
        params.put(A0H(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 2, 127), r3);
        String r5 = String.valueOf(r4.left);
        params.put(A0H(131, 2, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE), r5);
        String r6 = String.valueOf(this.A0F.getMeasuredHeight());
        params.put(A0H(129, 2, 109), r6);
        String r7 = String.valueOf(this.A0F.getMeasuredWidth());
        params.put(A0H(IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 2, 109), r7);
        WindowManager r8 = (WindowManager) this.A0D.getSystemService(A0H(237, 6, 6));
        DisplayMetrics r9 = new DisplayMetrics();
        r8.getDefaultDisplay().getMetrics(r9);
        String r10 = String.valueOf(r9.heightPixels);
        params.put(A0H(206, 3, 16), r10);
        String r11 = String.valueOf(r9.widthPixels);
        params.put(A0H(Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 3, 68), r11);
    }

    private void A0W(Map<String, String> r6, int r7) {
        r6.put(A0H(30, 5, 11), String.valueOf(System.currentTimeMillis()));
        r6.put(A0H(139, 5, 74), String.valueOf(this.A01 / 1000.0f));
        r6.put(A0H(191, 4, 26), String.valueOf(r7 / 1000.0f));
    }

    public static /* synthetic */ boolean A0X(BQ r3) {
        return r3.A09;
    }

    public static /* synthetic */ boolean A0Y(BQ r3) {
        return r3.A0A;
    }

    public static /* synthetic */ boolean A0Z(BQ r3, boolean r4) {
        r3.A09 = r4;
        return r4;
    }

    public static /* synthetic */ boolean A0a(BQ r3, boolean r4) {
        r3.A0A = r4;
        return r4;
    }

    public final int A0b() {
        return this.A02;
    }

    public final Bundle A0c() {
        A0l(A0b(), A0b());
        Bundle r4 = new Bundle();
        r4.putInt(A0H(97, 18, 63), this.A02);
        r4.putInt(A0H(79, 18, 116), this.A01);
        r4.putBoolean(A0H(146, 10, 26), this.A06);
        r4.putBoolean(A0H(WebmConstants.MkvEbmlElement.PREV_SIZE, 20, 95), this.A0A);
        r4.putBoolean(A0H(156, 15, 100), this.A09);
        Bundle r3 = this.A0C.A02();
        r4.putBundle(A0H(6, 16, 29), r3);
        return r4;
    }

    public final void A0d() {
        if (this.A07 == true) goto L5;
    L7:
        A0R(this.A0J, A0J(EnumC1677eF.A07));
        return;
    L5:
        if (this.A06 == false) goto L7;
    }

    public final void A0e() {
        if (this.A07 == true) goto L5;
    L7:
        A0R(this.A0J, A0J(EnumC1677eF.A08));
        return;
    L5:
        if (this.A06 == false) goto L7;
    }

    public final void A0f() {
        if (A0F() >= 0.05d) goto L14;
        Object r3 = this.A0I;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.A08 == false) goto L9;
        A0M();     // Catch: Throwable -> L11
        this.A08 = false;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L14:
        Object r4 = this.A0I;
        monitor-enter(r4);
    L21:
        th = move-exception;
        throw th;
    L17:
        if (this.A08 == true) goto L19;
        A0N();     // Catch: Throwable -> L21
        this.A08 = true;     // Catch: Throwable -> L21
    L19:
        monitor-exit(r4);     // Catch: Throwable -> L21
    }

    public final void A0g() {
        this.A0D.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.A0H);
    }

    public final void A0h() {
        this.A0D.getContentResolver().unregisterContentObserver(this.A0H);
    }

    public final void A0i(int r8) {
        if (this.A07 == true) goto L5;
    L7:
        this.A0C.A04();
        A0R(this.A0J, A0J(EnumC1677eF.A05));
        boolean r6 = true;
        if (this.A05 == false) goto L15;
        A0P(r8, false, true);
    L11:
        if (this.A0B == false) goto L18;
        this.A0C.A05();
        return;
    L18:
        return;
    L15:
        if (r8 >= 2000.0d) goto L17;
    L16:
        A0P(r8, false, r6);
        goto L11
    L17:
        r6 = false;
        goto L16
    L5:
        if (this.A06 == false) goto L7;
    }

    public final void A0j(int r4) {
        A0P(r4, true, false);
        if (this.A07 == true) goto L5;
        this.A01 = 0;
        this.A02 = 0;
    L5:
        this.A0C.A05();
        if (A0M[0].charAt(27) == 'x') goto L10;
        String[] r3 = A0M;
        r3[1] = "JPrD5J3vhe3pz0AJOAeTSkTsuFGXfUH2";
        r3[6] = "ShZP65JTAKkcxxpQQxXBQksO2Rn2KUSA";
        this.A0C.A04();
        return;
    L10:
        throw new RuntimeException();
    }

    public final void A0k(int r3) {
        A0P(r3, false, false);
    }

    public final void A0l(int r3, int r4) {
        A0P(r3, true, false);
        this.A01 = r4;
        this.A02 = r4;
        this.A0C.A05();
        this.A0C.A04();
    }

    public final void A0m(InterfaceC1680eI r3) {
        this.A03 = r3;
    }

    public void A0n(EnumC1677eF r3, Map<String, String> params) {
    }

    public final void A0o(BQ r3) {
        r3.A06 = this.A06;
        r3.A07 = this.A07;
        r3.A0A = this.A0A;
        r3.A09 = this.A09;
        r3.A02 = this.A02;
        r3.A01 = this.A01;
    }
}
