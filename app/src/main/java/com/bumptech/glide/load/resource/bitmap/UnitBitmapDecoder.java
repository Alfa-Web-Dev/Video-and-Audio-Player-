package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes2.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {

    private static final class NonOwnedBitmapResource implements Resource<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f25233a;

        NonOwnedBitmapResource(Bitmap r3) {
            this.f25233a = r3;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public Class a() {
            return Bitmap.class;
        }

        public Bitmap b() {
            return this.f25233a;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public /* bridge */ /* synthetic */ Object get() {
            return b();
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public int getSize() {
            return Util.i(this.f25233a);
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public void recycle() {
        }
    }

    public UnitBitmapDecoder() {
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, Options r4) {
        return d((Bitmap) r3, r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object r3, int r4, int r5, Options r6) {
        return c((Bitmap) r3, r4, r5, r6);
    }

    public Resource c(Bitmap r3, int r4, int r5, Options r6) {
        return new NonOwnedBitmapResource(r3);
    }

    public boolean d(Bitmap r3, Options r4) {
        return true;
    }
}
