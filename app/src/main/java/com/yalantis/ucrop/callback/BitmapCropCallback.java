package com.yalantis.ucrop.callback;

import android.net.Uri;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface BitmapCropCallback {
    void onBitmapCropped(@NonNull Uri r3, int r4, int r5, int r6, int r7);

    void onCropFailure(@NonNull Throwable r3);
}
