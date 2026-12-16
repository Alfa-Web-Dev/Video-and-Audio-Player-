package com.inmobi.media;

import android.graphics.Bitmap;
import com.squareup.picasso.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Lf implements Transformation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap.Config f46997a;

    public Lf(Bitmap.Config r3) {
        Intrinsics.h(r3, "config");
        this.f46997a = r3;
    }

    @Override // com.squareup.picasso.Transformation
    public final String key() {
        return "config(" + this.f46997a + ")";
    }

    @Override // com.squareup.picasso.Transformation
    public final Bitmap transform(Bitmap r3) {
        Intrinsics.h(r3, "source");
        Bitmap r4 = r3.copy(this.f46997a, false);
        r3.recycle();
        Intrinsics.e(r4);
        return r4;
    }
}
