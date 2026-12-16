package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnTouchListenerC1538bz implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0769Aa A00;

    public ViewOnTouchListenerC1538bz(TextureViewSurfaceTextureListenerC0769Aa r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r3, MotionEvent r4) {
        if (TextureViewSurfaceTextureListenerC0769Aa.A0B(this.A00) == false) goto L6;
        return true;
    L6:
        if (TextureViewSurfaceTextureListenerC0769Aa.A01(this.A00) != null) goto L8;
    L12:
        return true;
    L8:
        if (r4.getAction() != 1) goto L12;
        if (TextureViewSurfaceTextureListenerC0769Aa.A01(this.A00).isShowing() == false) goto L13;
        TextureViewSurfaceTextureListenerC0769Aa.A01(this.A00).hide();
        goto L12
    L13:
        TextureViewSurfaceTextureListenerC0769Aa.A01(this.A00).show();
        goto L12
    }
}
