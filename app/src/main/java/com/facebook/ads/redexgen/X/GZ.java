package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class GZ extends C2008jg implements DefaultMediaViewVideoRendererApi {
    public static byte[] A0I;
    public static String[] A0J;
    public static final String A0K = null;
    public float A00;
    public MediaViewVideoRenderer A01;
    public NativeAd.NativeOptions A02;
    public MediaViewVideoRendererApi A03;
    public C0952Hc A04;
    public InterfaceC2247nb A05;
    public EnumC2258nm A06;
    public AnonymousClass71 A07;
    public C5A A08;
    public AnonymousClass55 A09;
    public AbstractC1528bp A0A;
    public C1518bf A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final InterfaceC1662e0 A0F;
    public final AtomicBoolean A0G;
    public final AtomicBoolean A0H;

    public static String A09(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0I, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 127);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0K() {
        A0I = new byte[]{7, 32, 56, 47, 34, 39, 42, 110, 60, 43, 32, 42, 43, 60, 43, 60, 110, 45, 38, 39, 34, 42, 110, 45, 33, 32, 40, 39, 41, 96, 14, 38, 39, 42, 34, 21, 42, 38, 52, 21, 42, 39, 38, 44, 99, 42, 48, 99, 45, 54, 47, 47, 120, 99, 54, 45, 34, 33, 47, 38, 99, 55, 44, 99, 37, 42, 45, 39, 99, 42, 55, 109, 16, 43, 36, 39, 41, 32, 101, 49, 42, 101, 35, 44, 43, 33, 101, 8, 32, 33, 44, 36, 19, 44, 32, 50, 19, 44, 33, 32, 42, 101, 38, 45, 44, 41, 33, 107};
    }

    static {
        A0J = new String[]{"mcYgxpLQMmIwsDd5yEmcOVEUvqtoI", "GHoJM0N9xHnxy27wJlEicj6316JJBG", "sAgmez8xlBVRjdgohc9cPNZKpCHjl", "UXd4O0RMEZeMz8rPKuZc9Jx8", "lkMSGOb1N9f2znZPpxO7v43dGPgWn", "ZJq7h5cFUWj9FCmvTSQNl6xA6rnC8", "yifDfgH7QVrqMR4w0vNHSMY9h4Ewh", "QZpfE8IVFABXRQwraZ"};
        A0K();
        A0K = GZ.class.getSimpleName();
    }

    public GZ() {
        this.A0F = new C0929Gf(this);
        this.A0G = new AtomicBoolean(false);
        this.A0H = new AtomicBoolean(false);
        this.A06 = EnumC2258nm.A03;
        this.A00 = 0.0f;
    }

    public static /* synthetic */ float A00(GZ r3, float r4) {
        r3.A00 = r4;
        return r4;
    }

    public static /* synthetic */ NativeAd.NativeOptions A01(GZ r3, NativeAd.NativeOptions r4) {
        r3.A02 = r4;
        return r4;
    }

    public static /* synthetic */ C0952Hc A02(GZ r3) {
        return r3.A04;
    }

    private C0928Ge A03(MediaViewVideoRendererApi r3) {
        return new C0928Ge(this, r3);
    }

    private C0927Gd A04(MediaViewVideoRendererApi r3) {
        return new C0927Gd(this, r3);
    }

    private C0925Gb A05() {
        return new C0925Gb(this);
    }

    public static /* synthetic */ InterfaceC2247nb A06(GZ r3) {
        return r3.A05;
    }

    public static /* synthetic */ AnonymousClass71 A07(GZ r3) {
        return r3.A07;
    }

    private C1518bf A08() {
        return new C1518bf(this.A01, 50, true, new WeakReference(this.A0A), this.A04);
    }

    public static /* synthetic */ AtomicBoolean A0A(GZ r3) {
        return r3.A0H;
    }

    public static /* synthetic */ AtomicBoolean A0B(GZ r3) {
        return r3.A0G;
    }

    private void A0C() {
        if (this.A07 == null) goto L10;
        C1661dz r3 = (C1661dz) this.A07.getVideoView();
        if (A0J[3].length() != 24) goto L7;
        String[] r4 = A0J;
        r4[2] = "uL1T6UePNJ7Kw1irCYcqiA1GlgiEZ";
        r4[0] = "2BZHbySyGqLzqR4K5b7TQMpiAd64K";
        r3.setViewImplInflationListener(this.A0F);
        return;
    L7:
        throw new RuntimeException();
    }

    private void A0D() {
        if (this.A07 == null) goto L6;
        this.A07.getVideoView().setOnTouchListener(new ViewOnTouchListenerC2242nW());
        return;
    }

    private void A0E() {
        if (this.A07 == null) goto L6;
        this.A07.getVideoView().setOnTouchListener(new ViewOnTouchListenerC2246na(this));
        return;
    }

    private void A0F() {
        if (this.A07 == null) goto L10;
        View r3 = this.A07.getVideoView();
        String[] r4 = A0J;
        String r5 = r4[4];
        String r6 = r4[1];
        if (r5.length() == r6.length()) goto L9;
        A0J[7] = "MUEPyY1MJMWvhU3XHu";
        ((C1661dz) r3).setViewImplInflationListener(null);
        return;
    L9:
        throw new RuntimeException();
    }

    private void A0G() {
        if (this.A02 == null) goto L8;
        if (this.A02.getHideMediaControls() == null) goto L8;
        this.A04.A0F().ACW();
    L8:
        if (C2205mv.A1Z(this.A04) == true) goto L11;
        this.A04.A0F().ACV();
    L11:
        if (this.A09 != null) goto L13;
        return;
    L13:
        if (this.A02 == null) goto L23;
        if (this.A02.getHideMediaControls() == null) goto L23;
        if (this.A02.getHideMediaControls().booleanValue() == false) goto L23;
        if (C2205mv.A1Z(this.A04) == true) goto L23;
        this.A09.post(new RunnableC2243nX(this));
        return;
    L23:
        if (this.A07 == null) goto L26;
        this.A07.post(new RunnableC2244nY(this));
        return;
    }

    private void A0H() {
        if (this.A02 == null) goto L8;
        if (this.A02.getUnMuteVolume() == null) goto L8;
        this.A04.A0F().ACY();
    L8:
        if (C2205mv.A1a(this.A04) == true) goto L15;
        InterfaceC1642df r3 = this.A04.A0F();
        String[] r4 = A0J;
        String r5 = r4[2];
        String r6 = r4[0];
        if (r5.length() != r6.length()) goto L12;
        String[] r7 = A0J;
        r7[2] = "1LM46mBaQZ9lvhhfym5pesMrcVXQN";
        r7[0] = "TQntEEQ1zf2wxryvKBf6rjJ9ZG9X1";
        r3.ACX();
        goto L15
    L12:
        throw new RuntimeException();
    L15:
        if (this.A03 != null) goto L17;
        return;
    L17:
        if (this.A02 != null) goto L19;
    L26:
        this.A03.setVolume(this.A00);
        return;
    L19:
        if (this.A02.getUnMuteVolume() == null) goto L26;
        if (this.A02.getUnMuteVolume().booleanValue() == false) goto L26;
        if (C2205mv.A1a(this.A04) == true) goto L26;
        this.A03.setVolume(1.0f);
    }

    private void A0I() {
        if (this.A01.getVisibility() != 0) goto L13;
        if (this.A0C == false) goto L13;
        MediaViewVideoRenderer r3 = this.A01;
        String[] r4 = A0J;
        String r5 = r4[4];
        String r6 = r4[1];
        if (r5.length() == r6.length()) goto L19;
        String[] r7 = A0J;
        r7[4] = "vtumVYeB8x7vkBeCNzRl37Vgwgf5m";
        r7[1] = "l5c2Nb35iHyego1JNAmcVzJY15xyfp";
        if (r3.hasWindowFocus() == false) goto L13;
        this.A0B.A0U();
        return;
    L19:
        throw new RuntimeException();
    L13:
        if (this.A07 != null) goto L15;
    L17:
        this.A0B.A0V();
        return;
    L15:
        if (this.A07.getState() != EnumC1531bs.A05) goto L17;
        this.A0E = true;
        goto L17
    }

    private void A0J() {
        this.A06 = EnumC2258nm.A03;
        A0F();
    }

    public static /* synthetic */ void A0L(GZ r3) {
        r3.A0G();
    }

    public static /* synthetic */ void A0M(GZ r3) {
        r3.A0H();
    }

    public static /* synthetic */ void A0N(GZ r3) {
        r3.A0J();
    }

    public static /* synthetic */ void A0O(GZ r3, GN r4, InterfaceC2247nb r5) {
        r3.A0Q(r4, r5);
    }

    public static /* synthetic */ void A0P(GZ r3, EnumC1658dw r4) {
        r3.A0R(r4);
    }

    private void A0Q(GN r6, InterfaceC2247nb r7) {
        this.A0D = false;
        this.A0E = false;
        this.A05 = r7;
        A0C();
        C5A r3 = this.A08;
        if (r6 == null) goto L8;
        C2254ni r4 = r6.A18();
        String[] r5 = A0J;
        String r8 = r5[2];
        String r9 = r5[0];
        if (r8.length() != r9.length()) goto L7;
        A0J[3] = "zpp3cHPhluFOPvL30kkcY8af";
        if (r4 == null) goto L8;
        String r10 = r6.A18().getUrl();
    L12:
        r3.setImage(r10, new C0926Gc(this));
        this.A06 = r6.A1D();
        this.A09.setPlayAccessibilityLabel(r6.A1K());
        this.A09.setPauseAccessibilityLabel(r6.A1J());
        this.A0B.A0U();
        return;
    L7:
        throw new RuntimeException();
    L8:
        r10 = null;
        goto L12
    }

    private void A0R(EnumC1658dw r5) {
        if (this.A07 == null) goto L7;
        this.A07.A0f(r5, 24);
        return;
    L7:
        if (AdInternalSettings.isDebugBuild() == false) goto L9;
        Log.e(A0K, A09(30, 42, 60));
        return;
    }

    private boolean A0S() {
        if (this.A02 == null) goto L8;
        if (this.A02.getDisableFullScreen() == null) goto L8;
        this.A04.A0F().ACU();
    L8:
        if (C2205mv.A1Y(this.A04) == true) goto L10;
        this.A04.A0F().ACT();
    L10:
        NativeAd.NativeOptions r3 = this.A02;
        if (A0J[3].length() != 24) goto L13;
        A0J[7] = "RWwkRb5gAe3cvvOYUG";
        if (r3 != null) goto L17;
    L24:
        return false;
    L17:
        if (this.A02.getDisableFullScreen() == null) goto L24;
        if (this.A02.getDisableFullScreen().booleanValue() == false) goto L24;
        if (C2205mv.A1Y(this.A04) == true) goto L24;
        return true;
    L13:
        throw new RuntimeException();
    }

    private boolean A0T() {
        if (this.A07 != null) goto L5;
    L6:
        return false;
    L5:
        if (this.A07.getState() == EnumC1531bs.A06) goto L6;
        if (this.A06 != EnumC2258nm.A05) goto L10;
    L11:
        return true;
    L10:
        if (this.A06 == EnumC2258nm.A03) goto L11;
        return false;
    }

    public static /* synthetic */ boolean A0U(View r3, MotionEvent r4) {
        return false;
    }

    public static /* synthetic */ boolean A0V(GZ r3) {
        return r3.A0E;
    }

    public static /* synthetic */ boolean A0W(GZ r3) {
        return r3.A0D;
    }

    public static /* synthetic */ boolean A0X(GZ r3) {
        return r3.A0T();
    }

    public static /* synthetic */ boolean A0Y(GZ r3, boolean r4) {
        r3.A0E = r4;
        return r4;
    }

    public static /* synthetic */ boolean A0Z(GZ r3, boolean r4) {
        r3.A0D = r4;
        return r4;
    }

    public final /* synthetic */ void A0a() {
        if (this.A07 == null) goto L6;
        this.A07.A0h(this.A09);
        return;
    }

    public final /* synthetic */ void A0b() {
        if (this.A07 == null) goto L10;
        AnonymousClass71 r3 = this.A07;
        String[] r4 = A0J;
        String r5 = r4[2];
        String r6 = r4[0];
        if (r5.length() != r6.length()) goto L7;
        A0J[3] = "DdJUE8X44wBIaC44Y91rVqqX";
        r3.A0g(this.A09);
        return;
    L7:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void initialize(Context r7, MediaViewVideoRenderer r8, MediaViewVideoRendererApi r9, int r10) {
        ((C2008jg) r9.getAdComponentViewApi()).A00(this);
        this.A03 = r9;
        switch(r10) {
            case 0: goto L7;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        InterfaceC2249nd r3 = A03(r9);
    L8:
        ((C2025jx) r9).A06(r3);
        this.A04 = C2015jn.A03(r7);
        this.A01 = r8;
        this.A08 = new C5A(this.A04);
        this.A0A = A05();
        this.A0B = A08();
        float density = AbstractC2388px.A02;
        int r4 = (int) (2.0f * density);
        int smallPadding = (int) (25.0f * density);
        this.A09 = new AnonymousClass55(this.A04);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-2, -2);
        r5.addRule(9);
        r5.addRule(12);
        this.A09.setPadding(r4, smallPadding, smallPadding, r4);
        this.A09.setLayoutParams(r5);
        int r6 = 0;
    L10:
        if (r6 >= this.A01.getChildCount()) goto L16;
        View r11 = this.A01.getChildAt(0);
        if ((r11 instanceof AnonymousClass71) == true) goto L13;
        r6 = r6 + 1;
        goto L10
    L13:
        AnonymousClass71 r12 = (AnonymousClass71) r11;
        String[] r13 = A0J;
        String r14 = r13[4];
        String r15 = r13[1];
        if (r14.length() == r15.length()) goto L19;
        A0J[3] = "bzrDqpY4LpZuK9aeaZZijHYv";
        this.A07 = r12;
    L19:
        throw new RuntimeException();
    L16:
        AnonymousClass71 r16 = this.A07;
        String[] r17 = A0J;
        String r18 = r17[2];
        String r19 = r17[0];
        if (r18.length() != r19.length()) goto L19;
        String[] r20 = A0J;
        r20[6] = "2aK7TrzSKlLOXQMMYyslcv3rZKnIT";
        r20[5] = "rJ0uIs3irNdkufru0tgAA9z3l7YlJ";
        if (r16 == null) goto L24;
        this.A07.A0g(this.A08);
        AnonymousClass71 r21 = this.A07;
        String[] r22 = A0J;
        String r23 = r22[6];
        String r24 = r22[5];
        if (r23.length() != r24.length()) goto L31;
        A0J[3] = "N5wNlZvELtjdUjcESL7VUEU7";
        r21.A0g(this.A09);
    L26:
        this.A0B.A0W(0);
        this.A0B.A0X(250);
        r3.AKn();
        return;
    L31:
        throw new RuntimeException();
    L24:
        if (AdInternalSettings.isDebugBuild() == false) goto L26;
        Log.e(A0K, A09(72, 36, 58));
        goto L26
    L7:
        r3 = A04(r9);
        goto L8
    L5:
        throw new IllegalArgumentException(A09(0, 30, 49));
    }

    @Override // com.facebook.ads.redexgen.X.C2008jg, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0C = true;
        A0I();
    }

    @Override // com.facebook.ads.redexgen.X.C2008jg, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A0C = false;
        A0I();
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void onPrepared() {
        boolean r3 = C2205mv.A0r(this.A04);
        boolean r4 = A0S();
        this.A01.setOnTouchListener(new ViewOnTouchListenerC2245nZ(this, r3, r4));
        if (r3 == true) goto L5;
        if (r4 == true) goto L5;
        boolean disableVideoFullscreenOnNative = false;
    L6:
        if (disableVideoFullscreenOnNative == true) goto L9;
        A0E();
        return;
    L9:
        A0D();
        return;
    L5:
        disableVideoFullscreenOnNative = true;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.C2008jg, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onVisibilityChanged(View r3, int r4) {
        super.onVisibilityChanged(r3, r4);
        A0I();
    }

    @Override // com.facebook.ads.redexgen.X.C2008jg, com.facebook.ads.internal.api.AdComponentView
    public final void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        A0I();
    }
}
