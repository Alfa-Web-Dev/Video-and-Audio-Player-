package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C5A extends BO {
    public static String[] A04;
    public final ImageView A00;
    public final C0952Hc A01;
    public final AbstractC2174mQ<C5X> A02;
    public final AbstractC2174mQ<BE> A03;

    static {
        A04 = new String[]{"t7nWMgaAgPrF08nCpsue0KJ0bXYxildh", "6KdtKMmtzfHYFwbGu3Z1Ir1zVfPvm0mZ", "4a3tRJ2Sc2HJRD7iGLBoGFg5dIAFXATk", "UpueiF5Mlf4qFrRwKkN0oaj1wZcm2sVE", "2I2trXzlQyfCpDc0SWIB9I9l1xDqUCt2", "pVCp6f81Bxfp7pGgyLuO3QWY2ZOI1Rz7", "JWrnXr9CYPwxDsxVPLOhiB9OxQPOAEin", "O346HS8RGmqKBjl58VTWQBGWIRLrpgc9"};
    }

    public C5A(C0952Hc r3) {
        this(r3, false);
    }

    public C5A(C0952Hc r4, boolean r5) {
        super(r4);
        this.A03 = new C0783Ao(this);
        this.A02 = new C0782An(this);
        this.A01 = r4;
        this.A00 = new ImageView(r4);
        if (r5 == true) goto L7;
        ImageView.ScaleType r3 = ImageView.ScaleType.FIT_CENTER;
        int color = ViewCompat.MEASURED_STATE_MASK;
    L5:
        this.A00.setScaleType(r3);
        AbstractC2428qc.A0O(this.A00, color);
        this.A00.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.A00);
        return;
    L7:
        r3 = ImageView.ScaleType.FIT_START;
        color = 0;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.BO
    public final void A07() {
        super.A07();
        if (getVideoView() == null) goto L6;
        getVideoView().getEventBus().A03(new AbstractC2174mQ[]{this.A03, this.A02});
        return;
    }

    @Override // com.facebook.ads.redexgen.X.BO
    public final void A08() {
        if (getVideoView() == null) goto L5;
        getVideoView().getEventBus().A04(new AbstractC2174mQ[]{this.A02, this.A03});
    L5:
        super.A08();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        this.A00.layout(0, 0, r6 - r4, r7 - r5);
    }

    public void setImage(String r3) {
        setImage(r3, null);
    }

    public void setImage(String r4, InterfaceC2619th r5) {
        if (r4 != null) goto L5;
        setVisibility(8);
        return;
    L5:
        setVisibility(0);
        AsyncTaskC0886En downloadImageTask = new AsyncTaskC0886En(this.A00, this.A01).A04();
        if (r5 == null) goto L8;
        downloadImageTask.A06(r5);
    L8:
        downloadImageTask.A07(r4);
        String[] r3 = A04;
        String r6 = r3[0];
        String r7 = r3[6];
        if (r6.charAt(21) == r7.charAt(21)) goto L13;
        String[] r8 = A04;
        r8[0] = "kA5c9xFlh2VnhKEqDnwhhyQ6vC8xp51l";
        r8[6] = "v6NK46wFN1tyoiPUrV3jpTAezqYTXUDI";
        return;
    L13:
        throw new RuntimeException();
    }
}
