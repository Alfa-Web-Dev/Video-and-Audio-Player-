package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class GranularRoundedCorners extends BitmapTransformation {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f25175f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f25176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f25177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f25178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f25179e;

    static {
        f25175f = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners".getBytes(Key.f24562a);
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        r3.update(f25175f);
        r3.update(ByteBuffer.allocate(16).putFloat(this.f25176b).putFloat(this.f25177c).putFloat(this.f25178d).putFloat(this.f25179e).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap c(BitmapPool r7, Bitmap r8, int r9, int r10) {
        return TransformationUtils.p(r7, r8, this.f25176b, this.f25177c, this.f25178d, this.f25179e);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r4) {
        if ((r4 instanceof GranularRoundedCorners) == false) goto L14;
        GranularRoundedCorners r5 = (GranularRoundedCorners) r4;
        if (this.f25176b != r5.f25176b) goto L14;
        if (this.f25177c != r5.f25177c) goto L14;
        if (this.f25178d != r5.f25178d) goto L14;
        if (this.f25179e != r5.f25179e) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int r3 = Util.p(-2013597734, Util.m(this.f25176b));
        int r4 = Util.n(this.f25177c, r3);
        int r5 = Util.n(this.f25178d, r4);
        return Util.n(this.f25179e, r5);
    }
}
