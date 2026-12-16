package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes2.dex */
final class NonOwnedDrawableResource extends DrawableResource<Drawable> {
    private NonOwnedDrawableResource(Drawable r3) {
        super(r3);
    }

    static Resource c(Drawable r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return new NonOwnedDrawableResource(r3);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class a() {
        return this.f25258a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return Math.max(1, (this.f25258a.getIntrinsicWidth() * this.f25258a.getIntrinsicHeight()) * 4);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void recycle() {
    }
}
