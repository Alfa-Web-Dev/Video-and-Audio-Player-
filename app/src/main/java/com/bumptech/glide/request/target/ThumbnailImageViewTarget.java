package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ThumbnailImageViewTarget<T> extends ImageViewTarget<T> {
    @Override // com.bumptech.glide.request.target.ImageViewTarget
    protected void r(Object r4) {
        ViewGroup.LayoutParams r3 = ((ImageView) this.f25530b).getLayoutParams();
        Drawable r5 = t(r4);
        if (r3 != null) goto L5;
    L9:
        ((ImageView) this.f25530b).setImageDrawable(r5);
        return;
    L5:
        if (r3.width <= 0) goto L9;
        if (r3.height <= 0) goto L9;
        r5 = new FixedSizeDrawable(r5, r3.width, r3.height);
        goto L9
    }

    protected abstract Drawable t(Object r3);
}
