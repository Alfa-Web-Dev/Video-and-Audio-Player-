package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class LazyBitmapDrawableResource implements Resource<BitmapDrawable>, Initializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f25204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resource f25205b;

    private LazyBitmapDrawableResource(Resources r3, Resource r4) {
        this.f25204a = (Resources) Preconditions.d(r3);
        this.f25205b = (Resource) Preconditions.d(r4);
    }

    public static Resource c(Resources r3, Resource r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        return new LazyBitmapDrawableResource(r3, r4);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class a() {
        return BitmapDrawable.class;
    }

    public BitmapDrawable b() {
        return new BitmapDrawable(this.f25204a, (Bitmap) this.f25205b.get());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return this.f25205b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    public void initialize() {
        Resource r3 = this.f25205b;
        if ((r3 instanceof Initializable) == false) goto L6;
        ((Initializable) r3).initialize();
        return;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void recycle() {
        this.f25205b.recycle();
    }
}
