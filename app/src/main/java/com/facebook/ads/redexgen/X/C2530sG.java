package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2530sG extends LinearLayout {
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public boolean A00;
    public final ImageView A01;
    public final TextView A02;

    static {
        A04 = (int) (AbstractC2388px.A02 * 16.0f);
        A05 = (int) (AbstractC2388px.A02 * 12.0f);
        A06 = (int) (AbstractC2388px.A02 * 12.0f);
        A03 = (int) (AbstractC2388px.A02 * 16.0f);
    }

    public C2530sG(C0952Hc r5) {
        super(r5);
        this.A00 = false;
        setOrientation(0);
        setPadding(A04, A05, A04, A05);
        this.A01 = new ImageView(getContext());
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(A03, A03);
        r3.gravity = 17;
        this.A02 = new TextView(getContext());
        ViewGroup.LayoutParams textViewParams = new LinearLayout.LayoutParams(-2, -2);
        addView(this.A01, r3);
        addView(this.A02, textViewParams);
        A00();
    }

    private void A00() {
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(0);
        if (this.A00 == false) goto L11;
        int r4 = -13272859;
    L5:
        r3.setColor(r4);
        r3.setCornerRadius(50.0f);
        AbstractC2428qc.A0W(this, r3);
        AbstractC2428qc.A0b(this.A02, false, 14);
        if (this.A00 == false) goto L10;
        int textColor = -1;
    L8:
        this.A02.setTextColor(textColor);
        this.A01.setColorFilter(textColor);
        return;
    L10:
        textColor = -10459280;
        goto L8
    L11:
        r4 = -1315344;
        goto L5
    }

    public final void A01() {
        setSelected(!this.A00);
    }

    public void setData(String r4, EnumC2439qn r5) {
        this.A02.setText(r4);
        if (r5 == null) goto L7;
        this.A01.setImageBitmap(AbstractC2440qo.A01(r5));
        this.A01.setVisibility(0);
        this.A02.setPadding(A06, 0, 0, 0);
    L5:
        A00();
        return;
    L7:
        this.A01.setVisibility(8);
        this.A02.setPadding(0, 0, 0, 0);
        goto L5
    }

    @Override // android.view.View
    public void setSelected(boolean r3) {
        this.A00 = r3;
        A00();
    }
}
