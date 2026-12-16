package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f24597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f24598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f24599c;

    public LocalUriFetcher(ContentResolver r3, Uri r4) {
        this.f24598b = r3;
        this.f24597a = r4;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        Object r3 = this.f24599c;
        if (r3 == null) goto L9;
        d(r3);     // Catch: IOException -> L6
        return;
    L10:
        return;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public final void c(Priority r3, DataFetcher.DataCallback r4) {
        Object r5 = e(this.f24597a, this.f24598b);     // Catch: FileNotFoundException -> L4
        this.f24599c = r5;     // Catch: FileNotFoundException -> L4
        r4.d(r5);     // Catch: FileNotFoundException -> L4
        return;
    L4:
        e = move-exception;
        if (Log.isLoggable("LocalUriFetcher", 3) == false) goto L8;
        Log.d("LocalUriFetcher", "Failed to open Uri", e);
    L8:
        r4.e(e);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    protected abstract void d(Object r3);

    protected abstract Object e(Uri r3, ContentResolver r4);

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.f24535a;
    }
}
