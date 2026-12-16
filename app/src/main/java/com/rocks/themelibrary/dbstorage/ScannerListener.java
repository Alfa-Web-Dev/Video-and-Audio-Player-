package com.rocks.themelibrary.dbstorage;

import android.net.Uri;

/* JADX INFO: loaded from: classes6.dex */
public interface ScannerListener {
    void allComplete(String[] r3);

    void oneComplete(String r3, Uri r4);
}
