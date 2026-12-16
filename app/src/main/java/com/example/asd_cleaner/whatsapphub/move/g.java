package com.example.asd_cleaner.whatsapphub.move;

import android.app.PendingIntent;
import android.content.ContentResolver;
import android.provider.MediaStore;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ PendingIntent a(ContentResolver r3, Collection r4) {
        return MediaStore.createWriteRequest(r3, r4);
    }
}
