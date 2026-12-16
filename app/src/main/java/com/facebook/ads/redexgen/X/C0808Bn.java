package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0808Bn extends C2663uQ {
    public final ImageView A00;
    public final C0952Hc A01;

    public C0808Bn(C0952Hc r5) {
        super(r5);
        this.A01 = r5;
        setRadius(30);
        this.A00 = new ImageView(r5);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final /* synthetic */ void A00(C2618tg r3) {
        ViewGroup.LayoutParams r4 = getLayoutParams();
        r4.width = -2;
        ViewGroup r5 = (ViewGroup) getParent();
        if (r5 == null) goto L6;
        r5.updateViewLayout(this, r4);
        return;
    }

    public void setUrl(String r4) {
        AsyncTaskC0886En r3 = new AsyncTaskC0886En(this.A00, this.A01);
        r3.A04();
        r3.A07(r4);
        r3.A06(new C0809Bo(this));
    }
}
