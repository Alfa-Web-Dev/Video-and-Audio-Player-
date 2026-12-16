package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class ByteArrayLoader<Data> implements ModelLoader<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Converter f24984a;

    public static class ByteBufferFactory implements ModelLoaderFactory<byte[], ByteBuffer> {
        public ByteBufferFactory() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return new ByteArrayLoader(new AnonymousClass1(this));
        }
    }

    public interface Converter<Data> {
        Class a();

        Object b(byte[] r3);
    }

    private static class Fetcher<Data> implements DataFetcher<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f24986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Converter f24987b;

        Fetcher(byte[] r3, Converter r4) {
            this.f24986a = r3;
            this.f24987b = r4;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return this.f24987b.a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void c(Priority r3, DataFetcher.DataCallback r4) {
            r4.d(this.f24987b.b(this.f24986a));
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public DataSource getDataSource() {
            return DataSource.f24535a;
        }
    }

    public static class StreamFactory implements ModelLoaderFactory<byte[], InputStream> {
        public StreamFactory() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return new ByteArrayLoader(new AnonymousClass1(this));
        }
    }

    public ByteArrayLoader(Converter r3) {
        this.f24984a = r3;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return c((byte[]) r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ boolean b(Object r3) {
        return d((byte[]) r3);
    }

    public ModelLoader.LoadData c(byte[] r3, int r4, int r5, Options r6) {
        return new ModelLoader.LoadData(new ObjectKey(r3), new Fetcher(r3, this.f24984a));
    }

    public boolean d(byte[] r3) {
        return true;
    }
}
