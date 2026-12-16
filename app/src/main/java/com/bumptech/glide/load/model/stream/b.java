package com.bumptech.glide.load.model.stream;

import android.net.Uri;
import android.provider.MediaStore;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ Uri a(Uri r3) {
        return MediaStore.setRequireOriginal(r3);
    }
}
