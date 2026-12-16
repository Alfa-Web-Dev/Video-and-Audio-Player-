package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1797gD extends LinearLayout {
    public int A00;
    public int A01;
    public int A02;
    public final int A03;
    public final TextView A04;
    public final TextView A05;

    public C1797gD(Context r5) {
        super(r5);
        this.A01 = 30;
        this.A02 = 45;
        this.A00 = 8;
        setOrientation(1);
        setGravity(17);
        this.A05 = new TextView(getContext());
        this.A05.setTextSize(17.0f);
        this.A05.setTextColor(-1);
        this.A05.setTypeface(Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, -2);
        r3.setMargins(0, this.A00, 0, 0);
        this.A05.setLayoutParams(r3);
        addView(this.A05);
        this.A04 = new TextView(getContext());
        this.A04.setTextSize(11.0f);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(-2, -2);
        subtitleParams.setMargins(0, 0, 0, 0);
        this.A04.setLayoutParams(subtitleParams);
        addView(this.A04);
        this.A03 = (int) AbstractC2388px.A02;
        A00();
    }

    private void A00() {
        this.A01 *= this.A03;
        this.A02 *= this.A03;
        this.A00 *= this.A03;
    }

    public final C1797gD A01(C2652uF r5) {
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(this.A01, this.A01);
        r3.setMargins(this.A02, 0, this.A02, 0);
        r5.setLayoutParams(r3);
        addView(r5, 0);
        return this;
    }

    public final C1797gD A02(String r3) {
        this.A04.setText(r3);
        return this;
    }

    public final C1797gD A03(String r3) {
        this.A05.setText(r3);
        return this;
    }
}
