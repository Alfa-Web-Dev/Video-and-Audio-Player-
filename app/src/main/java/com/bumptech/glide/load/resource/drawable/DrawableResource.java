package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DrawableResource<T extends Drawable> implements Resource<T>, Initializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Drawable f25258a;

    public DrawableResource(Drawable r3) {
        this.f25258a = (Drawable) Preconditions.d(r3);
    }

    public final Drawable b() {
        Drawable.ConstantState r3 = this.f25258a.getConstantState();
        if (r3 != null) goto L7;
        return this.f25258a;
    L7:
        return r3.newDrawable();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }

    public void initialize() {
        Drawable r3 = this.f25258a;
        if ((r3 instanceof BitmapDrawable) == false) goto L7;
        ((BitmapDrawable) r3).getBitmap().prepareToDraw();
        return;
    L7:
        if ((r3 instanceof GifDrawable) == false) goto L10;
        ((GifDrawable) r3).e().prepareToDraw();
        return;
    }
}
