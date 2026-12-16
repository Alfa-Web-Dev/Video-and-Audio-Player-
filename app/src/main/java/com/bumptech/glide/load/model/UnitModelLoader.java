package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;

/* JADX INFO: loaded from: classes2.dex */
public class UnitModelLoader<Model> implements ModelLoader<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final UnitModelLoader f25076a = null;

    public static class Factory<Model> implements ModelLoaderFactory<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Factory f25077a = null;

        static {
            f25077a = new Factory();
        }

        public Factory() {
        }

        public static Factory a() {
            return f25077a;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return UnitModelLoader.c();
        }
    }

    private static class UnitFetcher<Model> implements DataFetcher<Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f25078a;

        UnitFetcher(Object r3) {
            this.f25078a = r3;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return this.f25078a.getClass();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void c(Priority r3, DataFetcher.DataCallback r4) {
            r4.d(this.f25078a);
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public DataSource getDataSource() {
            return DataSource.f24535a;
        }
    }

    static {
        f25076a = new UnitModelLoader();
    }

    public UnitModelLoader() {
    }

    public static UnitModelLoader c() {
        return f25076a;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return new ModelLoader.LoadData(new ObjectKey(r3), new UnitFetcher(r3));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public boolean b(Object r3) {
        return true;
    }
}
