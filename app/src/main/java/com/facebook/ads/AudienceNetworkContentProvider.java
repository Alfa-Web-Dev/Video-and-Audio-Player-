package com.facebook.ads;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AudienceNetworkContentProvider extends ContentProvider {
    public AudienceNetworkContentProvider() {
    }

    @Override // android.content.ContentProvider
    public int delete(Uri r3, @Nullable String r4, @Nullable String[] r5) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(Uri r3) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(Uri r3, @Nullable ContentValues r4) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context r3 = getContext();
        if (r3 == null) goto L7;
        DynamicLoaderFactory.initialize(r3, null, null, true);
        return false;
    L7:
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(Uri r3, @Nullable String[] r4, @Nullable String r5, @Nullable String[] r6, @Nullable String r7) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri r3, @Nullable ContentValues r4, @Nullable String r5, @Nullable String[] r6) {
        return 0;
    }
}
