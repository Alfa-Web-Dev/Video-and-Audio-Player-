package com.bumptech.glide.load.model;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class FileLoader<Data> implements ModelLoader<File, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileOpener f25006a;

    public static class Factory<Data> implements ModelLoaderFactory<File, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOpener f25007a;

        public Factory(FileOpener r3) {
            this.f25007a = r3;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public final ModelLoader d(MultiModelLoaderFactory r3) {
            return new FileLoader(this.f25007a);
        }
    }

    public static class FileDescriptorFactory extends Factory<ParcelFileDescriptor> {
        public FileDescriptorFactory() {
            super(new AnonymousClass1());
        }
    }

    private static final class FileFetcher<Data> implements DataFetcher<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f25008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FileOpener f25009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f25010c;

        FileFetcher(File r3, FileOpener r4) {
            this.f25008a = r3;
            this.f25009b = r4;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return this.f25009b.a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            Object r3 = this.f25010c;
            if (r3 == null) goto L9;
            this.f25009b.b(r3);     // Catch: IOException -> L6
            return;
        L10:
            return;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void c(Priority r3, DataFetcher.DataCallback r4) {
            Object r5 = this.f25009b.c(this.f25008a);     // Catch: FileNotFoundException -> L4
            this.f25010c = r5;     // Catch: FileNotFoundException -> L4
            r4.d(r5);     // Catch: FileNotFoundException -> L4
            return;
        L4:
            e = move-exception;
            if (Log.isLoggable("FileLoader", 3) == false) goto L8;
            Log.d("FileLoader", "Failed to open file", e);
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

    public interface FileOpener<Data> {
        Class a();

        void b(Object r3);

        Object c(File r3);
    }

    public static class StreamFactory extends Factory<InputStream> {
        public StreamFactory() {
            super(new AnonymousClass1());
        }
    }

    public FileLoader(FileOpener r3) {
        this.f25006a = r3;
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
        return new ModelLoader.LoadData(new ObjectKey(r3), new FileFetcher(r3, this.f25006a));
    }

    public boolean d(File r3) {
        return true;
    }
}
