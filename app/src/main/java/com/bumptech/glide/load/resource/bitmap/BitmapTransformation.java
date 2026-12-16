package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BitmapTransformation implements Transformation<Bitmap> {
    public BitmapTransformation() {
    }

    @Override // com.bumptech.glide.load.Transformation
    public final Resource a(Context r3, Resource r4, int r5, int r6) {
        if (Util.v(r5, r6) == false) goto L15;
        BitmapPool r7 = Glide.c(r3).f();
        Bitmap r8 = (Bitmap) r4.get();
        if (r5 != Integer.MIN_VALUE) goto L7;
        r5 = r8.getWidth();
    L7:
        if (r6 != Integer.MIN_VALUE) goto L9;
        r6 = r8.getHeight();
    L9:
        Bitmap r9 = c(r7, r8, r5, r6);
        if (r8.equals(r9) == false) goto L13;
        return r4;
    L13:
        return BitmapResource.c(r9, r7);
    L15:
        throw new IllegalArgumentException("Cannot apply transformation on width: " + r5 + " or height: " + r6 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    protected abstract Bitmap c(BitmapPool r3, Bitmap r4, int r5, int r6);
}
