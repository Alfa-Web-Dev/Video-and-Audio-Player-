package com.mbridge.msdk.config.component.status;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class MBComponentLifecycleProvider extends ContentProvider {
    public MBComponentLifecycleProvider() {
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r3, @Nullable String r4, @Nullable String[] r5) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri r3) {
        return "";
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri r3, @Nullable ContentValues r4) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
    L6:
        th = move-exception;
        Log.e("MBLifecycleProvider", th.getMessage());
        return true;
    L3:
        if (com.mbridge.msdk.foundation.controller.a.f53422s != null) goto L12;
        com.mbridge.msdk.foundation.controller.a.f53422s = new b(getContext());     // Catch: Throwable -> L6
        return true;
    L12:
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri r3, @Nullable String[] r4, @Nullable String r5, @Nullable String[] r6, @Nullable String r7) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri r3, @Nullable ContentValues r4, @Nullable String r5, @Nullable String[] r6) {
        return 0;
    }
}
