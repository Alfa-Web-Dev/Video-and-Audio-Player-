package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnTouchListenerC1542c3 implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0770Ab A00;

    public ViewOnTouchListenerC1542c3(TextureViewSurfaceTextureListenerC0770Ab r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r3, MotionEvent r4) {
        if (TextureViewSurfaceTextureListenerC0770Ab.A00(this.A00) != null) goto L5;
    L9:
        return true;
    L5:
        if (r4.getAction() != 1) goto L9;
        if (TextureViewSurfaceTextureListenerC0770Ab.A00(this.A00).isShowing() == false) goto L10;
        TextureViewSurfaceTextureListenerC0770Ab.A00(this.A00).hide();
        goto L9
    L10:
        TextureViewSurfaceTextureListenerC0770Ab.A00(this.A00).show();
        goto L9
    }
}
