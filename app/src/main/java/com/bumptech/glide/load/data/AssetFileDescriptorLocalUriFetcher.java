package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public final class AssetFileDescriptorLocalUriFetcher extends LocalUriFetcher<AssetFileDescriptor> {
    public AssetFileDescriptorLocalUriFetcher(ContentResolver r3, Uri r4) {
        super(r3, r4);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.LocalUriFetcher
    protected /* bridge */ /* synthetic */ void d(Object r3) {
        f((AssetFileDescriptor) r3);
    }

    @Override // com.bumptech.glide.load.data.LocalUriFetcher
    protected /* bridge */ /* synthetic */ Object e(Uri r3, ContentResolver r4) {
        return g(r3, r4);
    }

    protected void f(AssetFileDescriptor r3) {
        r3.close();
    }

    protected AssetFileDescriptor g(Uri r3, ContentResolver r4) {
        AssetFileDescriptor r5 = r4.openAssetFileDescriptor(r3, "r");
        if (r5 == null) goto L6;
        return r5;
    L6:
        throw new FileNotFoundException("FileDescriptor is null for: " + r3);
    }
}
