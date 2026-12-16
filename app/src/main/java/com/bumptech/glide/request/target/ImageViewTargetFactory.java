package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class ImageViewTargetFactory {
    public ImageViewTargetFactory() {
    }

    public ViewTarget a(ImageView r3, Class r4) {
        if (Bitmap.class.equals(r4) == false) goto L7;
        return new BitmapImageViewTarget(r3);
    L7:
        if (Drawable.class.isAssignableFrom(r4) == false) goto L11;
        return new DrawableImageViewTarget(r3);
    L11:
        throw new IllegalArgumentException("Unhandled class: " + r4 + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
