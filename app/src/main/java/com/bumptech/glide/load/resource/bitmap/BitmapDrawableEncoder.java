package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapDrawableEncoder implements ResourceEncoder<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitmapPool f25125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ResourceEncoder f25126b;

    public BitmapDrawableEncoder(BitmapPool r3, ResourceEncoder r4) {
        this.f25125a = r3;
        this.f25126b = r4;
    }

    @Override // com.bumptech.glide.load.Encoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, File r4, Options r5) {
        return c((Resource) r3, r4, r5);
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    public EncodeStrategy b(Options r3) {
        return this.f25126b.b(r3);
    }

    public boolean c(Resource r4, File r5, Options r6) {
        return this.f25126b.a(new BitmapResource(((BitmapDrawable) r4.get()).getBitmap(), this.f25125a), r5, r6);
    }
}
