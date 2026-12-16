package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.s6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2520s6 extends FrameLayout {
    public static byte[] A03;
    public static String[] A04;
    public RelativeLayout A00;
    public ScrollView A01;
    public final C0952Hc A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 100);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        String[] r3 = A04;
        String r4 = r3[2];
        String r5 = r3[5];
        if (r4.length() == r5.length()) goto L7;
        A04[7] = "Fsa7sVeYscHWL4B1dw";
        A03 = new byte[]{7, 59, 54, 115, 18, 55, 115, 58, 32, 115, 59, 58, 55, 55, 54, 61, 80, 107, 97, 106};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"8g7rUDJr7O6IssAOltSex8KkgF4sYvfR", "OXGx65XQ4ZrIEK5TI7fivB7JI6XLFZVF", "163Q583oT81", "waeTQCpFOxHSYLVsoIAnuWvTxf8feInx", "qE6lOCp7JAI3EizzryOpuy2l8uSAI7El", "ZZuHIFUBfFeIEz32hbSx5WMxPJIm13l", "tJxhsqv5dHN5GfDg5MJDOa7xX22O9yYc", "OnQc0jkEhDJNrmKL7G"};
        A04();
    }

    public C2520s6(C0952Hc r3) {
        super(r3);
        this.A02 = r3;
        this.A02.A0F().ABm();
        A03();
        A02();
    }

    private void A01() {
        AbstractC2428qc.A0J(this);
        AbstractC2428qc.A0K(this);
    }

    private void A02() {
        this.A00.removeAllViews();
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(13);
        this.A00.addView(getAdHideView(), r3);
        AbstractC2428qc.A0X(this.A00);
        this.A01.fullScroll(33);
    }

    private void A03() {
        this.A01 = new ScrollView(this.A02);
        this.A01.setFillViewport(true);
        AbstractC2428qc.A0O(this.A01, -218103809);
        this.A00 = new RelativeLayout(this.A02);
        this.A00.setPadding(AbstractC2386pv.A0X, AbstractC2386pv.A0X, AbstractC2386pv.A0X, AbstractC2386pv.A0X);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -2);
        this.A01.addView(this.A00, r3);
        ScrollView r4 = this.A01;
        FrameLayout.LayoutParams mainLayoutParams = new FrameLayout.LayoutParams(-1, -1);
        addView(r4, mainLayoutParams);
    }

    public final /* synthetic */ void A05(C2530sG r3, View r4) {
        this.A02.A0F().ABn();
        r3.A01();
        A01();
    }

    private LinearLayout getAdHideView() {
        LinearLayout r7 = new LinearLayout(this.A02);
        r7.setOrientation(1);
        TextView r6 = new TextView(this.A02);
        AbstractC2428qc.A0b(r6, true, 20);
        r6.setTextColor(-14934495);
        r6.setText(A00(0, 16, 55));
        r6.setGravity(17);
        LinearLayout.LayoutParams undoAdHideParams = new LinearLayout.LayoutParams(-2, -2);
        undoAdHideParams.setMargins(AbstractC2386pv.A00, AbstractC2386pv.A00, AbstractC2386pv.A00, AbstractC2386pv.A0A);
        final C2530sG r3 = new C2530sG(this.A02);
        r3.setData(A00(16, 4, 97), null);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -2);
        r4.gravity = 17;
        r3.setOnClickListener(new ViewOnClickListenerC2518s4(this, r3));
        r7.addView(r6, undoAdHideParams);
        r7.addView(r3, r4);
        return r7;
    }
}
