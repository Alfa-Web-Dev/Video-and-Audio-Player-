package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class StreamAssetPathFetcher extends AssetPathFetcher<InputStream> {
    public StreamAssetPathFetcher(AssetManager r3, String r4) {
        super(r3, r4);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AssetPathFetcher
    protected /* bridge */ /* synthetic */ void d(Object r3) {
        f((InputStream) r3);
    }

    @Override // com.bumptech.glide.load.data.AssetPathFetcher
    protected /* bridge */ /* synthetic */ Object e(AssetManager r3, String r4) {
        return g(r3, r4);
    }

    protected void f(InputStream r3) {
        r3.close();
    }

    protected InputStream g(AssetManager r3, String r4) {
        return r3.open(r4);
    }
}
