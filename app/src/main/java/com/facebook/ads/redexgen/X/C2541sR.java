package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2541sR extends LinearLayout {
    public static final LinearLayout.LayoutParams A03 = null;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public final ImageView A00;
    public final LinearLayout A01;
    public final TextView A02;

    static {
        A05 = (int) (AbstractC2388px.A02 * 8.0f);
        A06 = (int) (((double) AbstractC2388px.A02) * 14.5d);
        A04 = (int) (AbstractC2388px.A02 * 20.0f);
        A03 = new LinearLayout.LayoutParams(-1, -2);
    }

    public C2541sR(C0952Hc r6) {
        super(r6);
        this.A00 = new ImageView(r6);
        this.A00.setColorFilter(-10459280);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(A04, A04);
        r3.gravity = 16;
        this.A00.setLayoutParams(r3);
        this.A01 = new LinearLayout(r6);
        this.A01.setOrientation(1);
        this.A01.setPadding(A05 * 2, 0, 0, 0);
        LinearLayout r4 = this.A01;
        LinearLayout.LayoutParams iconParams = A03;
        r4.setLayoutParams(iconParams);
        this.A02 = new TextView(r6);
        AbstractC2428qc.A0b(this.A02, true, 16);
        this.A02.setTextColor(-14934495);
        LinearLayout r5 = this.A01;
        TextView r7 = this.A02;
        LinearLayout.LayoutParams iconParams2 = A03;
        r5.addView(r7, iconParams2);
        setOrientation(0);
        addView(this.A00);
        addView(this.A01);
    }

    public void setInfo(@Nullable EnumC2439qn r5, @Nullable String r6, @Nullable String r7) {
        if (r5 == null) goto L4;
        this.A00.setImageBitmap(AbstractC2440qo.A01(r5));
    L4:
        this.A02.setText(r6);
        if (TextUtils.isEmpty(r7) == true) goto L10;
        Context context = getContext();
        if (context == null) goto L11;
        TextView subtitleTextView = new TextView(context);
        AbstractC2428qc.A0b(subtitleTextView, false, 14);
        subtitleTextView.setTextColor(-10459280);
        subtitleTextView.setText(r7);
        this.A01.addView(subtitleTextView, A03);
        setPadding(0, A05, 0, A05);
        return;
    L11:
        return;
    L10:
        setPadding(0, A06, 0, A06);
    }
}
