package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* JADX INFO: loaded from: classes2.dex */
public final class GifBitmapProvider implements GifDecoder.BitmapProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitmapPool f25269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayPool f25270b;

    public GifBitmapProvider(BitmapPool r3, ArrayPool r4) {
        this.f25269a = r3;
        this.f25270b = r4;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public byte[] a(int r3) {
        ArrayPool r4 = this.f25270b;
        if (r4 != null) goto L7;
        return new byte[r3];
    L7:
        return (byte[]) r4.c(r3, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public Bitmap b(int r3, int r4, Bitmap.Config r5) {
        return this.f25269a.e(r3, r4, r5);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void c(Bitmap r3) {
        this.f25269a.c(r3);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public int[] d(int r3) {
        ArrayPool r4 = this.f25270b;
        if (r4 != null) goto L7;
        return new int[r3];
    L7:
        return (int[]) r4.c(r3, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void e(byte[] r3) {
        ArrayPool r4 = this.f25270b;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.put(r3);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void f(int[] r3) {
        ArrayPool r4 = this.f25270b;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.put(r3);
    }
}
