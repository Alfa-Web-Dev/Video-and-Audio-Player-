package com.bumptech.glide.load.data;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class InputStreamRewinder implements DataRewinder<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecyclableBufferedInputStream f24595a;

    public static final class Factory implements DataRewinder.Factory<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayPool f24596a;

        public Factory(ArrayPool r3) {
            this.f24596a = r3;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public Class a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public /* bridge */ /* synthetic */ DataRewinder b(Object r3) {
            return c((InputStream) r3);
        }

        public DataRewinder c(InputStream r3) {
            return new InputStreamRewinder(r3, this.f24596a);
        }
    }

    public InputStreamRewinder(InputStream r3, ArrayPool r4) {
        RecyclableBufferedInputStream r5 = new RecyclableBufferedInputStream(r3, r4);
        this.f24595a = r5;
        r5.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public /* bridge */ /* synthetic */ Object a() {
        return d();
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public void b() {
        this.f24595a.release();
    }

    public void c() {
        this.f24595a.d();
    }

    public InputStream d() {
        this.f24595a.reset();
        return this.f24595a;
    }
}
