package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.u6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2643u6 extends RelativeLayout {
    public static byte[] A0E;
    public static String[] A0F;
    public static final int A0G = 0;
    public AnimatorSet A00;
    public AnimatorSet A01;
    public AnimatorSet A02;
    public LinearLayout A03;
    public C2597tL A04;
    public C0897Ey A05;
    public final int A06;
    public final int A07;
    public final View A08;
    public final AbstractC1703ef A09;
    public final C1832gm A0A;
    public final C0952Hc A0B;
    public final InterfaceC2461r9 A0C;
    public final ViewOnClickListenerC0878Ef A0D;

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0E, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 98);
        if (A0F[6].length() != 22) goto L8;
        String[] r8 = A0F;
        r8[3] = "C1U42TeYYRv8UUijKyPrgKUlfuJFYA";
        r8[2] = "qV7bTYhnTcwD5gFaBTDI3yjUAX8xNfo";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A08() {
        A0E = new byte[]{46};
    }

    static {
        A0F = new String[]{"xsUPlRCeoLzFC37Rq9JMYM7iX3bsuHdB", "3os6lxnFhvXdiVl0rZV65lsnKU3KSEIH", "ehKf7VVuykQdHVllv8tSrtO9VjF0epQ", "VVWHKhRNuaENvRDFoieWRKQbXxG1K5", "M1KEsMQqNwIwnMwtqrKXMAaQG3BWXTOc", "sIunNAxWwMAB0c9J35TP00", "CEIZkjvXEhXRbrbOcit70U", "cg6HBKkblrHzWPkAjyZy4maowCBLS0aI"};
        A08();
        A0G = AbstractC2386pv.A02;
    }

    public C2643u6(C0952Hc r3, InterfaceC2461r9 r4, int r5, AbstractC1703ef r6, ViewOnClickListenerC0878Ef r7, View r8) {
        super(r3);
        this.A0B = r3;
        this.A0C = r4;
        this.A09 = r6;
        this.A0D = r7;
        this.A08 = r8;
        if (getResources().getConfiguration().orientation != 1) goto L5;
        this.A02 = new AnimatorSet();
        this.A01 = new AnimatorSet();
        this.A00 = new AnimatorSet();
    L5:
        int r9 = (int) (r5 * AbstractC2388px.A02);
        this.A07 = r9;
        this.A06 = r9 - A0G;
        this.A0A = A02();
    }

    private LinearLayout A00() {
        this.A03 = new LinearLayout(this.A0B);
        this.A03.setOrientation(1);
        this.A03.addView(A01());
        C0880Eh r3 = new C0880Eh(this);
        if (AbstractC2206mw.A02(this.A0B) == false) goto L5;
    L6:
        C0897Ey r4 = new C0897Ey(this.A0B, r3);
    L7:
        this.A05 = r4;
        this.A03.addView(this.A05, new LinearLayout.LayoutParams(-1, -1));
        this.A05.loadUrl(((C07287u) this.A09).A0O().toString());
        return this.A03;
    L5:
        if (this.A0B.A0E() == null) goto L6;
        r4 = new C0897Ey(this.A0B, this.A0B.A0E(), r3);
        goto L7
    }

    private LinearLayout A01() {
        this.A04 = new C2597tL(this.A0B);
        this.A04.setGravity(17);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        r3.setMargins(AbstractC2386pv.A0H, 0, AbstractC2386pv.A0H, 0);
        this.A04.setLayoutParams(r3);
        LinearLayout r5 = new LinearLayout(this.A0B);
        r5.addView(this.A04);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -2);
        r4.setMargins(AbstractC2386pv.A0X, AbstractC2386pv.A0X, AbstractC2386pv.A0X, AbstractC2386pv.A0X);
        r5.setLayoutParams(r4);
        return r5;
    }

    private C1832gm A02() {
        C1832gm r3 = new C1832gm(this.A0B);
        r3.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        r3.setRadius(40.0f);
        r3.addView(A00());
        r3.setTranslationY(getResources().getDisplayMetrics().heightPixels);
        View r4 = new View(this.A0B);
        r4.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        r4.setBackgroundColor(0);
        r4.setOnClickListener(new ViewOnClickListenerC2642u5(this));
        r3.addView(r4);
        return r3;
    }

    public static /* synthetic */ InterfaceC2461r9 A03(C2643u6 r3) {
        return r3.A0C;
    }

    public static /* synthetic */ C2597tL A04(C2643u6 r3) {
        return r3.A04;
    }

    public static /* synthetic */ ViewOnClickListenerC0878Ef A05(C2643u6 r3) {
        return r3.A0D;
    }

    private void A07() {
        if (this.A02 == null) goto L6;
        this.A02.cancel();
        this.A02 = null;
    L6:
        if (this.A01 == null) goto L9;
        this.A01.cancel();
        this.A01 = null;
    L9:
        if (this.A00 == null) goto L12;
        this.A00.cancel();
        this.A00 = null;
        return;
    }

    private final void A09() {
        this.A08.setTranslationY(0.0f);
    }

    public final void A0A() {
        int r8 = getResources().getDisplayMetrics().heightPixels;
        C1832gm r5 = this.A0A;
        int screenHeight = this.A07;
        String r9 = A06(0, 1, 83);
        ObjectAnimator r7 = ObjectAnimator.ofFloat(r5, r9, new float[]{r8 - screenHeight});
        r7.setDuration(300);
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.A08, r9, new float[]{-this.A07});
        r6.setDuration(300);
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.A0A, r9, new float[]{r8 - this.A06});
        r10.setDuration(300);
        ObjectAnimator adDetailsViewDown = ObjectAnimator.ofFloat(this.A08, r9, new float[]{-this.A06});
        adDetailsViewDown.setDuration(300);
        if (this.A02 != null) goto L5;
        return;
    L5:
        if (this.A01 != null) goto L7;
        return;
    L7:
        if (this.A00 == null) goto L12;
        this.A02.setInterpolator(new AccelerateDecelerateInterpolator());
        this.A02.playTogether(new Animator[]{r7, r6});
        this.A01.playTogether(new Animator[]{r10, adDetailsViewDown});
        this.A00.playSequentially(new Animator[]{this.A02, this.A01});
        this.A00.start();
        return;
    }

    public final void A0B() {
        A07();
        this.A05.destroy();
        this.A0A.setVisibility(8);
        A09();
    }

    public final void A0C() {
        if (this.A02 == null) goto L6;
        this.A02.pause();
    L6:
        if (this.A01 == null) goto L9;
        this.A01.pause();
    L9:
        if (this.A00 == null) goto L12;
        this.A00.pause();
        return;
    }

    public final void A0D(int r5) {
        if (r5 != 2) goto L7;
        this.A0A.setVisibility(8);
        this.A08.setTranslationY(0.0f);
        A07();
        A09();
        return;
    L7:
        if (r5 != 1) goto L13;
        int r3 = getResources().getDisplayMetrics().heightPixels;
        this.A0A.setVisibility(0);
        C1832gm r4 = this.A0A;
        int screenHeight = this.A06;
        r4.setTranslationY(r3 - screenHeight);
        View r6 = this.A08;
        if (A0F[5].length() == 3) goto L12;
        A0F[6] = "IUUUFMkp7wD0AV6j7TnZYJ";
        int screenHeight2 = this.A06;
        r6.setTranslationY(-screenHeight2);
        return;
    L12:
        throw new RuntimeException();
    }

    public C1832gm getBrowserPeekView() {
        return this.A0A;
    }
}
