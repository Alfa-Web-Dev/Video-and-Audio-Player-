package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1661dz extends RelativeLayout {
    public static String[] A04;
    public static final int A05 = 0;
    public int A00;
    public C5A A01;
    public WeakReference<InterfaceC1662e0> A02;
    public final InterfaceC1535bw A03;

    static {
        A04 = new String[]{"Z7YDROQZDOzGgLZ6JRzm0VB6SZj4zDor", "PEDxZ1hmcJv2HtokqPZuboN03zqPqfuu", "ZN3aiXgGzfL", "UoQOzdqMFdmvRVk6jZTbQbhJ01APWmUd", "BWydKlRDXGFiivyHlYlBLR13h8bygoZy", "calSGpe10AH6YV6oPZJsWkhcYoOFDSm8", "CqyCvSup05V", "6oqVw1T1HmkJfSZKyFG8rr7XXeYSScI0"};
        A05 = (int) (AbstractC2388px.A02 * 4.0f);
    }

    public C1661dz(C0952Hc r4, InterfaceC1535bw r5) {
        super(r4);
        this.A00 = 0;
        this.A03 = r5;
        AbstractC2428qc.A0K((View) this.A03);
        addView(this.A03.getView(), new RelativeLayout.LayoutParams(-1, -1));
    }

    private void A00(AnimatorSet r4, final int r5, final boolean r6) {
        ValueAnimator r3 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r3.addUpdateListener(new C1665e3(this, r6, r5));
        r4.playTogether(new Animator[]{r3});
    }

    public final void A01(AnimatorSet r4, boolean r5) {
        if (r5 == false) goto L8;
        this.A03.getView().setClipToOutline(true);
        C1664e2 r3 = new C1664e2(this);
        this.A03.getView().setOutlineProvider(r3);
        if (this.A01 == null) goto L6;
        this.A01.setClipToOutline(true);
        this.A01.setOutlineProvider(r3);
    L6:
        A00(r4, A05, true);
        return;
    L8:
        this.A03.getView().setClipToOutline(false);
        this.A03.getView().setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        if (this.A01 == null) goto L11;
        this.A01.setClipToOutline(false);
        this.A01.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
    L11:
        A00(r4, this.A00, false);
    }

    public final void A02(BO r3) {
        addView(r3, new RelativeLayout.LayoutParams(-1, -1));
        this.A01 = (C5A) r3;
    }

    public final void A03(BO r3) {
        AbstractC2428qc.A0K(r3);
        this.A01 = null;
    }

    public final /* synthetic */ void A04(boolean r6, int r7, ValueAnimator r8) {
        float r4 = ((Float) r8.getAnimatedValue()).floatValue();
        if (r6 == false) goto L6;
    L4:
        float interpolatedTime = r7;
        this.A00 = (int) (interpolatedTime * r4);
        requestLayout();
        return;
    L6:
        String[] r3 = A04;
        if (r3[5].charAt(24) == r3[4].charAt(24)) goto L10;
        A04[1] = "wCqIAiIIVzI7O3YweFiI0wV5bXgPpHOB";
        r4 = 1.0f - r4;
        goto L4
    L10:
        throw new RuntimeException();
    }

    public final boolean A05() {
        return this.A03.AAV();
    }

    public int getCurrentPosition() {
        return this.A03.getCurrentPosition();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
        ((View) this.A03).layout(this.A00, this.A00, getWidth() - this.A00, getHeight() - this.A00);
        if (this.A01 == null) goto L6;
        this.A01.layout(this.A00, this.A00, getWidth() - this.A00, getHeight() - this.A00);
        return;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int r12, int r13) {
        boolean r10 = false;
        int heightSpecSize = this.A03.getVideoWidth() + (this.A00 * 2);
        int heightSpecMode = this.A03.getVideoHeight() + (this.A00 * 2);
        int height = getDefaultSize(heightSpecSize, r12);
        int widthSpecMode = getDefaultSize(heightSpecMode, r13);
        if (heightSpecSize <= 0) goto L13;
        if (heightSpecMode <= 0) goto L13;
        r10 = true;
        int widthSpecSize = View.MeasureSpec.getMode(r12);
        String[] r3 = A04;
        String r4 = r3[5];
        String r5 = r3[4];
        int mVideoWidth = r4.charAt(24);
        if (mVideoWidth == r5.charAt(24)) goto L55;
        A04[1] = "CDDJeYuNvDEJubiWpvjZnzRFdpaPIWUA";
        int width = View.MeasureSpec.getSize(r12);
        int mVideoHeight = View.MeasureSpec.getMode(r13);
        int mVideoWidth2 = View.MeasureSpec.getSize(r13);
        if (widthSpecSize != 1073741824) goto L33;
        if (mVideoHeight != 1073741824) goto L33;
        height = width;
        widthSpecMode = mVideoWidth2;
        int mVideoWidth3 = heightSpecSize * widthSpecMode;
        if (mVideoWidth3 >= (height * heightSpecMode)) goto L25;
        height = (widthSpecMode * heightSpecSize) / heightSpecMode;
        goto L13
    L25:
        int r6 = heightSpecSize * widthSpecMode;
        int width2 = height * heightSpecMode;
        int mVideoWidth4 = A04[3].charAt(9);
        if (mVideoWidth4 == 104) goto L30;
        A04[3] = "fC7LLJ1Dm89Wzyv9Y7CU7RKyEHK0kUw2";
        if (r6 <= width2) goto L13;
    L29:
        widthSpecMode = (height * heightSpecMode) / heightSpecSize;
        goto L13
    L30:
        if (r6 <= width2) goto L13;
    L33:
        if (widthSpecSize != 1073741824) goto L38;
        height = width;
        widthSpecMode = (height * heightSpecMode) / heightSpecSize;
        if (mVideoHeight != Integer.MIN_VALUE) goto L13;
        if (widthSpecMode <= mVideoWidth2) goto L13;
        widthSpecMode = mVideoWidth2;
        goto L13
    L38:
        if (mVideoHeight != 1073741824) goto L47;
        widthSpecMode = mVideoWidth2;
        height = (widthSpecMode * heightSpecSize) / heightSpecMode;
        String[] r7 = A04;
        String r8 = r7[7];
        String r9 = r7[0];
        int mVideoWidth5 = r8.charAt(1);
        if (mVideoWidth5 == r9.charAt(1)) goto L45;
        String[] r11 = A04;
        r11[7] = "6OY3VkVRTo9gTvB5T4EFQBtDC7FaIDf0";
        r11[0] = "lXHmnICBdoyL7DjWTMRRGmshSxtLnfI6";
        if (widthSpecSize != Integer.MIN_VALUE) goto L13;
    L43:
        if (height <= width) goto L13;
        height = width;
        goto L13
    L45:
        if (widthSpecSize != Integer.MIN_VALUE) goto L13;
    L47:
        height = heightSpecSize;
        widthSpecMode = heightSpecMode;
        if (mVideoHeight != Integer.MIN_VALUE) goto L51;
        if (widthSpecMode <= mVideoWidth2) goto L51;
        widthSpecMode = mVideoWidth2;
        height = (widthSpecMode * heightSpecSize) / heightSpecMode;
    L51:
        if (widthSpecSize != Integer.MIN_VALUE) goto L13;
        if (height <= width) goto L13;
        height = width;
        widthSpecMode = (height * heightSpecMode) / heightSpecSize;
        goto L13
    L55:
        throw new RuntimeException();
    L13:
        setMeasuredDimension(height, widthSpecMode);
        int mVideoWidth6 = A04[3].charAt(9);
        if (mVideoWidth6 == 104) goto L23;
        A04[1] = "jUvlMuc6V7f2FSIr4bukaecFyxTPY1HC";
        if (r10 == true) goto L18;
        return;
    L18:
        if (this.A02 != null) goto L20;
        return;
    L20:
        if (this.A02.get() == null) goto L58;
        this.A02.get().AHe();
        return;
    L58:
        return;
    L23:
        if (r10 == true) goto L18;
    }

    public void setRoundedCornersVideoStyle(float r3) {
        this.A03.getView().setClipToOutline(true);
        C1663e1 r4 = new C1663e1(this, r3);
        this.A03.getView().setOutlineProvider(r4);
    }

    public void setViewImplInflationListener(InterfaceC1662e0 r3) {
        this.A02 = new WeakReference(r3);
    }
}
