package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public class FileDescriptorLocalUriFetcher extends LocalUriFetcher<ParcelFileDescriptor> {
    public FileDescriptorLocalUriFetcher(ContentResolver r3, Uri r4) {
        super(r3, r4);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return ParcelFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.LocalUriFetcher
    protected /* bridge */ /* synthetic */ void d(Object r3) {
        f((ParcelFileDescriptor) r3);
    }

    @Override // com.bumptech.glide.load.data.LocalUriFetcher
    protected /* bridge */ /* synthetic */ Object e(Uri r3, ContentResolver r4) {
        return g(r3, r4);
    }

    protected void f(ParcelFileDescriptor r3) {
        r3.close();
    }

    protected ParcelFileDescriptor g(Uri r3, ContentResolver r4) {
        AssetFileDescriptor r5 = r4.openAssetFileDescriptor(r3, "r");
        if (r5 == null) goto L7;
        return r5.getParcelFileDescriptor();
    L7:
        throw new FileNotFoundException("FileDescriptor is null for: " + r3);
    }
}
