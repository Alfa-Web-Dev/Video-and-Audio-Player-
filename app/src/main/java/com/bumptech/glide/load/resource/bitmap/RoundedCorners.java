package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class RoundedCorners extends BitmapTransformation {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f25217c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25218b;

    static {
        f25217c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(Key.f24562a);
    }

    public RoundedCorners(int r3) {
        if (r3 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.a(r4, "roundingRadius must be greater than 0.");
        this.f25218b = r3;
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        r3.update(f25217c);
        r3.update(ByteBuffer.allocate(4).putInt(this.f25218b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap c(BitmapPool r3, Bitmap r4, int r5, int r6) {
        return TransformationUtils.q(r3, r4, this.f25218b);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r3) {
        if ((r3 instanceof RoundedCorners) == true) goto L5;
    L8:
        return false;
    L5:
        if (this.f25218b != ((RoundedCorners) r3).f25218b) goto L8;
        return true;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.p(-569625254, Util.o(this.f25218b));
    }
}
