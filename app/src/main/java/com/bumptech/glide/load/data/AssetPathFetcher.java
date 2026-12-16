package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f24574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f24575c;

    public AssetPathFetcher(AssetManager r3, String r4) {
        this.f24574b = r3;
        this.f24573a = r4;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        Object r3 = this.f24575c;
        if (r3 == null) goto L10;
        d(r3);     // Catch: IOException -> L7
        return;
    L11:
        return;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void c(Priority r3, DataFetcher.DataCallback r4) {
        Object r5 = e(this.f24574b, this.f24573a);     // Catch: IOException -> L4
        this.f24575c = r5;     // Catch: IOException -> L4
        r4.d(r5);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        if (Log.isLoggable("AssetPathFetcher", 3) == false) goto L8;
        Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
    L8:
        r4.e(e);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    protected abstract void d(Object r3);

    protected abstract Object e(AssetManager r3, String r4);

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.f24535a;
    }
}
