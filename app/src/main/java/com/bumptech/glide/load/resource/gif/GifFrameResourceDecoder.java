package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;

/* JADX INFO: loaded from: classes2.dex */
public final class GifFrameResourceDecoder implements ResourceDecoder<GifDecoder, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitmapPool f25308a;

    public GifFrameResourceDecoder(BitmapPool r3) {
        this.f25308a = r3;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, Options r4) {
        return d((GifDecoder) r3, r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object r3, int r4, int r5, Options r6) {
        return c((GifDecoder) r3, r4, r5, r6);
    }

    public Resource c(GifDecoder r3, int r4, int r5, Options r6) {
        return BitmapResource.c(r3.e(), this.f25308a);
    }

    public boolean d(GifDecoder r3, Options r4) {
        return true;
    }
}
