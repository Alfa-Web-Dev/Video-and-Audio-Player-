package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import javax.annotation.Nullable;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0911Fn extends RelativeLayout implements InterfaceC2462rA {
    public static byte[] A0I;
    public static String[] A0J;
    public static final String A0K = null;
    public static final int A0L = 0;
    public long A00;
    public long A01;

    @Nullable
    public String A02;
    public boolean A03;

    @Nullable
    public C1762fd A04;

    @Nullable
    public DialogC2496ri A05;
    public String A06;
    public boolean A07;
    public final InterfaceC2006je A08;
    public final LinearLayout A09;
    public final C2000jY A0A;
    public final C0952Hc A0B;
    public final InterfaceC2226nG A0C;
    public final InterfaceC2461r9 A0D;
    public final C2592tG A0E;
    public final InterfaceC2601tP A0F;
    public final C0897Ey A0G;
    public final InterfaceC2606tU A0H;

    public static String A0D(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0I, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A0J;
        if (r9[1].charAt(18) == r9[4].charAt(18)) goto L11;
        A0J[7] = "WrA4t0RN";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 62);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A0E() {
        A0I = new byte[]{114, -120, -120, -107, -120, -84, -41, -43, -120, -85, -41, -42, -36, -51, -42, -36, -120, -76, -41, -55, -52, -51, -52, -120, -68, -47, -43, -51, -94, -120, -70, -48, -48, -35, -48, -4, 31, 17, 20, -48, -10, 25, 30, 25, 35, 24, -48, 4, 25, 29, 21, -22, -48, -98, -76, -76, -63, -76, -32, 3, -11, -8, -76, -25, 8, -11, 6, 8, -76, -24, -3, 1, -7, -50, -76, -101, -79, -79, -66, -79, -29, -10, 4, 1, 0, -1, 4, -10, -79, -42, -1, -11, -79, -27, -6, -2, -10, -53, -79, -57, -35, -35, -22, -35, 16, 32, 47, 44, 41, 41, -35, 15, 34, 30, 33, 54, -35, 17, 38, 42, 34, -9, -35, -112, -90, -90, -77, -90, -39, -21, -7, -7, -17, -11, -12, -90, -52, -17, -12, -17, -7, -18, -90, -38, -17, -13, -21, -64, -90, -116, 92, 114, 114, 127, 114, -102, -77, -64, -74, -66, -73, -60, 114, -90, -69, -65, -73, -116, 114, -90, -42, -45, -37, -41, -55, -42, -124, -41, -55, -41, -41, -51, -45, -46, -124, -56, -59, -40, -59, -124, -48, -45, -53, -53, -55, -56, -124, -92, -124, -58, -57, -44, -38, -39, -97, -57, -47, -58, -45, -48, 9, 25, 22, 30, 26, 12, 25, -4, -7, -13, 24, 33, 30, 26, 35, 41, 9, 36, 32, 26, 35, -54, -61, -48, -58, -50, -57, -44, -74, -53, -49, -57, -31, -29, -32, -34, -32, -48, -44, -32, -43, -42, 17, 19, 16, 14, 16, 0, 4, 16, 5, 6, 0, 3, 19, 2, 15, 5, 0, 10, 4, 16, 15, 0, 22, 19, 13, -2, 0, -3, -5, -3, -19, -15, -3, -14, -13, -19, -16, 0, -17, -4, -14, -19, -4, -17, -5, -13, -79, -77, -80, -82, -80, -96, -92, -80, -91, -90, -96, -83, -94, -93, -90, -83, -96, -76, -74, -93, -75, -86, -75, -83, -90, 35, 37, 34, 32, 34, 18, 22, 34, 23, 24, 18, 31, 20, 21, 24, 31, 18, 39, 28, 39, 31, 24};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final /* synthetic */ void onStart() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final /* synthetic */ void onStop() {
    }

    static {
        A0J = new String[]{"VjNTozFJBHBTAbZvfj55MfAwGP9LBSf6", "Pq0aBOwFzXTv3d8c4kUbGJ29Dl7JaeBe", "6Jh9GB1FdSmhvo4jirjJmKwQUVM2B32M", "TGGBgusTs1FvyAgmLwAY3Gsc6eBuJSRW", "x90wDNv6CtBtNBa5WCDyDNAaFj8t5cCY", "GDNjvFSJPJLifqCEdIwxfegvvEeKItWd", "ZGbO0A4ZRQBBFZeQfXm02pkO19XETszh", "zRbEM6nv1u3uOOYe"};
        A0E();
        A0K = C0911Fn.class.getSimpleName();
        A0L = AbstractC2386pv.A0B;
    }

    public C0911Fn(C2000jY r4, C0952Hc r5, InterfaceC2226nG r6, InterfaceC2461r9 r7, boolean r8) {
        super(r5);
        this.A08 = new C0914Fq(this);
        this.A07 = true;
        this.A01 = -1;
        this.A03 = true;
        this.A0A = r4;
        this.A0C = r6;
        this.A0D = r7;
        this.A0B = r5;
        if (r5.A0E() != null) goto L5;
        r5.A0F().AAZ();
    L5:
        this.A0F = A0F();
        if (AbstractC2206mw.A02(r5) == false) goto L8;
    L9:
        C0897Ey r3 = new C0897Ey(r5, this.A0F);
    L10:
        this.A0G = r3;
        this.A0H = A0C(r8);
        this.A09 = (LinearLayout) this.A0H;
        this.A09.setId(View.generateViewId());
        this.A0H.setListener(new C0913Fp(this));
        this.A0G.setBrowserNavigationListener(this.A0H.getBrowserNavigationListener());
        this.A0E = new C2592tG(r5, null, R.attr.progressBarStyleHorizontal);
        A0G();
        r4.A0B(this.A08);
        return;
    L8:
        if (r5.A0E() == null) goto L9;
        r3 = new C0897Ey(r5, r5.A0E(), this.A0F);
        goto L10
    }

    private InterfaceC2606tU A0C(boolean r5) {
        if (r5 == false) goto L6;
        return new F2(this.A0B, this.A0G, false);
    L6:
        return new F0(this.A0B, this.A0G);
    }

    public InterfaceC2601tP A0F() {
        return new C0912Fo(this);
    }

    public void A0G() {
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -2);
        r6.addRule(10);
        this.A09.setPadding(AbstractC2386pv.A0e, AbstractC2386pv.A0e, AbstractC2386pv.A0e, AbstractC2386pv.A0e);
        this.A0D.A4V(this.A09, r6);
        RelativeLayout.LayoutParams webViewParams = new RelativeLayout.LayoutParams(-1, -2);
        webViewParams.addRule(3, this.A09.getId());
        webViewParams.addRule(12);
        this.A0D.A4V(this.A0G, webViewParams);
        RelativeLayout.LayoutParams webViewParams2 = new RelativeLayout.LayoutParams(-1, A0L);
        webViewParams2.addRule(3, this.A09.getId());
        this.A0E.setProgress(0);
        this.A0D.A4V(this.A0E, webViewParams2);
    }

    public void A0H() {
        this.A0A.finish(1);
    }

    public void A0I() {
        A0J();
    }

    public final void A0J() {
        if (this.A04 != null) goto L6;
        return;
    L6:
        if (this.A05 != null) goto L8;
    L10:
        AudienceNetworkActivity r5 = this.A0A.A05();
        if (r5 != null) goto L13;
        return;
    L13:
        if (r5.isFinishing() == false) goto L15;
        return;
    L15:
        if (r5.isDestroyed() == true) goto L20;
        this.A05 = new DialogC2496ri(r5, this.A0B, this.A04, new C2234nO(this.A06, this.A0C));
        this.A05.show();
        return;
    L20:
        return;
    L8:
        if (this.A05.isShowing() == false) goto L10;
    }

    public void A0K(String r3) {
    }

    public void ABc(@Nullable Intent r10, Bundle r11, C2000jY r12) {
        if (this.A01 >= 0) goto L5;
        this.A01 = System.currentTimeMillis();
    L5:
        String r5 = A0D(WebmConstants.MkvEbmlElement.TIMESTAMP, 11, 36);
        String r6 = A0D(Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 11, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        String r3 = A0D(Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 10, 105);
        if (r11 != null) goto L11;
        this.A02 = r10.getStringExtra(r3);
        this.A06 = r10.getStringExtra(r6);
        String[] r4 = A0J;
        String r7 = r4[0];
        String r8 = r4[2];
        if (r7.charAt(28) != r8.charAt(28)) goto L10;
        A0J[5] = "h34ynCyxETZN0C4DuHOjqZ0ETc7IsjOt";
        this.A00 = r10.getLongExtra(r5, -1);
    L14:
        if (this.A02 == null) goto L23;
        String promoCode = this.A02;
    L16:
        this.A0H.setUrl(promoCode);
        this.A0G.loadUrl(promoCode);
        InterfaceC1642df r9 = this.A0B.A0F();
        String url = EnumC2301oW.A05.name();
        r9.A5F(url);
        String url2 = A0D(242, 10, 51);
        String r13 = r10.getStringExtra(url2);
        if (r13 != null) goto L19;
    L21:
        A0I();
        return;
    L19:
        if (r13.isEmpty() == true) goto L21;
        String url3 = A0D(Sdk.SDKError.Reason.EMBEDDED_BROWSER_INVALID_INDEX_VALUE, 22, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        String r14 = r10.getStringExtra(url3);
        String url4 = A0D(298, 25, 3);
        String r15 = r10.getStringExtra(url4);
        String url5 = A0D(277, 21, 80);
        String r16 = r10.getStringExtra(url5);
        String url6 = A0D(MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 25, 99);
        this.A04 = new C1762fd(r13, r14, r15, r16, r10.getStringExtra(url6));
        goto L21
    L23:
        promoCode = A0D(199, 11, 39);
        goto L16
    L10:
        throw new RuntimeException();
    L11:
        this.A02 = r11.getString(r3);
        this.A06 = r11.getString(r6);
        this.A00 = r11.getLong(r5, -1);
        goto L14
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AGG(boolean r6) {
        this.A0G.onPause();
        if (this.A03 == false) goto L8;
        this.A03 = false;
        C2595tJ r4 = new C2594tI(this.A0G.getFirstUrl()).A01(this.A00).A03(this.A01).A04(this.A0G.getResponseEndMs()).A00(this.A0G.getDomContentLoadedMs()).A05(this.A0G.getScrollReadyMs()).A02(this.A0G.getLoadFinishMs()).A06(System.currentTimeMillis()).A07();
        this.A0C.ABq(this.A06, r4.A02());
        if (BuildConfigApi.isDebug() == false) goto L9;
        String r3 = A0D(169, 30, 38) + System.currentTimeMillis() + A0D(149, 20, 20) + r4.A01 + A0D(53, 22, 86) + r4.A03 + A0D(75, 24, 83) + r4.A04 + A0D(0, 30, 42) + r4.A00 + A0D(99, 24, 127) + r4.A05 + A0D(30, 23, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE) + r4.A02 + A0D(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 26, 72) + r4.A06;
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AGq(boolean r3) {
        this.A0G.onResume();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AKE(Bundle r4) {
        r4.putString(A0D(Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 10, 105), this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public String getCurrentClientToken() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final boolean onActivityResult(int r3, int r4, Intent r5) {
        return false;
    }

    public void onDestroy() {
        this.A0B.A0F().A5E(EnumC2301oW.A05.name());
        DialogC2496ri dialog = this.A05;
        if (dialog == null) goto L5;
        dialog.A0C();
        this.A05 = null;
    L5:
        this.A0A.A0C(this.A08);
        AbstractC2615td.A03(this.A0G);
        this.A0G.destroy();
    }

    public void setListener(InterfaceC2461r9 r3) {
    }
}
