package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2484rW extends RelativeLayout {
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public TextView A00;
    public final Button A01;
    public final Button A02;
    public final ImageView A03;
    public final LinearLayout A04;
    public final TextView A05;

    static {
        A08 = (int) (AbstractC2388px.A02 * 60.0f);
        A07 = (int) (AbstractC2388px.A02 * 8.0f);
        A09 = (int) (AbstractC2388px.A02 * 16.0f);
        A0A = (int) (AbstractC2388px.A02 * 24.0f);
        A06 = (int) (AbstractC2388px.A02 * 12.0f);
    }

    public C2484rW(C0952Hc r10, int r11, int r12, String r13, String r14, String r15, String r16, Bitmap r17) {
        super(r10);
        this.A05 = new TextView(r10);
        this.A02 = new Button(r10);
        this.A01 = new Button(r10);
        this.A03 = new ImageView(r10);
        this.A04 = new LinearLayout(r10);
        if (TextUtils.isEmpty(r14) == true) goto L5;
        this.A00 = new TextView(r10);
    L5:
        this.A05.setText(r13);
        this.A05.setTextColor(r11);
        AbstractC2428qc.A0b(this.A05, true, 20);
        if (this.A00 == null) goto L8;
        this.A00.setText(r14);
        this.A00.setTextColor(r11);
        AbstractC2428qc.A0b(this.A00, false, 18);
    L8:
        this.A03.setImageBitmap(r17);
        this.A03.setColorFilter(r11);
        this.A02.setText(r15);
        AbstractC2428qc.A0b(this.A02, true, 18);
        this.A02.setAllCaps(true);
        this.A02.setTextColor(r12);
        this.A02.setPadding(A06, A06, A06, A06);
        this.A01.setText(r16);
        AbstractC2428qc.A0b(this.A01, true, 18);
        this.A01.setAllCaps(true);
        this.A01.setTextColor(r11);
        this.A01.setPadding(A06, A06, A06, A06);
        int r3 = AbstractC1843gx.A02(r12, 20);
        AbstractC2428qc.A0R(this.A02, r11, A07);
        AbstractC2428qc.A0R(this.A01, r3, A07);
        A00();
        setGravity(17);
    }

    private void A00() {
        setPadding(A0A, A0A, A0A, A0A);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        this.A04.setOrientation(1);
        this.A04.setGravity(14);
        addView(this.A04, r3);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(A08, A08);
        r4.setMargins(0, 0, 0, A09);
        r4.gravity = 1;
        this.A04.addView(this.A03, r4);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-1, -2);
        r5.setMargins(0, 0, 0, A09 / 2);
        this.A05.setGravity(17);
        this.A04.addView(this.A05, r5);
        if (this.A00 == null) goto L5;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, -2);
        r6.setMargins(0, 0, 0, A09);
        this.A00.setGravity(17);
        this.A04.addView(this.A00, r6);
    L5:
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-1, -2);
        r7.setMargins(0, 0, 0, A09);
        this.A04.addView(this.A02, r7);
        this.A04.addView(this.A01, r7);
    }
}
