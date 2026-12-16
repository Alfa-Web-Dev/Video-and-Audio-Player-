package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.ads.internal.api.AdNativeComponentView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2474rM extends AdNativeComponentView {
    public static final int A01 = 0;
    public final ImageView A00;

    static {
        A01 = (int) (AbstractC2388px.A02 * 1.0f);
    }

    public C2474rM(C0952Hc r5) {
        super(r5);
        this.A00 = new C2504rq(r5);
        this.A00.setScaleType(ImageView.ScaleType.CENTER_CROP);
        EnumC2394q3.A04(this.A00, EnumC2394q3.A0A);
        addView(this.A00, new ViewGroup.LayoutParams(-1, -1));
        AbstractC2428qc.A0O(this.A00, -2130706433);
        setPadding(A01, A01, A01, A01);
    }

    @Override // com.facebook.ads.internal.api.AdNativeComponentView
    public View getAdContentsView() {
        return this.A00;
    }

    public ImageView getImageCardView() {
        return this.A00;
    }
}
