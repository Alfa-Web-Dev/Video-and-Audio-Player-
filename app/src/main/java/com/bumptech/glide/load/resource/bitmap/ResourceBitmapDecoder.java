package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceBitmapDecoder implements ResourceDecoder<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ResourceDrawableDecoder f25213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BitmapPool f25214b;

    public ResourceBitmapDecoder(ResourceDrawableDecoder r3, BitmapPool r4) {
        this.f25213a = r3;
        this.f25214b = r4;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, Options r4) {
        return d((Uri) r3, r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object r3, int r4, int r5, Options r6) {
        return c((Uri) r3, r4, r5, r6);
    }

    public Resource c(Uri r3, int r4, int r5, Options r6) {
        Resource r7 = this.f25213a.c(r3, r4, r5, r6);
        if (r7 != null) goto L6;
        return null;
    L6:
        Drawable r8 = (Drawable) r7.get();
        return DrawableToBitmapConverter.a(this.f25214b, r8, r4, r5);
    }

    public boolean d(Uri r3, Options r4) {
        return "android.resource".equals(r3.getScheme());
    }
}
