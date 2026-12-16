package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2581t5 extends ImageView {
    public Handler A00;
    public View.OnLayoutChangeListener A01;
    public ViewTreeObserver.OnScrollChangedListener A02;
    public ImageView A03;
    public boolean A04;
    public final View A05;
    public final NativeAdLayout A06;
    public final AbstractC1043Ks A07;
    public final C0952Hc A08;
    public final EnumC2439qn A09;
    public final InterfaceC2569st A0A;

    public static /* synthetic */ void A07(C2581t5 r3) {
        r3.A05();
    }

    public static /* synthetic */ void A08(C2581t5 r3) {
        r3.A05();
    }

    public C2581t5(C0952Hc r3, EnumC2571sv r4, AbstractC1043Ks r5, View r6, EnumC2439qn r7, NativeAdLayout r8, InterfaceC2569st r9) {
        super(r3);
        this.A05 = r6;
        this.A09 = r7;
        this.A08 = r3;
        this.A06 = r8;
        this.A0A = r9;
        this.A07 = r5;
        AbstractC2570su.A03(r3, r4);
        A02();
    }

    private int A00(Rect r3) {
        return this.A08.getResources().getDisplayMetrics().widthPixels - r3.left;
    }

    public static /* synthetic */ ImageView A01(C2581t5 r3) {
        return r3.A03;
    }

    private void A02() {
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-2, -2);
        this.A03 = new ImageView(this.A08);
        this.A03.setImageBitmap(AbstractC2440qo.A01(this.A09));
        this.A03.setLayoutParams(r3);
        this.A06.addView(this.A03);
        AbstractC2428qc.A0P(this.A03, 4);
        this.A03.setOnClickListener(new ViewOnClickListenerC2576t0(this));
        this.A00 = new Handler(Looper.getMainLooper());
        this.A01 = new ViewOnLayoutChangeListenerC2577t1(this);
        this.A02 = new ViewTreeObserverOnScrollChangedListenerC2578t2(this);
        this.A03.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC2580t4(this));
    }

    private void A03() {
        if (this.A01 == null) goto L6;
        this.A06.removeOnLayoutChangeListener(this.A01);
        this.A01 = null;
    L6:
        if (this.A02 == null) goto L9;
        this.A06.getViewTreeObserver().removeOnScrollChangedListener(this.A02);
        this.A02 = null;
        return;
    }

    private void A04() {
        this.A00.postDelayed(new RunnableC2579t3(this), this.A07.A2z());
    }

    private void A05() {
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) this.A03.getLayoutParams();
        Rect r4 = new Rect();
        this.A05.getGlobalVisibleRect(r4);
        Rect nativeAdLayoutLocation = new Rect();
        this.A06.getGlobalVisibleRect(nativeAdLayoutLocation);
        r3.leftMargin = r4.left - nativeAdLayoutLocation.left;
        r3.topMargin = r4.top - nativeAdLayoutLocation.top;
        if (r4.left <= (A00(nativeAdLayoutLocation) / 2)) goto L5;
        r3.leftMargin = (r3.leftMargin - this.A03.getWidth()) + this.A05.getWidth();
    L5:
        r3.topMargin += (this.A05.getHeight() - this.A03.getHeight()) / 2;
        this.A03.setLayoutParams(r3);
        AbstractC2428qc.A0P(this.A03, 0);
        this.A03.bringToFront();
        if (this.A04 == true) goto L9;
        this.A04 = true;
        A04();
        return;
    }

    private void A06(int r3, int r4) {
        AbstractC2428qc.A0P(this.A03, r3);
        AbstractC2428qc.A0P(this.A05, r4);
    }

    public final void A09() {
        A03();
        A06(8, 0);
        this.A00.removeCallbacksAndMessages(null);
        this.A04 = false;
    }

    public final void A0A() {
        A06(4, 4);
        this.A03.post(new RunnableC2575sz(this));
        if (this.A01 == null) goto L6;
        this.A06.addOnLayoutChangeListener(this.A01);
    L6:
        if (this.A02 == null) goto L9;
        this.A06.getViewTreeObserver().addOnScrollChangedListener(this.A02);
        return;
    }

    public final void A0B() {
        A06(4, 4);
        A05();
    }

    public final /* synthetic */ void A0C(View r3) {
        A03();
        this.A0A.AEX(r3);
    }

    public final /* synthetic */ void A0D(View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        A05();
    }
}
