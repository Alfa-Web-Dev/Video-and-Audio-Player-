package com.google.android.material.color;

import android.content.res.loader.AssetsProvider;
import android.content.res.loader.ResourcesProvider;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ ResourcesProvider a(ParcelFileDescriptor r3, AssetsProvider r4) {
        return ResourcesProvider.loadFromTable(r3, r4);
    }
}
