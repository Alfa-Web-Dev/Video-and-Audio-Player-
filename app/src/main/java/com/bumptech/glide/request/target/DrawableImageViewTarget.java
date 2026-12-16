package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class DrawableImageViewTarget extends ImageViewTarget<Drawable> {
    public DrawableImageViewTarget(ImageView r3) {
        super(r3);
    }

    @Override // com.bumptech.glide.request.target.ImageViewTarget
    protected /* bridge */ /* synthetic */ void r(Object r3) {
        t((Drawable) r3);
    }

    protected void t(Drawable r3) {
        ((ImageView) this.f25530b).setImageDrawable(r3);
    }
}
