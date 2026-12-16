package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.v;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.resource.DefaultOnHeaderDecodedListener;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 28)
public final class BitmapImageDecoderResourceDecoder implements ResourceDecoder<ImageDecoder.Source, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitmapPool f25132a;

    public BitmapImageDecoderResourceDecoder() {
        this.f25132a = new BitmapPoolAdapter();
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, Options r4) {
        return d(a.a(r3), r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object r3, int r4, int r5, Options r6) {
        return c(a.a(r3), r4, r5, r6);
    }

    public Resource c(ImageDecoder.Source r4, int r5, int r6, Options r7) {
        Bitmap r8 = v.a(r4, new DefaultOnHeaderDecodedListener(r5, r6, r7));
        if (Log.isLoggable("BitmapImageDecoder", 2) == false) goto L6;
        Log.v("BitmapImageDecoder", "Decoded [" + r8.getWidth() + "x" + r8.getHeight() + "] for [" + r5 + "x" + r6 + "]");
    L6:
        return new BitmapResource(r8, this.f25132a);
    }

    public boolean d(ImageDecoder.Source r3, Options r4) {
        return true;
    }
}
