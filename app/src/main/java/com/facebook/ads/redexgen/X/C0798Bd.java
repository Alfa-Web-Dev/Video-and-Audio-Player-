package com.facebook.ads.redexgen.X;

import android.animation.AnimatorSet;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0798Bd extends RelativeLayout implements InterfaceC1529bq, InterfaceC1684eM {
    public static byte[] A0G;
    public static String[] A0H;
    public static final BK A0I = null;
    public static final BE A0J = null;
    public static final BC A0K = null;
    public static final B7 A0L = null;
    public static final B6 A0M = null;
    public static final B3 A0N = null;
    public static final B1 A0O = null;
    public static final B0 A0P = null;
    public float A00;
    public int A01;
    public C2234nO A02;
    public C1661dz A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Handler A08;
    public final Handler A09;
    public final View.OnTouchListener A0A;
    public final C0952Hc A0B;
    public final C2173mP<AbstractC2174mQ, C2172mO> A0C;
    public final C1675eD A0D;
    public final List<InterfaceC1657dv> A0E;
    public final InterfaceC1535bw A0F;

    public static String A0H(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0G, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 103);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0K() {
        byte[] r3 = {4, 87, 73, 71, 4, 88, 83, 88, 69, 80, 4, 91, 69, 88, 71, 76, 4, 88, 77, 81, 73, 38, 88, 85, 85, 72, 81, 87, 79, 92, 3, 68, 87, 3};
        if (A0H[6].length() != 24) goto L5;
        String[] r4 = A0H;
        r4[5] = "dnbQEbQJ0095hjHrUlDt4BBpkj0Wp";
        r4[7] = "GI";
        A0G = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0H = new String[]{"bTF0mPynjITMPKd7AWnGFE0wjuUHqGk", "NLuteA0O4hImypGMVaagZ7KROvpQko", "vHIsSgA1dNPe0TxNLDw8T5r", "Tu3OEd7", "fTm", "FLX2LFKD3Z9kyRG7iyj3Ajj18EKg1", "ES7oyLysdjBWPeOJZDQ9P8Sn", "e8"};
        A0K();
        A0K = new BC();
        A0I = new BK();
        A0L = new B7();
        A0M = new B6();
        A0J = new BE();
        A0N = new B3();
        A0P = new B0();
        A0O = new B1();
    }

    public C0798Bd(C0952Hc r3) {
        super(r3);
        this.A0E = new ArrayList();
        this.A08 = new Handler();
        this.A09 = new Handler();
        this.A0C = new C2173mP();
        this.A06 = true;
        this.A0D = new C1675eD();
        this.A01 = 200;
        this.A00 = 1.0f;
        this.A0A = new ViewOnTouchListenerC1685eN(this);
        this.A0B = r3;
        if (A0U(r3) == false) goto L7;
        this.A0F = new TextureViewSurfaceTextureListenerC0770Ab(r3);
    L5:
        A0I();
        return;
    L7:
        this.A0F = new TextureViewSurfaceTextureListenerC0769Aa(r3);
        goto L5
    }

    public C0798Bd(C0952Hc r3, AttributeSet r4) {
        super(r3, r4);
        this.A0E = new ArrayList();
        this.A08 = new Handler();
        this.A09 = new Handler();
        this.A0C = new C2173mP();
        this.A06 = true;
        this.A0D = new C1675eD();
        this.A01 = 200;
        this.A00 = 1.0f;
        this.A0A = new ViewOnTouchListenerC1685eN(this);
        this.A0B = r3;
        if (A0U(r3) == false) goto L7;
        this.A0F = new TextureViewSurfaceTextureListenerC0770Ab(r3, r4);
    L5:
        A0I();
        return;
    L7:
        this.A0F = new TextureViewSurfaceTextureListenerC0769Aa(r3, r4);
        goto L5
    }

    public C0798Bd(C0952Hc r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.A0E = new ArrayList();
        this.A08 = new Handler();
        this.A09 = new Handler();
        this.A0C = new C2173mP();
        this.A06 = true;
        this.A0D = new C1675eD();
        this.A01 = 200;
        this.A00 = 1.0f;
        this.A0A = new ViewOnTouchListenerC1685eN(this);
        this.A0B = r3;
        if (A0U(r3) == false) goto L7;
        this.A0F = new TextureViewSurfaceTextureListenerC0770Ab(r3, r4, r5);
    L5:
        A0I();
        return;
    L7:
        this.A0F = new TextureViewSurfaceTextureListenerC0769Aa(r3, r4, r5);
        goto L5
    }

    private float A06(InterfaceC1535bw r4) {
        int r3 = r4.getVideoHeight();
        if (r3 != 0) goto L6;
        return 1.0f;
    L6:
        int height = r4.getVideoWidth();
        return height / r3;
    }

    public static /* synthetic */ int A07(C0798Bd r3) {
        return r3.A01;
    }

    public static /* synthetic */ Handler A08(C0798Bd r3) {
        return r3.A08;
    }

    public static /* synthetic */ C0952Hc A09(C0798Bd r3) {
        return r3.A0B;
    }

    public static /* synthetic */ C2173mP A0A(C0798Bd r3) {
        return r3.A0C;
    }

    public static /* synthetic */ C1675eD A0B(C0798Bd r3) {
        return r3.A0D;
    }

    public static /* synthetic */ BK A0C() {
        return A0I;
    }

    public static /* synthetic */ BE A0D() {
        return A0J;
    }

    public static /* synthetic */ BC A0E() {
        return A0K;
    }

    public static /* synthetic */ B7 A0F() {
        return A0L;
    }

    public static /* synthetic */ B6 A0G() {
        return A0M;
    }

    private void A0I() {
        this.A07 = C2205mv.A0s(this.A0B);
        this.A0B.A0F().A40();
        this.A0F.setRequestedVolume(1.0f);
        this.A0F.setVideoStateChangeListener(this);
        this.A03 = new C1661dz(this.A0B, this.A0F);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        r3.addRule(13);
        AbstractC2428qc.A0L(this.A03);
        addView(this.A03, r3);
        setOnTouchListener(this.A0A);
    }

    private void A0J() {
        this.A08.postDelayed(new C0802Bh(this), this.A01);
    }

    private final void A0L() {
        Iterator<InterfaceC1657dv> r3 = this.A0E.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        InterfaceC1657dv plugin = r3.next();
        if ((plugin instanceof BO) == false) goto L8;
        A0S((BO) plugin);
    L8:
        plugin.ABd(this);
        goto L4
    }

    private void A0M(int r7) {
        if (C2205mv.A0z(this.A0B) == false) goto L6;
        Toast.makeText(this.A0B, new StringBuilder().append(A0H(21, 13, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE)).append(r7 / 1000.0f).append(A0H(0, 21, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE)).toString(), 1).show();
        return;
    }

    private void A0N(EnumC2233nN r3) {
        if (this.A02 != null) goto L5;
        return;
    L5:
        this.A02.A04(r3, null);
    }

    public static /* synthetic */ void A0O(C0798Bd r3) {
        r3.A0J();
    }

    public static /* synthetic */ void A0P(C0798Bd r3, int r4) {
        r3.A0M(r4);
    }

    public static /* synthetic */ void A0Q(C0798Bd r3, EnumC2233nN r4) {
        r3.A0N(r4);
    }

    private void A0R(InterfaceC1657dv r3) {
        if ((r3 instanceof BO) == false) goto L5;
        A0T((BO) r3);
    L5:
        r3.ALq(this);
    }

    private void A0S(BO r3) {
        if (r3.getParent() == null) goto L5;
        return;
    L5:
        if ((r3 instanceof C5A) == false) goto L8;
        this.A03.A02(r3);
        return;
    L8:
        addView(r3);
    }

    private void A0T(BO r3) {
        if ((r3 instanceof C5A) == false) goto L6;
        this.A03.A03(r3);
        return;
    L6:
        AbstractC2428qc.A0K(r3);
    }

    private boolean A0U(C0952Hc r3) {
        return C2205mv.A34(r3, C1559cK.A03());
    }

    public static /* synthetic */ boolean A0V(C0798Bd r3) {
        return r3.A04;
    }

    public static /* synthetic */ boolean A0W(C0798Bd r3, boolean r4) {
        r3.A04 = r4;
        return r4;
    }

    public final void A0X() {
        this.A0F.setVideoStateChangeListener(null);
        this.A0F.destroy();
    }

    public final void A0Y() {
        if (A0o() == false) goto L5;
        return;
    L5:
        this.A0F.AAH();
    }

    public final void A0Z() {
        Iterator<InterfaceC1657dv> r4 = this.A0E.iterator();
    L3:
        boolean r3 = r4.hasNext();
        if (A0H[0].length() != 31) goto L6;
        A0H[0] = "GYUlZXdJo7nruMh2UHaMalRUd7rYm0D";
        if (r3 == false) goto L10;
        A0R(r4.next());
        goto L3
    L10:
        this.A0E.clear();
        String[] r5 = A0H;
        String r6 = r5[4];
        String r7 = r5[3];
        if (r6.length() == r7.length()) goto L14;
        String[] r8 = A0H;
        r8[4] = "dBG";
        r8[3] = "pEPub8w";
        return;
    L14:
        return;
    L6:
        throw new RuntimeException();
    }

    public final void A0a(int r9) {
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) this.A03.getLayoutParams();
        r4.removeRule(13);
        r4.removeRule(10);
        r4.removeRule(9);
        if (this.A00 != 1.0f) goto L10;
        InterfaceC1535bw r7 = this.A0F;
        if (A0H[0].length() != 31) goto L7;
        String[] r3 = A0H;
        r3[4] = "I7V";
        r3[3] = "Q5Fe3RK";
        this.A00 = A06(r7);
        goto L10
    L7:
        throw new RuntimeException();
    L10:
        if (r9 != 1) goto L15;
        r4.addRule(10);
    L12:
        this.A03.setLayoutParams(r4);
        return;
    L15:
        if (AbstractC2364pZ.A05(this.A00) == false) goto L17;
        r4.addRule(13);
        goto L12
    L17:
        r4.addRule(9);
        goto L12
    }

    public final void A0b(int r3) {
        this.A08.removeCallbacksAndMessages(null);
        this.A0F.seekTo(r3);
    }

    public final void A0c(int r3) {
        this.A0F.ALZ(r3);
    }

    public final void A0d(AnimatorSet r3, boolean r4) {
        this.A03.A01(r3, r4);
    }

    public final void A0e(EnumC1666e4 r6) {
        C0799Be r4 = new C0799Be(this);
        if (this.A07 == false) goto L7;
        ExecutorC2421qV.A00(r4);
    L5:
        this.A0F.ALK(r6.A03());
        return;
    L7:
        Handler r3 = this.A09;
        if (A0H[6].length() != 24) goto L10;
        A0H[6] = "kK0l9LoMdPIpLA2D0gOeof4W";
        r3.post(r4);
        goto L5
    L10:
        throw new RuntimeException();
    }

    public final void A0f(EnumC1658dw r3, int r4) {
        if (this.A04 == true) goto L5;
    L7:
        this.A0F.ALP(r3, r4);
        return;
    L5:
        if (this.A0F.getState() != EnumC1531bs.A06) goto L7;
        this.A04 = false;
        this.A0D.A00();
        goto L7
    }

    public final void A0g(InterfaceC1657dv r3) {
        this.A0E.add(r3);
    }

    public final void A0h(InterfaceC1657dv r3) {
        this.A0E.remove(r3);
        A0R(r3);
    }

    public final void A0i(boolean r3) {
        A0j(r3, 0);
    }

    public final void A0j(boolean r3, int r4) {
        if (A0o() == false) goto L5;
        return;
    L5:
        this.A0F.AI5(r3, r4);
    }

    public final void A0k(boolean r3, boolean r4, int r5) {
        this.A06 = r4;
        A0j(r3, r5);
    }

    public final boolean A0l() {
        return this.A0F.AAU();
    }

    public final boolean A0m() {
        return this.A0F.AAV();
    }

    public final boolean A0n() {
        if (getVolume() != 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0o() {
        if (getState() != EnumC1531bs.A05) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0p() {
        if (A0o() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A0F.ABK() == false) goto L8;
        return true;
    }

    public final boolean A0q() {
        if (getState() != EnumC1531bs.A0A) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0r() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1684eM
    public final boolean AB8() {
        return A0U(this.A0B);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1684eM
    public final boolean ABD() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1529bq
    public final void AF1(final long r10, final long r12, final long r14, final float r16) {
        if (C2205mv.A20(this.A0B) == true) goto L5;
        return;
    L5:
        this.A0C.A02(new C5W(r10, r12, r14, r16));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1529bq
    public final void AFt() {
        A0j(true, 4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1529bq
    public final void AFu() {
        A0f(EnumC1658dw.A05, 6);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1529bq
    public final void AGz(int r3, int r4) {
        C0800Bf r5 = new C0800Bf(this, r3, r4);
        if (this.A07 == false) goto L7;
        ExecutorC2421qV.A00(r5);
    L5:
        A0J();
        return;
    L7:
        this.A09.post(r5);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1529bq
    public final void AHo(EnumC1531bs r4) {
        int r3 = getCurrentPositionInMillis();
        int currentPositionMS = getDuration();
        C0801Bg r5 = new C0801Bg(this, r4, r3, currentPositionMS);
        if (this.A07 == false) goto L6;
        ExecutorC2421qV.A00(r5);
        return;
    L6:
        this.A09.post(r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1684eM
    public int getCurrentPositionInMillis() {
        return this.A0F.getCurrentPosition();
    }

    public int getDuration() {
        return this.A0F.getDuration();
    }

    public C2173mP<AbstractC2174mQ, C2172mO> getEventBus() {
        return this.A0C;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1684eM
    public long getInitialBufferTime() {
        return this.A0F.getInitialBufferTime();
    }

    public List<InterfaceC1657dv> getPlugins() {
        return this.A0E;
    }

    public EnumC1531bs getState() {
        return this.A0F.getState();
    }

    public Handler getStateHandler() {
        return this.A09;
    }

    public TextureView getTextureView() {
        return (TextureView) this.A0F;
    }

    public int getVideoHeight() {
        return this.A0F.getVideoHeight();
    }

    public View getVideoImplView() {
        return this.A0F.getView();
    }

    public int getVideoProgressReportIntervalMs() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1684eM
    public EnumC1658dw getVideoStartReason() {
        return this.A0F.getStartReason();
    }

    public View getVideoView() {
        return this.A03;
    }

    public int getVideoWidth() {
        return this.A0F.getVideoWidth();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1684eM
    public float getVolume() {
        return this.A0F.getVolume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        this.A0C.A02(A0O);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.A0C.A02(A0P);
        super.onDetachedFromWindow();
    }

    public void setBackgroundPlaybackEnabled(boolean r3) {
        this.A0F.setBackgroundPlaybackEnabled(r3);
    }

    public void setControlsAnchorView(View r3) {
        if (this.A0F == null) goto L6;
        this.A0F.setControlsAnchorView(r3);
        return;
    }

    public void setFunnelLoggingHandler(C2234nO r3) {
        this.A02 = r3;
    }

    public void setIsFullScreen(boolean r3) {
        this.A05 = r3;
        this.A0F.setFullScreen(r3);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        super.setLayoutParams(r3);
    }

    public void setRoundedCornerVideoView(float r3) {
        this.A03.setRoundedCornersVideoStyle(r3);
    }

    public void setVideoMPD(String r3) {
        this.A0F.setVideoMPD(r3);
    }

    public void setVideoProgressReportIntervalMs(int r3) {
        this.A01 = r3;
    }

    public void setVideoURI(Uri r3) {
        if (r3 != null) goto L6;
        A0Z();
    L4:
        this.A04 = false;
        this.A0D.A00();
        return;
    L6:
        A0L();
        this.A0F.setup(r3);
        goto L4
    }

    public void setVideoURI(String r3) {
        this.A0B.A0F().A4A(r3);
        if (r3 == null) goto L7;
        Uri r4 = AbstractC2354pP.A00(r3);
    L5:
        setVideoURI(r4);
        return;
    L7:
        r4 = null;
        goto L5
    }

    public void setVolume(float r5) {
        if (r5 != 1.0f) goto L9;
        A0N(EnumC2233nN.A11);
        this.A0B.A0F().A4E();
    L5:
        this.A0F.setRequestedVolume(r5);
        C2173mP<AbstractC2174mQ, C2172mO> r3 = getEventBus();
        if (A0H[2].length() == 19) goto L11;
        A0H[2] = "etD2zaPMct9y2wbR2YehsJmmTem";
        r3.A02(A0N);
        return;
    L11:
        throw new RuntimeException();
    L9:
        A0N(EnumC2233nN.A10);
        this.A0B.A0F().A4D();
        goto L5
    }
}
