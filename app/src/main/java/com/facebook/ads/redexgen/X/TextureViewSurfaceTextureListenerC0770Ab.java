package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TextureViewSurfaceTextureListenerC0770Ab extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC1563cO, InterfaceC1535bw, InterfaceC1560cL {
    public static byte[] A0O;
    public static String[] A0P;
    public static final String A0Q = null;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public Uri A06;
    public Surface A07;
    public View A08;
    public MediaController A09;
    public C0952Hc A0A;
    public EnumC1658dw A0B;
    public C1559cK A0C;
    public EnumC1531bs A0D;
    public EnumC1531bs A0E;
    public InterfaceC1529bq A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0O, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 68);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A0O = new byte[]{84, 99, 99, 126, 99, 49, 120, 127, 49, 84, 105, 126, 65, 125, 112, 104, 116, 99, 49, 117, 100, 116, 49, 101, 126, 49, 126, 127, 66, 100, 99, 119, 112, 114, 116, 69, 116, 105, 101, 100, 99, 116, 85, 116, 98, 101, 99, 126, 104, 116, 117, 49, 117, 100, 99, 120, 127, 118, 49, 98, 116, 101, 71, 120, 117, 116, 126, 66, 100, 99, 119, 112, 114, 116, 49, 78, 115, 100, 91, 103, 106, 114, 110, 121, 43, 110, 121, 121, 100, 121, 43, 127, 121, 98, 108, 108, 110, 121, 110, 111, 43, 105, 114, 43, 100, 101, 88, 126, 121, 109, 106, 104, 110, 95, 110, 115, 127, 126, 121, 110, 79, 110, 120, 127, 121, 100, 114, 110, 111, 43, 111, 126, 121, 98, 101, 108, 43, 123, 106, 126, 120, 110, 43, 48, 24, 24, 16, 27, 18, 87, 22, 27, 0, 22, 14, 4, 87, 3, 31, 5, 24, 0, 87, 22, 25, 87, 18, 15, 20, 18, 7, 3, 30, 24, 25, 87, 0, 30, 3, 31, 87, 4, 18, 3, 53, 22, 20, 28, 16, 5, 24, 2, 25, 19, 51, 5, 22, 0, 22, 21, 27, 18, 87, 24, 25, 87, 57, 24, 2, 16, 22, 3, 87, 22, 21, 24, 1, 18, 89, 87, 4, 24, 87, 0, 18, 87, 4, 30, 27, 18, 25, 3, 27, 14, 87, 30, 16, 25, 24, 5, 18, 87, 30, 3, 89, 127, 87, 87, 95, 84, 93, 24, 89, 84, 79, 89, 65, 75, 24, 76, 80, 74, 87, 79, 24, 89, 86, 24, 93, 64, 91, 93, 72, 76, 81, 87, 86, 24, 79, 81, 76, 80, 24, 75, 93, 76, 126, 87, 74, 93, 95, 74, 87, 77, 86, 92, 24, 87, 86, 24, 118, 87, 77, 95, 89, 76, 24, 89, 90, 87, 78, 93, 22, 24, 75, 87, 24, 79, 93, 24, 75, 81, 84, 93, 86, 76, 84, 65, 24, 81, 95, 86, 87, 74, 93, 24, 81, 76, 22, 51, 12, 1, 0, 10, 69, 22, 17, 4, 17, 0, 69, 6, 13, 4, 11, 2, 0, 1, 69, 17, 10, 69, 46, 44, 39, 44, 59, 32, 42};
        String[] r3 = A0P;
        String r4 = r3[4];
        String r5 = r3[6];
        if (r4.charAt(4) == r5.charAt(4)) goto L7;
        String[] r6 = A0P;
        r6[3] = "4Rjqxy3w03hT2rk3wOaPN94qCv";
        r6[0] = "J56YrdEaTg6GnpCj3tljjm9xxp";
        return;
    L7:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r10) {
        if (C2205mv.A20(this.A0A) == true) goto L6;
        return;
    L6:
        if (this.A0D != EnumC1531bs.A08) goto L9;
        return;
    L9:
        if (this.A0L == true) goto L11;
        this.A0L = true;
        this.A0A.A0F().AKI();
    L11:
        long r3 = getCurrentPosition();
        long r4 = getCurrentPosition();
        long r6 = System.currentTimeMillis();
        float r8 = getVolume();
        if (this.A0F == null) goto L15;
        this.A0F.AF1(r3, r4, r6, r8);
        return;
    }

    static {
        A0P = new String[]{"5i34yksohRV8hSvEB2dTOBGqhO", "V2RNkeamXobpzSRVkM4sjlG", "1HR", "8SLqGCa2wxiVkGjIaPVK9LXerY", "SSmTkZgpl4jZsKBndOsNgmbhAq5FKejN", "hgMiihLf1lx1lIiVFZ8jC", "euSTtDnbG06q2RqThlQcyR1Es6oMHQDw", "iHXqYQoKvaPWKvo"};
        A07();
        A0Q = TextureViewSurfaceTextureListenerC0770Ab.class.getSimpleName();
    }

    public TextureViewSurfaceTextureListenerC0770Ab(C0952Hc r3) {
        super(r3);
        this.A0D = EnumC1531bs.A04;
        this.A0E = EnumC1531bs.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC1658dw.A04;
        this.A0K = false;
        this.A0L = false;
        this.A0A = r3;
    }

    public TextureViewSurfaceTextureListenerC0770Ab(C0952Hc r3, AttributeSet r4) {
        super(r3, r4);
        this.A0D = EnumC1531bs.A04;
        this.A0E = EnumC1531bs.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC1658dw.A04;
        this.A0K = false;
        this.A0L = false;
        this.A0A = r3;
    }

    public TextureViewSurfaceTextureListenerC0770Ab(C0952Hc r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.A0D = EnumC1531bs.A04;
        this.A0E = EnumC1531bs.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC1658dw.A04;
        this.A0K = false;
        this.A0L = false;
        this.A0A = r3;
    }

    public static /* synthetic */ MediaController A00(TextureViewSurfaceTextureListenerC0770Ab r3) {
        return r3.A09;
    }

    public static /* synthetic */ C1559cK A01(TextureViewSurfaceTextureListenerC0770Ab r3) {
        return r3.A0C;
    }

    public static /* synthetic */ InterfaceC1529bq A02(TextureViewSurfaceTextureListenerC0770Ab r3) {
        return r3.A0F;
    }

    private void A04() {
        this.A0C = new C1559cK(this.A0A);
        this.A0C.A0H(this);
        this.A0C.A0G(this);
        this.A0C.A0I(false);
        if (this.A0J == true) goto L5;
    L16:
        String r4 = this.A0G;
        String[] r3 = A0P;
        String r5 = r3[4];
        String r6 = r3[6];
        if (r5.charAt(4) == r6.charAt(4)) goto L29;
        A0P[1] = "7OzxCvlMe7OewOex";
        if (r4 != null) goto L21;
    L24:
        this.A0C.A0F(this.A0A.A02(), this.A06);
    L25:
        setVideoState(EnumC1531bs.A08);
        if (isAvailable() == false) goto L34;
        onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        return;
    L34:
        return;
    L21:
        if (this.A0G.length() == 0) goto L24;
        if (this.A0K == false) goto L25;
    L29:
        String[] r7 = A0P;
        r7[4] = "NXAVCVHzJxAz58YH1UEgH4PHy83Kp8aQ";
        r7[6] = "f1ODdwAOeVqSGvJpvEMDUKedn4FgojKu";
        if (r4 == null) goto L24;
    L5:
        if (this.A0I == true) goto L16;
        Activity r8 = this.A0A.A0E();
        if (A0P[5].length() != 21) goto L9;
        String[] r9 = A0P;
        r9[4] = "kOzpobq3cn2ENPvO1dz11rE9gYrdsM2t";
        r9[6] = "XeC6T5eSgweGxN3AGx0qK1AhpVQau6BW";
        if (r8 == null) goto L33;
        this.A09 = new MediaController(r8);
        MediaController r10 = this.A09;
        if (this.A08 != null) goto L32;
        View r11 = this;
    L15:
        r10.setAnchorView(r11);
        this.A09.setMediaPlayer(new C1551cC(this));
        this.A09.setEnabled(true);
        goto L16
    L32:
        r11 = this.A08;
        goto L15
    L33:
        this.A09 = null;
        goto L16
    L9:
        throw new RuntimeException();
    }

    private void A05() {
        if (this.A0C != null) goto L5;
        return;
    L5:
        C1561cM r3 = this.A0C.A08();
        String[] r4 = A0P;
        String r5 = r4[3];
        String r6 = r4[0];
        if (r5.length() != r6.length()) goto L8;
        String[] r7 = A0P;
        r7[3] = "yniwio37QFCiL85s5GWvJngxgc";
        r7[0] = "95HbvmBBNGyB2bovEph22CE4vZ";
        if (r3 == null) goto L13;
        A08(r3.A01, r3.A00);
        return;
    L13:
        return;
    L8:
        throw new RuntimeException();
    }

    private void A06() {
        if (this.A07 == null) goto L6;
        this.A07.release();
        this.A07 = null;
    L6:
        if (this.A0C == null) goto L12;
        this.A0C.A09();
        if (A0P[5].length() != 21) goto L10;
        String[] r3 = A0P;
        r3[3] = "he0jjWxzFB8qDestWT3k7cDZmQ";
        r3[0] = "YQusGxI3ZRGEiRLtvLIlZ3cCdg";
        this.A0C = null;
        goto L12
    L10:
        throw new RuntimeException();
    L12:
        this.A09 = null;
        this.A0N = false;
        setVideoState(EnumC1531bs.A04);
    }

    private void A08(int r3, int r4) {
        if (r3 == this.A03) goto L5;
    L6:
        this.A03 = r3;
        this.A02 = r4;
        if (this.A03 != 0) goto L9;
        return;
    L9:
        if (this.A02 == 0) goto L14;
        requestLayout();
        return;
    L14:
        return;
    L5:
        if (r4 != this.A02) goto L6;
    }

    public static boolean A09() {
        return C1559cK.A03();
    }

    public final /* synthetic */ void A0A() {
        Activity activity = this.A0A.A0E();
        if (activity != null) goto L5;
    L7:
        AAH();
        if (A0P[1].length() == 30) goto L12;
        String[] r3 = A0P;
        r3[3] = "ibP83lPIHp18E6DzSXuO582r7E";
        r3[0] = "bqS8XhAkEDMP7WptTe4caNAUJi";
        return;
    L12:
        throw new RuntimeException();
    L5:
        if (activity.isInMultiWindowMode() == false) goto L7;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void AAH() {
        if (this.A0H == true) goto L6;
        AI5(false, 3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final boolean AAU() {
        if (this.A0C != null) goto L5;
    L8:
        return false;
    L5:
        if (this.A0C.A0K() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final boolean AAV() {
        return this.A0N;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final boolean ABK() {
        return this.A0M;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1563cO
    public final void AGR(String r7, Exception r8) {
        this.A0A.A0F().ADN(r7);
        this.A0A.A0F().A45(1);
        setVideoState(EnumC1531bs.A03);
        InterfaceC2127le r5 = this.A0A.A08();
        int r4 = AbstractC2128lf.A1N;
        C2129lg r3 = new C2129lg(r8);
        r5.ABz(A03(362, 7, 13), r4, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1563cO
    public final void AGS(boolean r8, int r9) {
        if (this.A0C != null) goto L5;
        return;
    L5:
        switch(r9) {
            case 1: goto L39;
            case 2: goto L32;
            case 3: goto L15;
            case 4: goto L7;
            default: goto L6;
        };
    L6:
        return;
    L7:
        if (r8 == false) goto L10;
        setVideoState(EnumC1531bs.A06);
    L10:
        if (this.A0C == null) goto L14;
        this.A0C.A0I(false);
        if (r8 == true) goto L14;
        this.A0C.A0A();
    L14:
        this.A0N = false;
        return;
    L15:
        A05();
        this.A04 = System.currentTimeMillis();
        setRequestedVolume(this.A00);
        if (this.A05 <= 0) goto L21;
        if (this.A05 >= this.A0C.A07()) goto L21;
        this.A0C.A0D(this.A05);
        this.A05 = 0;
    L21:
        if (this.A0C.A06() == 0) goto L26;
        if (r8 == true) goto L26;
        if (this.A0N == false) goto L26;
        setVideoState(EnumC1531bs.A05);
        return;
    L26:
        if (r8 == false) goto L28;
        return;
    L28:
        if (this.A0D == EnumC1531bs.A06) goto L45;
        setVideoState(EnumC1531bs.A07);
        if (this.A0E != EnumC1531bs.A0A) goto L46;
        ALP(this.A0B, 8);
        this.A0E = EnumC1531bs.A04;
        return;
    L46:
        return;
    L45:
        return;
    L32:
        A05();
        if (this.A01 < 0) goto L48;
        int r4 = this.A01;
        this.A01 = -1;
        InterfaceC1529bq r3 = this.A0F;
        String[] r5 = A0P;
        String r6 = r5[2];
        String r7 = r5[7];
        int r10 = r6.length();
        int seekFrom = r7.length();
        if (r10 == seekFrom) goto L41;
        A0P[1] = "rrPXv2FoHSgfFGcrQjG2fRVM";
        if (r3 == null) goto L49;
        InterfaceC1529bq r11 = this.A0F;
        int seekFrom2 = getCurrentPosition();
        r11.AGz(r4, seekFrom2);
        return;
    L49:
        return;
    L41:
        throw new RuntimeException();
    L48:
        return;
    L39:
        setVideoState(EnumC1531bs.A04);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1560cL
    public final void AHl(int r3, int r4, int r5, float r6) {
        A08(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void AI5(boolean r3, int r4) {
        this.A0A.A0F().A41(r4);
        this.A0E = EnumC1531bs.A05;
        this.A0M = r3;
        if (this.A0C == null) goto L6;
        this.A0C.A0I(false);
        return;
    L6:
        setVideoState(EnumC1531bs.A04);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void ALK(int r3) {
        this.A0A.A0F().ADO(r3);
        setVideoState(EnumC1531bs.A09);
        ALZ(5);
        this.A05 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void ALP(EnumC1658dw r3, int r4) {
        this.A0A.A0F().A4F(r4);
        this.A0M = false;
        this.A0E = EnumC1531bs.A0A;
        this.A0B = r3;
        if (this.A0C != null) goto L7;
        setup(this.A06);
        return;
    L7:
        if (this.A0D != EnumC1531bs.A07) goto L9;
    L12:
        this.A0C.A0I(true);
        setVideoState(EnumC1531bs.A0A);
        return;
    L9:
        if (this.A0D == EnumC1531bs.A05) goto L12;
        if (this.A0D == EnumC1531bs.A06) goto L12;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void ALZ(int r3) {
        this.A0A.A0F().A4H(r3);
        this.A0E = EnumC1531bs.A04;
        if (this.A0C == null) goto L5;
        this.A0C.A0B();
        this.A0C.A09();
        this.A0C = null;
    L5:
        setVideoState(EnumC1531bs.A04);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void destroy() {
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public int getCurrentPosition() {
        if (this.A0C != null) goto L5;
        return 0;
    L5:
        return (int) this.A0C.A06();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public int getDuration() {
        if (this.A0C != null) goto L7;
        return 0;
    L7:
        return (int) this.A0C.A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public long getInitialBufferTime() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public EnumC1658dw getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public EnumC1531bs getState() {
        return this.A0D;
    }

    public EnumC1531bs getTargetState() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public int getVideoHeight() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public int getVideoWidth() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (C2205mv.A2o(getContext()) == true) goto L5;
        return;
    L5:
        if (isHardwareAccelerated() == true) goto L9;
        setVideoState(EnumC1531bs.A03);
        ALZ(8);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        if (this.A07 == null) goto L5;
        this.A07.release();
    L5:
        this.A07 = new Surface(r3);
        if (this.A0C != null) goto L8;
        return;
    L8:
        this.A0C.A0E(this.A07);
        if (this.A0D == EnumC1531bs.A05) goto L11;
        return;
    L11:
        if (this.A0M == true) goto L15;
        ALP(this.A0B, 7);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r7) {
        if (this.A07 == null) goto L10;
        this.A07.release();
        this.A07 = null;
        if (this.A0C == null) goto L10;
        this.A0C.A0E(null);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        this.A0A.A0F().ADN(A03(0, 75, 85) + e.getMessage());
    L10:
        if (this.A0D != EnumC1531bs.A05) goto L17;
        return true;
    L17:
        AI5(false, 5);     // Catch: Exception -> L13
        return true;
    L13:
        e = move-exception;
        this.A0A.A0F().ADN(A03(75, 68, 79) + e.getMessage());
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r3, int r4, int r5) {
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r5) {
        super.onWindowFocusChanged(r5);
        if (this.A0C != null) goto L6;
        return;
    L6:
        if (this.A09 != null) goto L8;
    L10:
        if (r5 == true) goto L23;
        if (this.A0D != EnumC1531bs.A05) goto L14;
        return;
    L14:
        if (this.A0A.A0H().A01() == true) goto L18;
        if (C2205mv.A25(this.A0A) == true) goto L18;
    L21:
        AAH();
        return;
    L18:
        if (Build.VERSION.SDK_INT < 24) goto L21;
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1552cD(this), 1000);
        return;
    L23:
        if (this.A0D == EnumC1531bs.A05) goto L25;
        return;
    L25:
        if (this.A0M == true) goto L30;
        ALP(this.A0B, 9);
        return;
    L30:
        return;
    L8:
        if (this.A09.isShowing() == false) goto L10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void seekTo(int r6) {
        if (this.A0C == null) goto L6;
        this.A01 = getCurrentPosition();
        this.A0C.A0D(r6);
        return;
    L6:
        long r3 = r6;
        String[] r4 = A0P;
        if (r4[2].length() == r4[7].length()) goto L10;
        A0P[5] = "kfjJwAtkK1UY2s6fcoM3d";
        this.A05 = r3;
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable r5) {
        if (Build.VERSION.SDK_INT >= 24) goto L6;
        super.setBackgroundDrawable(r5);
        return;
    L6:
        boolean r3 = AdInternalSettings.isDebugBuild();
        if (A0P[5].length() != 21) goto L9;
        A0P[1] = "HF5JdwiOlRNKOfaOH";
        if (r3 == false) goto L13;
        Log.w(A0Q, A03(143, 102, 51));
        return;
    L13:
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setBackgroundPlaybackEnabled(boolean r3) {
        this.A0H = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setControlsAnchorView(View r3) {
        this.A08 = r3;
        r3.setOnTouchListener(new ViewOnTouchListenerC1542c3(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable r6) {
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        super.setForeground(r6);
        return;
    L7:
        if (AdInternalSettings.isDebugBuild() == false) goto L13;
        String r3 = A0Q;
        String[] r4 = A0P;
        String r5 = r4[3];
        String r7 = r4[0];
        if (r5.length() != r7.length()) goto L11;
        String[] r8 = A0P;
        r8[4] = "adR4uJi1AjYNmamYU7fKdN8LPQzpuqJY";
        r8[6] = "LCKmfGi2Ka9VnYBnqFwdGZK0MZJmec2m";
        Log.w(r3, A03(245, 94, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        return;
    L11:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setFullScreen(boolean r3) {
        this.A0J = r3;
        if (r3 == true) goto L5;
        return;
    L5:
        if (this.A0I == true) goto L9;
        setOnTouchListener(new ViewOnTouchListenerC1550cB(this));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setRequestedVolume(float r3) {
        this.A00 = r3;
        if (this.A0C != null) goto L5;
        return;
    L5:
        if (this.A0D != EnumC1531bs.A08) goto L7;
        return;
    L7:
        if (this.A0D == EnumC1531bs.A04) goto L12;
        this.A0C.A0C(r3);
        return;
    }

    public void setTestMode(boolean r3) {
        this.A0K = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setVideoMPD(String r3) {
        this.A0G = r3;
    }

    private void setVideoState(EnumC1531bs r5) {
        if (r5 != this.A0D) goto L5;
        return;
    L5:
        if (this.A0A.A05().AB6() == false) goto L7;
        String r3 = A03(339, 23, 33) + r5;
    L7:
        this.A0D = r5;
        if (this.A0D != EnumC1531bs.A0A) goto L11;
        this.A0N = true;
    L11:
        if (this.A0F == null) goto L15;
        this.A0F.AHo(r5);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setVideoStateChangeListener(InterfaceC1529bq r3) {
        this.A0F = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setup(Uri r3) {
        this.A0A.A0F().A44();
        if (this.A0C == null) goto L5;
        A06();
    L5:
        this.A06 = r3;
        setSurfaceTextureListener(this);
        A04();
    }
}
