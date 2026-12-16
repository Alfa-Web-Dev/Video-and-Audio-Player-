package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Br, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0812Br extends C2663uQ {
    public final ImageView A00;
    public final C0952Hc A01;

    public C0812Br(C0952Hc r5) {
        super(r5);
        this.A01 = r5;
        this.A00 = new ImageView(r5);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final void A00(String r4) {
        AsyncTaskC0886En downloadImageTask = new AsyncTaskC0886En(this.A00, this.A01);
        downloadImageTask.A04();
        downloadImageTask.A07(r4);
    }
}
