package com.bumptech.glide.load.resource.bytes;

import com.bumptech.glide.load.data.DataRewinder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class ByteBufferRewinder implements DataRewinder<ByteBuffer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f25245a;

    public static class Factory implements DataRewinder.Factory<ByteBuffer> {
        public Factory() {
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public Class a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public /* bridge */ /* synthetic */ DataRewinder b(Object r3) {
            return c((ByteBuffer) r3);
        }

        public DataRewinder c(ByteBuffer r3) {
            return new ByteBufferRewinder(r3);
        }
    }

    public ByteBufferRewinder(ByteBuffer r3) {
        this.f25245a = r3;
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public /* bridge */ /* synthetic */ Object a() {
        return c();
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public void b() {
    }

    public ByteBuffer c() {
        this.f25245a.position(0);
        return this.f25245a;
    }
}
