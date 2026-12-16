package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class DataUrlLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataDecoder f24990a;

    public interface DataDecoder<Data> {
        Class a();

        void b(Object r3);

        Object c(String r3);
    }

    private static final class DataUriFetcher<Data> implements DataFetcher<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f24991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final DataDecoder f24992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f24993c;

        DataUriFetcher(String r3, DataDecoder r4) {
            this.f24991a = r3;
            this.f24992b = r4;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return this.f24992b.a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            this.f24992b.b(this.f24993c);     // Catch: IOException -> L4
            return;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void c(Priority r3, DataFetcher.DataCallback r4) {
            Object r5 = this.f24992b.c(this.f24991a);     // Catch: IllegalArgumentException -> L4
            this.f24993c = r5;     // Catch: IllegalArgumentException -> L4
            r4.d(r5);     // Catch: IllegalArgumentException -> L4
            return;
        L4:
            e = move-exception;
            r4.e(e);
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public DataSource getDataSource() {
            return DataSource.f24535a;
        }
    }

    public static final class StreamFactory<Model> implements ModelLoaderFactory<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataDecoder f24994a;

        public StreamFactory() {
            this.f24994a = new AnonymousClass1(this);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return new DataUrlLoader(this.f24994a);
        }
    }

    public DataUrlLoader(DataDecoder r3) {
        this.f24990a = r3;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return new ModelLoader.LoadData(new ObjectKey(r3), new DataUriFetcher(r3.toString(), this.f24990a));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public boolean b(Object r3) {
        return r3.toString().startsWith("data:image");
    }
}
