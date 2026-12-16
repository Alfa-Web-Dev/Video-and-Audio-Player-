package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapResource implements Resource<Bitmap>, Initializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f25133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BitmapPool f25134b;

    public BitmapResource(Bitmap r3, BitmapPool r4) {
        this.f25133a = (Bitmap) Preconditions.e(r3, "Bitmap must not be null");
        this.f25134b = (BitmapPool) Preconditions.e(r4, "BitmapPool must not be null");
    }

    public static BitmapResource c(Bitmap r3, BitmapPool r4) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new BitmapResource(r3, r4);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class a() {
        return Bitmap.class;
    }

    public Bitmap b() {
        return this.f25133a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return Util.i(this.f25133a);
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    public void initialize() {
        this.f25133a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void recycle() {
        this.f25134b.c(this.f25133a);
    }
}
