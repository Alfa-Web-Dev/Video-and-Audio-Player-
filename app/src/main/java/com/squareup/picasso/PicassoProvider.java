package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class PicassoProvider extends ContentProvider {

    @SuppressLint({"StaticFieldLeak"})
    static Context context;

    public PicassoProvider() {
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r3, @Nullable String r4, @Nullable String[] r5) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri r3) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri r3, @Nullable ContentValues r4) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        context = getContext();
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
