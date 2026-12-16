package com.rocks.themelibrary;

import android.content.Intent;
import android.os.storage.StorageVolume;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ Intent a(StorageVolume r3) {
        return r3.createOpenDocumentTreeIntent();
    }
}
