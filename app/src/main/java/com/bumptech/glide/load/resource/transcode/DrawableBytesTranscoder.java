package com.bumptech.glide.load.resource.transcode;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* JADX INFO: loaded from: classes2.dex */
public final class DrawableBytesTranscoder implements ResourceTranscoder<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitmapPool f25317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ResourceTranscoder f25318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ResourceTranscoder f25319c;

    public DrawableBytesTranscoder(BitmapPool r3, ResourceTranscoder r4, ResourceTranscoder r5) {
        this.f25317a = r3;
        this.f25318b = r4;
        this.f25319c = r5;
    }

    private static Resource b(Resource r3) {
        return r3;
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource a(Resource r3, Options r4) {
        Drawable r5 = (Drawable) r3.get();
        if ((r5 instanceof BitmapDrawable) == false) goto L7;
        return this.f25318b.a(BitmapResource.c(((BitmapDrawable) r5).getBitmap(), this.f25317a), r4);
    L7:
        if ((r5 instanceof GifDrawable) == true) goto L9;
        return null;
    L9:
        return this.f25319c.a(b(r3), r4);
    }
}
