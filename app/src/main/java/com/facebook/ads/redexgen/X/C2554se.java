package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2554se extends LinearLayout {
    public final Bitmap A00;

    public C2554se(C0952Hc r4, EnumC2571sv r5) {
        super(r4);
        this.A00 = AbstractC2440qo.A01(EnumC2439qn.A0A);
        r4.A0F().ABk(r5.name().toLowerCase(Locale.US));
        A00();
        setAdChoiceIcon(r4);
    }

    private void A00() {
        setOrientation(0);
        setPadding(AbstractC2386pv.A0K, AbstractC2386pv.A0K, AbstractC2386pv.A0K, AbstractC2386pv.A0K);
        setClipToPadding(false);
        setGravity(17);
        AbstractC2428qc.A0O(this, -859190839);
        AbstractC2428qc.A0F(AbstractC2386pv.A0D, this);
    }

    private void setAdChoiceIcon(C0952Hc r5) {
        ImageView r3 = new ImageView(r5);
        AbstractC2428qc.A0L(r3);
        r3.setImageBitmap(this.A00);
        r3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r3.setAdjustViewBounds(true);
        r3.setLayoutParams(new LinearLayout.LayoutParams(-2, AbstractC2386pv.A0X));
        addView(r3);
    }
}
