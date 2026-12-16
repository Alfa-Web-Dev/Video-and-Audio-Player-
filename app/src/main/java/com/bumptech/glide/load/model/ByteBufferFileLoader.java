package com.bumptech.glide.load.model;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class ByteBufferFileLoader implements ModelLoader<File, ByteBuffer> {

    private static final class ByteBufferFetcher implements DataFetcher<ByteBuffer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f24989a;

        ByteBufferFetcher(File r3) {
            this.f24989a = r3;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void c(Priority r3, DataFetcher.DataCallback r4) {
            r4.d(ByteBufferUtil.a(this.f24989a));     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            if (Log.isLoggable("ByteBufferFileLoader", 3) == false) goto L8;
            Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
        L8:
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

    public static class Factory implements ModelLoaderFactory<File, ByteBuffer> {
        public Factory() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return new ByteBufferFileLoader();
        }
    }

    public ByteBufferFileLoader() {
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return c((File) r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ boolean b(Object r3) {
        return d((File) r3);
    }

    public ModelLoader.LoadData c(File r3, int r4, int r5, Options r6) {
        return new ModelLoader.LoadData(new ObjectKey(r3), new ByteBufferFetcher(r3));
    }

    public boolean d(File r3) {
        return true;
    }
}
