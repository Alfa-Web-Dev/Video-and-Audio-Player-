package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class CenterInside extends BitmapTransformation {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f25138b = null;

    static {
        f25138b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(Key.f24562a);
    }

    public CenterInside() {
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        r3.update(f25138b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap c(BitmapPool r3, Bitmap r4, int r5, int r6) {
        return TransformationUtils.c(r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r3) {
        return r3 instanceof CenterInside;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return -670243078;
    }
}
