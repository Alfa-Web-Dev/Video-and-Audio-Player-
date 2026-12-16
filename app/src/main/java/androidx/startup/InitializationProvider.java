package androidx.startup;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class InitializationProvider extends ContentProvider {
    public InitializationProvider() {
    }

    @Override // android.content.ContentProvider
    public final int delete(@NonNull Uri r3, @Nullable String r4, @Nullable String[] r5) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final String getType(@NonNull Uri r3) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Uri insert(@NonNull Uri r3, @Nullable ContentValues r4) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context r3 = getContext();
        if (r3 == null) goto L10;
        if (r3.getApplicationContext() == null) goto L11;
        AppInitializer.getInstance(r3).discoverAndInitialize();
        return true;
    L11:
        return true;
    L10:
        throw new StartupException("Context cannot be null");
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Cursor query(@NonNull Uri r3, @Nullable String[] r4, @Nullable String r5, @Nullable String[] r6, @Nullable String r7) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(@NonNull Uri r3, @Nullable ContentValues r4, @Nullable String r5, @Nullable String[] r6) {
        throw new IllegalStateException("Not allowed.");
    }
}
