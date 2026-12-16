package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public interface Target {
    void onBitmapFailed(Exception r3, Drawable r4);

    void onBitmapLoaded(Bitmap r3, Picasso.LoadedFrom r4);

    void onPrepareLoad(Drawable r3);
}
