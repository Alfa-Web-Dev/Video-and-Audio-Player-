package com.bumptech.glide.load.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.signature.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaStoreFileLoader implements ModelLoader<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25028a;

    public static final class Factory implements ModelLoaderFactory<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25029a;

        public Factory(Context r3) {
            this.f25029a = r3;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return new MediaStoreFileLoader(this.f25029a);
        }
    }

    private static class FilePathFetcher implements DataFetcher<File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String[] f25030c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f25032b;

        static {
            f25030c = new String[]{"_data"};
        }

        FilePathFetcher(Context r3, Uri r4) {
            this.f25031a = r3;
            this.f25032b = r4;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void c(Priority r7, DataFetcher.DataCallback r8) {
            Cursor r9 = this.f25031a.getContentResolver().query(this.f25032b, f25030c, null, null, null);
            String r3 = null;
            if (r9 == null) goto L14;
        L8:
            th = move-exception;
            r9.close();
            throw th;
        L5:
            if (r9.moveToFirst() == false) goto L10;
            r3 = r9.getString(r9.getColumnIndexOrThrow("_data"));     // Catch: Throwable -> L8
        L10:
            r9.close();
        L14:
            if (TextUtils.isEmpty(r3) == false) goto L17;
            r8.e(new FileNotFoundException("Failed to find file path for: " + this.f25032b));
            return;
        L17:
            r8.d(new File(r3));
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public DataSource getDataSource() {
            return DataSource.f24535a;
        }
    }

    public MediaStoreFileLoader(Context r3) {
        this.f25028a = r3;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return c((Uri) r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ boolean b(Object r3) {
        return d((Uri) r3);
    }

    public ModelLoader.LoadData c(Uri r3, int r4, int r5, Options r6) {
        return new ModelLoader.LoadData(new ObjectKey(r3), new FilePathFetcher(this.f25028a, r3));
    }

    public boolean d(Uri r3) {
        return MediaStoreUtil.c(r3);
    }
}
