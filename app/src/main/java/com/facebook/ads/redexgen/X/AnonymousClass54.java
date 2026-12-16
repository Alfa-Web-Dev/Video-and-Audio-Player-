package com.facebook.ads.redexgen.X;

import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.54, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AnonymousClass54 extends BO {
    public static String[] A01;
    public final AbstractC2174mQ<BC> A00;

    static {
        A01 = new String[]{"4h8fvEACfo1aNbNL", "KiY64Fil", "L", "TPcthrsJz3ToBiwYAQ4xewU", "cWfSExW1cmjdZd3Ek8eXqqhjC3VFU", "NINEnIjXlG8iO8hrf55I2V2lHb1VufX", "CO", "8GF4DU4RrtKBXlYvExHV9F2Nh74lSozH"};
    }

    public AnonymousClass54(C0952Hc r3) {
        this(r3, null);
    }

    public AnonymousClass54(C0952Hc r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public AnonymousClass54(C0952Hc r6, AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.A00 = new C0781Am(this);
        int r4 = (int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics());
        ProgressBar r3 = new ProgressBar(getContext());
        r3.setIndeterminate(true);
        r3.getIndeterminateDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        RelativeLayout.LayoutParams spinnerParams = new RelativeLayout.LayoutParams(r4, r4);
        spinnerParams.addRule(13);
        addView(r3, spinnerParams);
    }

    @Override // com.facebook.ads.redexgen.X.BO
    public final void A07() {
        super.A07();
        setVisibility(0);
        if (getVideoView() == null) goto L10;
        C0798Bd r3 = getVideoView();
        String[] r4 = A01;
        String r5 = r4[2];
        String r6 = r4[5];
        if (r5.length() == r6.length()) goto L9;
        A01[7] = "LLc1CvKTLQ71W60sfu5S1t2gX7MmeGtJ";
        r3.getEventBus().A05(this.A00);
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.BO
    public final void A08() {
        if (getVideoView() == null) goto L7;
        C2173mP<AbstractC2174mQ, C2172mO> r4 = getVideoView().getEventBus();
        AbstractC2174mQ<BC> r3 = this.A00;
        String[] r5 = A01;
        String r6 = r5[2];
        String r7 = r5[5];
        if (r6.length() == r7.length()) goto L10;
        String[] r8 = A01;
        r8[3] = "4Zu3PRCBzV1MZjgNBq7KORh";
        r8[1] = "VnRIjxfO";
        r4.A06(r3);
        goto L7
    L10:
        throw new RuntimeException();
    L7:
        setVisibility(8);
        super.A08();
    }
}
