package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ Bitmap a(MediaMetadataRetriever r3, long r4, int r5, int r6, int r7) {
        return r3.getScaledFrameAtTime(r4, r5, r6, r7);
    }
}
