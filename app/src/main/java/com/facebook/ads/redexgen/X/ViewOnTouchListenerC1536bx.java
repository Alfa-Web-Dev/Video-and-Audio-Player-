package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.MediaController;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnTouchListenerC1536bx implements View.OnTouchListener {
    public static String[] A01;
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0769Aa A00;

    static {
        A01 = new String[]{"mce3RnjQuKnQyZwY2MYCRKsU6qDPnRTv", "6i", "za", "wlJBNttigYYlx2yteY8tG49BlED6WsVY", "MVnjYKLYm17azeeTFPLJcrer3BwrjfHl", "3Wee1YLSMyRTxC38n8Qm6eLBL9IfF0GN", "3z6wLog4xxMob0RUOVoWJU4Ax22Nftgw", "VSwWIM7jHdG3nIkp1OJVw48UFn88gUH7"};
    }

    public ViewOnTouchListenerC1536bx(TextureViewSurfaceTextureListenerC0769Aa r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r6, MotionEvent r7) {
        if (TextureViewSurfaceTextureListenerC0769Aa.A0B(this.A00) == false) goto L5;
        return true;
    L5:
        MediaController r4 = TextureViewSurfaceTextureListenerC0769Aa.A01(this.A00);
        String[] r3 = A01;
        String r5 = r3[4];
        String r8 = r3[6];
        if (r5.charAt(0) == r8.charAt(0)) goto L22;
        String[] r9 = A01;
        r9[0] = "HvEVRWVu4b3A6ir0KswDbL9zFlDBl7Vo";
        r9[3] = "aSdZu49XGoInnb2I2ybBtqTd8GDfXNZF";
        if (r4 != null) goto L10;
    L16:
        return true;
    L10:
        if (r7.getAction() != 1) goto L16;
        MediaController r10 = TextureViewSurfaceTextureListenerC0769Aa.A01(this.A00);
        if (A01[7].charAt(9) == 'o') goto L17;
        A01[5] = "PKAZCNEBQS248pKbgoN5vL2n8kWbkeSf";
        if (r10.isShowing() == false) goto L20;
    L15:
        TextureViewSurfaceTextureListenerC0769Aa.A01(this.A00).hide();
    L20:
        TextureViewSurfaceTextureListenerC0769Aa.A01(this.A00).show();
        goto L16
    L17:
        String[] r11 = A01;
        r11[0] = "se9uNVwp2KR0SqcPH5E6zAp8mBDLV9kP";
        r11[3] = "7jkgWI5wEJtN4OtVk5f4fU2wMaDr3zYP";
        if (r10.isShowing() == false) goto L20;
    L22:
        throw new RuntimeException();
    }
}
