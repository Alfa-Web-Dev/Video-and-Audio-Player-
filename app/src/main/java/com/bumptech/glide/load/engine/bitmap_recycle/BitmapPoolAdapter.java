package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapPoolAdapter implements BitmapPool {
    public BitmapPoolAdapter() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void a(int r3) {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void b() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void c(Bitmap r3) {
        r3.recycle();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap d(int r3, int r4, Bitmap.Config r5) {
        return Bitmap.createBitmap(r3, r4, r5);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap e(int r3, int r4, Bitmap.Config r5) {
        return d(r3, r4, r5);
    }
}
