package com.example.asd_cleaner.whatsapphub;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ Bitmap a(ContentResolver r3, Uri r4, Size r5, CancellationSignal r6) {
        return r3.loadThumbnail(r4, r5, r6);
    }
}
