package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;

/* JADX INFO: loaded from: classes2.dex */
public class FileDescriptorAssetPathFetcher extends AssetPathFetcher<AssetFileDescriptor> {
    public FileDescriptorAssetPathFetcher(AssetManager r3, String r4) {
        super(r3, r4);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.AssetPathFetcher
    protected /* bridge */ /* synthetic */ void d(Object r3) {
        f((AssetFileDescriptor) r3);
    }

    @Override // com.bumptech.glide.load.data.AssetPathFetcher
    protected /* bridge */ /* synthetic */ Object e(AssetManager r3, String r4) {
        return g(r3, r4);
    }

    protected void f(AssetFileDescriptor r3) {
        r3.close();
    }

    protected AssetFileDescriptor g(AssetManager r3, String r4) {
        return r3.openFd(r4);
    }
}
