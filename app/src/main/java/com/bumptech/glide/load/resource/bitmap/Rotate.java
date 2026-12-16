package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class Rotate extends BitmapTransformation {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f25215c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25216b;

    static {
        f25215c = "com.bumptech.glide.load.resource.bitmap.Rotate".getBytes(Key.f24562a);
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        r3.update(f25215c);
        r3.update(ByteBuffer.allocate(4).putInt(this.f25216b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap c(BitmapPool r3, Bitmap r4, int r5, int r6) {
        return TransformationUtils.n(r4, this.f25216b);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r3) {
        if ((r3 instanceof Rotate) == true) goto L5;
    L8:
        return false;
    L5:
        if (this.f25216b != ((Rotate) r3).f25216b) goto L8;
        return true;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.p(-950519196, Util.o(this.f25216b));
    }
}
