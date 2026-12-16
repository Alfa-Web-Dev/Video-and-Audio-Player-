package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapDrawableDecoder<DataType> implements ResourceDecoder<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ResourceDecoder f25123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f25124b;

    public BitmapDrawableDecoder(Resources r3, ResourceDecoder r4) {
        this.f25124b = (Resources) Preconditions.d(r3);
        this.f25123a = (ResourceDecoder) Preconditions.d(r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public boolean a(Object r3, Options r4) {
        return this.f25123a.a(r3, r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public Resource b(Object r3, int r4, int r5, Options r6) {
        Resource r7 = this.f25123a.b(r3, r4, r5, r6);
        return LazyBitmapDrawableResource.c(this.f25124b, r7);
    }
}
