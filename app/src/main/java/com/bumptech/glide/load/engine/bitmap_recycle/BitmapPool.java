package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public interface BitmapPool {
    void a(int r3);

    void b();

    void c(Bitmap r3);

    Bitmap d(int r3, int r4, Bitmap.Config r5);

    Bitmap e(int r3, int r4, Bitmap.Config r5);
}
