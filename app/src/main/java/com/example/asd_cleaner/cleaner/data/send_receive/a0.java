package com.example.asd_cleaner.cleaner.data.send_receive;

import android.app.PendingIntent;
import android.content.ContentResolver;
import android.provider.MediaStore;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a0 {
    public static /* bridge */ /* synthetic */ PendingIntent a(ContentResolver r3, Collection r4) {
        return MediaStore.createDeleteRequest(r3, r4);
    }
}
