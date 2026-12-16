package com.yalantis.ucrop.callback;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.model.ExifInfo;

/* JADX INFO: loaded from: classes6.dex */
public interface BitmapLoadCallback {
    void onBitmapLoaded(@NonNull Bitmap r3, @NonNull ExifInfo r4, @NonNull String r5, @Nullable String r6);

    void onFailure(@NonNull Exception r3);
}
