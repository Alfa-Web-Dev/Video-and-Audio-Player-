package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
interface LruPoolStrategy {
    String a(int r3, int r4, Bitmap.Config r5);

    int b(Bitmap r3);

    void c(Bitmap r3);

    Bitmap d(int r3, int r4, Bitmap.Config r5);

    String e(Bitmap r3);

    Bitmap removeLast();
}
