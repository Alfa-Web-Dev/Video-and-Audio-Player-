package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import androidx.media3.common.C;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.77, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AnonymousClass77 extends C0911Fn implements View.OnClickListener, View.OnTouchListener {
    public static int A09;
    public static int A0A;
    public static int A0B;
    public static int A0C;
    public static int A0D;
    public static byte[] A0E;
    public static String[] A0F;
    public int A00;
    public int A01;
    public C2234nO A02;
    public boolean A03;
    public final int A04;
    public final Handler A05;
    public final InputMethodManager A06;
    public final Runnable A07;
    public final String A08;

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0E, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 39);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        A0E = new byte[]{18, 29, 24, 18, 26, 46, 2, 30, 4, 3, 18, 20, 50, 62, 60, 127, 55, 48, 50, 52, 51, 62, 62, 58, 127, 48, 53, 34, 127, 51, 48, 63, 63, 52, 35, 127, 50, 61, 56, 50, 58, 52, 53, 46, 34, 32, 99, 43, 44, 46, 40, 47, 34, 34, 38, 99, 44, 41, 62, 99, 36, 35, 57, 40, 63, 62, 57, 36, 57, 36, 44, 33, 99, 46, 33, 36, 46, 38, 40, 41, 91, 87, 85, 22, 94, 89, 91, 93, 90, 87, 87, 83, 22, 89, 92, 75, 22, 86, 89, 76, 81, 78, 93, 22, 89, 92, 103, 91, 84, 81, 91, 83, 88, 95, 65, 68, 69, 110, 92, 84, 69, 89, 94, 85, 4, 2, 20, 3, 46, 19, 4, 23, 23, 20, 3, 20, 21, 46, 18, 29, 24, 18, 26, 46, 24, 16, 19, 46, 18, 29, 24, 18, 26, 2, 20, 18, 4, 19, 62, 3, 20, 7, 7, 4, 19, 4, 5, 62, 2, 13, 8, 2, 10, 62, 8, 0, 3, 62, 21, 24, 17, 8, 15, 6};
    }

    static {
        A0F = new String[]{"vfTLnFhfSR04yeCwpvXggcuo0R5", "ZWqkUfXAT4shJrSnLwE7AR", "uDvCFU1cpeIDU20c5XpSWP5NsJK", "LZCc6xsCgIvsqlWtLYm2xpoo9wVjlUK6", "XWtwisYBczvYKAmZU1o9rLXCsVE6mj6U", "L5HF9ROWNN8fhzCl", "opMnHAf4pzNwIHSRqseTLBuOcV2JnA3E", "J4YnYXEx7z1RD4kZFuYo5ZRCwoH6qkZ0"};
        A09();
        A0B = 450;
        A09 = 500;
        A0A = 50;
        A0D = 450;
        A0C = BuildConfig.VERSION_CODE;
    }

    public AnonymousClass77(C2000jY r8, C0952Hc r9, InterfaceC2226nG r10, InterfaceC2461r9 r11, String r12, int r13) {
        super(r8, r9, r10, r11, false);
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = false;
        this.A07 = new RunnableC2464rC(this);
        this.A08 = r12;
        this.A05 = new Handler(Looper.getMainLooper());
        this.A06 = (InputMethodManager) r9.getSystemService(A05(Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 12, 22));
        this.A04 = r13;
    }

    public static /* synthetic */ int A00(AnonymousClass77 r3) {
        return r3.A04;
    }

    public static /* synthetic */ int A01(AnonymousClass77 r3) {
        return r3.A00;
    }

    public static /* synthetic */ int A02(AnonymousClass77 r3) {
        int r4 = r3.A00;
        r3.A00 = r4 + 1;
        return r4;
    }

    public static /* synthetic */ Handler A03(AnonymousClass77 r3) {
        return r3.A05;
    }

    public static /* synthetic */ Runnable A04(AnonymousClass77 r3) {
        return r3.A07;
    }

    private void A06() {
        AbstractC2428qc.A0O(this, C.ENCODING_PCM_32BIT_BIG_ENDIAN);
    }

    private void A07() {
        if (this.A08 != null) goto L6;
        return;
    L6:
        if (AdPlacementType.BANNER.name().equals(this.A08) == false) goto L10;
        this.A0A.A0F(A05(12, 31, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), null);
        return;
    L10:
        if (AdPlacementType.NATIVE.name().equals(this.A08) == false) goto L12;
        this.A0A.A0F(A05(80, 32, 31), null);
        return;
    L12:
        String r5 = AdPlacementType.INTERSTITIAL.name();
        String r4 = this.A08;
        if (A0F[4].charAt(16) == 's') goto L26;
        String[] r3 = A0F;
        r3[2] = "8IzRIUJb9efYPKAtJhwGPycbwOZ";
        r3[0] = "TYtUym7r2NCZhHy5XAtvyYbKtYz";
        if (r5.equals(r4) == false) goto L17;
        this.A0A.A0F(A05(43, 37, 106), null);
        return;
    L17:
        AdPlacementType r6 = AdPlacementType.REWARDED_VIDEO;
        if (A0F[1].length() == 22) goto L22;
        A0F[4] = "SFf1ftnlqD0kN47UujIaTMcIpRdH9pNa";
        if (r6.name().equals(this.A08) == false) goto L29;
    L21:
        this.A0A.A0F(EnumC1651dp.A04.A03(), null);
        return;
    L29:
        return;
    L22:
        A0F[5] = "xl3LAAZMJtlBjKhfgYaNvWZdB";
        if (r6.name().equals(this.A08) == true) goto L21;
        return;
    L26:
        throw new RuntimeException();
    }

    private void A08() {
        AbstractC2428qc.A0O(this, 0);
    }

    public static /* synthetic */ void A0A(AnonymousClass77 r3) {
        r3.A06();
    }

    public static /* synthetic */ boolean A0B(View r3, MotionEvent r4) {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.C0911Fn
    public final InterfaceC2601tP A0F() {
        return new C0915Fr(this);
    }

    @Override // com.facebook.ads.redexgen.X.C0911Fn
    public final void A0G() {
        AbstractC2428qc.A0O(this, C.ENCODING_PCM_32BIT_BIG_ENDIAN);
        setPadding(getResources().getConfiguration().orientation);
        GradientDrawable r5 = new GradientDrawable();
        r5.setCornerRadii(new float[]{A0A, A0A, A0A, A0A, 0.0f, 0.0f, 0.0f, 0.0f});
        r5.setColor(-1);
        this.A09.setBackground(r5);
        this.A09.setOnTouchListener(new ViewOnTouchListenerC2463rB());
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(10);
        addView(this.A09, r3);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -2);
        r4.addRule(3, this.A09.getId());
        r4.addRule(12);
        this.A0G.setBackgroundColor(-1);
        addView(this.A0G, r4);
        this.A0G.setOnTouchListener(this);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, (int) (C0911Fn.A0L * AbstractC2388px.A02));
        r6.addRule(3, this.A09.getId());
        this.A0E.setProgress(0);
        addView(this.A0E, r6);
        A06();
        this.A0D.A4V(this, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.C0911Fn
    public final void A0H() {
        A08();
        this.A0A.A05().overridePendingTransition(0, 0);
        TranslateAnimation r3 = new TranslateAnimation(0.0f, 0.0f, 0.0f, Resources.getSystem().getDisplayMetrics().heightPixels);
        r3.setDuration(A09);
        r3.setFillAfter(true);
        r3.setAnimationListener(new AnimationAnimationListenerC2466rE(this));
        startAnimation(r3);
    }

    @Override // com.facebook.ads.redexgen.X.C0911Fn
    public final void A0I() {
    }

    @Override // com.facebook.ads.redexgen.X.C0911Fn
    public final void A0K(String r5) {
        if (this.A04 > 0) goto L5;
        return;
    L5:
        if (this.A03 == true) goto L14;
        this.A03 = true;
        this.A05.removeCallbacksAndMessages(null);
        Map<String, String> r3 = new C2620ti().A05(null).A04(null).A07();
        r3.put(A05(0, 12, 86), r5);
        if (this.A02 == null) goto L9;
        this.A02.A04(EnumC2233nN.A0J, r3);
    L9:
        A07();
        this.A0C.ACA(this.A06, r3);
        if (C2205mv.A2W(this.A0B) == false) goto L15;
        HashMap r4 = new HashMap();
        r4.put(MB.A04, Boolean.TRUE.toString());
        r4.put(MB.A05, Boolean.TRUE.toString());
        r4.put(MB.A06, Boolean.TRUE.toString());
        this.A0C.ACb(this.A06, r4);
        return;
    L15:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C0911Fn, com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void ABc(Intent r4, Bundle r5, C2000jY r6) {
        super.ABc(r4, r5, r6);
        this.A02 = new C2234nO(this.A06, this.A0C);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A08();
        TranslateAnimation r3 = new TranslateAnimation(0.0f, 0.0f, Resources.getSystem().getDisplayMetrics().heightPixels, 0.0f);
        r3.setDuration(A0B);
        r3.setFillAfter(true);
        r3.setAnimationListener(new AnimationAnimationListenerC2465rD(this));
        startAnimation(r3);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        A0H();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r3) {
        super.onConfigurationChanged(r3);
        setPadding(r3.orientation);
    }

    @Override // com.facebook.ads.redexgen.X.C0911Fn, com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void onDestroy() {
        super.onDestroy();
        this.A05.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r5, MotionEvent r6) {
        switch(r6.getActionMasked()) {
            case 0: goto L13;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        int r3 = this.A01;
        String[] r4 = A0F;
        String r7 = r4[7];
        String r8 = r4[6];
        if (r7.charAt(9) != r8.charAt(9)) goto L9;
        A0F[4] = "Huh8TFUZudwEPF459QqvFaUogfM154L9";
        this.A01 = r3 + 1;
        if (this.A01 < 5) goto L27;
        A0K(A05(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 30, 86));
        return false;
    L27:
        return false;
    L9:
        throw new RuntimeException();
    L13:
        InputMethodManager r9 = this.A06;
        if (A0F[3].charAt(27) == 'j') goto L21;
        A0F[3] = "Hgev4doSvbcbElmdNlOVsn7Rf5RjbGzx";
        if (r9 == null) goto L29;
    L17:
        InputMethodManager r10 = this.A06;
        if (A0F[1].length() != 22) goto L20;
        A0F[4] = "madM7u7tjAexKCWlkxQmLTMOJOLS0YZT";
        if (r10.isAcceptingText() == false) goto L31;
        A0K(A05(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 30, 70));
        return false;
    L31:
        return false;
    L20:
        throw new RuntimeException();
    L29:
        return false;
    L21:
        String[] r11 = A0F;
        r11[2] = "qGqyMKbBFDFRjfgCXxgALDISrIL";
        r11[0] = "EN7i1IUPYbUCnP9fW5N1h9YqXh6";
        if (r9 != null) goto L17;
        return false;
    }

    private void setPadding(int r3) {
        if (r3 != 2) goto L6;
        setPadding(0, A0C, 0, 0);
        return;
    L6:
        setPadding(0, A0D, 0, 0);
    }
}
