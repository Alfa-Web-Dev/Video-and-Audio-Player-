package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapThumbnailImageViewTarget extends ThumbnailImageViewTarget<Bitmap> {
    @Override // com.bumptech.glide.request.target.ThumbnailImageViewTarget
    protected /* bridge */ /* synthetic */ Drawable t(Object r3) {
        return u((Bitmap) r3);
    }

    protected Drawable u(Bitmap r3) {
        return new BitmapDrawable(((ImageView) this.f25530b).getResources(), r3);
    }
}
