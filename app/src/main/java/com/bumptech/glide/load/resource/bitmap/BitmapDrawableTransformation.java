package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class BitmapDrawableTransformation implements Transformation<BitmapDrawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Transformation f25128b;

    private static Resource c(Resource r3) {
        if ((r3.get() instanceof BitmapDrawable) == false) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + r3.get());
    }

    private static Resource d(Resource r3) {
        return r3;
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource a(Context r3, Resource r4, int r5, int r6) {
        Resource r7 = d(r4);
        return c(this.f25128b.a(r3, r7, r5, r6));
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        this.f25128b.b(r3);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r3) {
        if ((r3 instanceof BitmapDrawableTransformation) == true) goto L5;
        return false;
    L5:
        return this.f25128b.equals(((BitmapDrawableTransformation) r3).f25128b);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f25128b.hashCode();
    }
}
