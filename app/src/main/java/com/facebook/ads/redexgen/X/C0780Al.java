package com.facebook.ads.redexgen.X;

import android.R;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0780Al extends RelativeLayout implements InterfaceC1657dv {
    public static byte[] A0B;
    public static String[] A0C;
    public static final int A0D = 0;
    public int A00;
    public int A01;
    public ObjectAnimator A02;
    public C0798Bd A03;
    public boolean A04;
    public boolean A05;
    public final ProgressBar A06;
    public final AbstractC2174mQ A07;
    public final AbstractC2174mQ A08;
    public final AbstractC2174mQ A09;
    public final AbstractC2174mQ A0A;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 20);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A0B = new byte[]{-71, -69, -72, -80, -69, -82, -68, -68};
    }

    static {
        A0C = new String[]{"kQ", "Hq", "OjgwQqPrmANjyfbphJ39Mu61StzsnX", "ENHlAXCFtvifbfpvqNNdhmMf2tSqJsHo", "jqwCZFsclm8lKMB7op", "K89S7l71J8gMFKO9TsoXH7DZJ5zzjbee", "9i4hb0lNaQ8A7VlgsO2M315Ld", "BIioCxLzD8LCeZg"};
        A03();
        A0D = AbstractC2386pv.A0K;
    }

    public C0780Al(C0952Hc r7, int r8) {
        this(r7, A0D, -12549889, 0, r8);
    }

    public C0780Al(C0952Hc r6, int r7, int r8, int r9, int r10) {
        super(r6);
        this.A04 = false;
        this.A01 = -1;
        this.A05 = true;
        this.A0A = new C06554z(this);
        this.A08 = new C06544y(this);
        this.A09 = new C06534x(this);
        this.A07 = new C06524w(this);
        this.A00 = r10;
        this.A06 = new ProgressBar(r6, null, R.attr.progressBarStyleHorizontal);
        A0A(r8, r9, false);
        this.A06.setMax(10000);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, r7);
        addView(this.A06, r3);
    }

    public static /* synthetic */ C0798Bd A00(C0780Al r3) {
        return r3.A03;
    }

    private void A02() {
        if (this.A02 == null) goto L6;
        this.A02.cancel();
        this.A02.setTarget(null);
        this.A02 = null;
        this.A06.clearAnimation();
        return;
    }

    public static /* synthetic */ void A04(C0780Al r3) {
        r3.A02();
    }

    public static /* synthetic */ boolean A05(C0780Al r3) {
        return r3.A05;
    }

    public final void A06() {
        A02();
        String r3 = A01(0, 8, 53);
        this.A02 = ObjectAnimator.ofInt(this.A06, r3, new int[]{0, 0});
        this.A02.setDuration(0);
        this.A02.setInterpolator(new LinearInterpolator());
        this.A02.start();
        this.A01 = -1;
    }

    public final void A07() {
        A02();
        this.A04 = true;
        this.A03 = null;
    }

    public final void A08() {
        A02();
    }

    public final void A09(int r8) {
        if (this.A04 == false) goto L5;
        return;
    L5:
        A02();
        if (A0C[3].charAt(2) == '7') goto L27;
        String[] r3 = A0C;
        r3[2] = "yedT1VOxRsFXzyFrRMoEWNeYHyjr2k";
        r3[7] = "ZZEnXydL5Apwe4z";
        int duration = this.A00;
        if (duration <= 0) goto L23;
        int r4 = (r8 * 10000) / duration;
    L10:
        int progress = this.A01;
        if (progress >= r4) goto L13;
        if (duration <= r8) goto L13;
        ProgressBar r6 = this.A06;
        int progress2 = this.A01;
        this.A02 = ObjectAnimator.ofInt(r6, A01(0, 8, 53), new int[]{progress2, r4});
        this.A02.setDuration(Math.min(250, duration - r8));
        this.A02.setInterpolator(new LinearInterpolator());
        this.A02.start();
        this.A01 = r4;
        return;
    L13:
        int progress3 = this.A00;
        if (progress3 == (-1)) goto L28;
        int r5 = this.A06.getProgress();
        int progress4 = A0C[5].charAt(17);
        if (progress4 == 55) goto L21;
        A0C[5] = "BPpXZJNGY8Y3FUuotYxOER1m1YlSVT68";
        if (r5 >= 10000) goto L29;
    L19:
        this.A06.setProgress(10000);
        return;
    L29:
        return;
    L21:
        if (r5 < 10000) goto L19;
        return;
    L28:
        return;
    L23:
        r4 = 0;
        goto L10
    L27:
        throw new RuntimeException();
    }

    public final void A0A(int r8, int r9, boolean r10) {
        GradientDrawable r6 = new GradientDrawable();
        r6.setColor(r9);
        GradientDrawable r4 = new GradientDrawable();
        r4.setColor(r8);
        GradientDrawable r5 = new GradientDrawable();
        if (r10 == false) goto L5;
        r6.setCornerRadius(40.0f);
        r4.setCornerRadius(40.0f);
        r5.setCornerRadius(40.0f);
    L5:
        LayerDrawable r3 = new LayerDrawable(new Drawable[]{r6, r5, new ScaleDrawable(r4, 8388611, 1.0f, -1.0f)});
        r3.setId(0, R.id.background);
        r3.setId(1, R.id.secondaryProgress);
        r3.setId(2, R.id.progress);
        this.A06.setProgressDrawable(r3);
    }

    public final void A0B(boolean r9) {
        if (this.A03 != null) goto L5;
        return;
    L5:
        A02();
        int r7 = this.A03.getCurrentPositionInMillis();
        int position = this.A00;
        if (position != (-1)) goto L20;
        int r6 = this.A03.getDuration();
    L8:
        if (r6 <= 0) goto L19;
        int progress = (r7 * 10000) / r6;
    L10:
        int position2 = this.A01;
        if (position2 >= progress) goto L13;
        if (r6 <= r7) goto L13;
        if (r9 == false) goto L25;
        ProgressBar r5 = this.A06;
        int position3 = this.A01;
        this.A02 = ObjectAnimator.ofInt(r5, A01(0, 8, 53), new int[]{position3, progress});
        ObjectAnimator r3 = this.A02;
        int position4 = Math.min(250, r6 - r7);
        r3.setDuration(position4);
        this.A02.setInterpolator(new LinearInterpolator());
        this.A02.start();
    L23:
        this.A01 = progress;
        return;
    L25:
        this.A06.setProgress(progress);
    L13:
        int position5 = this.A00;
        if (position5 == (-1)) goto L26;
        int position6 = this.A06.getProgress();
        if (position6 >= 10000) goto L27;
        this.A06.setProgress(10000);
        return;
    L27:
        return;
    L26:
        return;
    L19:
        progress = 0;
        goto L10
    L20:
        r6 = this.A00;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1657dv
    public final void ABd(C0798Bd r5) {
        this.A03 = r5;
        r5.getEventBus().A03(new AbstractC2174mQ[]{this.A08, this.A09, this.A0A, this.A07});
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1657dv
    public final void ALq(C0798Bd r5) {
        if (r5 == null) goto L4;
        r5.getEventBus().A04(new AbstractC2174mQ[]{this.A0A, this.A09, this.A08, this.A07});
    L4:
        this.A03 = null;
    }

    public int getCustomDuration() {
        return this.A00;
    }

    public void setCustomDuration(int r3) {
        this.A00 = r3;
    }

    public void setShouldClearAnimationWhenVideoCompleted(boolean r3) {
        this.A05 = r3;
    }
}
