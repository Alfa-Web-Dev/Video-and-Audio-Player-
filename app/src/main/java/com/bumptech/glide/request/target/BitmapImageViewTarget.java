package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapImageViewTarget extends ImageViewTarget<Bitmap> {
    public BitmapImageViewTarget(ImageView r3) {
        super(r3);
    }

    @Override // com.bumptech.glide.request.target.ImageViewTarget
    protected /* bridge */ /* synthetic */ void r(Object r3) {
        t((Bitmap) r3);
    }

    protected void t(Bitmap r3) {
        ((ImageView) this.f25530b).setImageBitmap(r3);
    }
}
