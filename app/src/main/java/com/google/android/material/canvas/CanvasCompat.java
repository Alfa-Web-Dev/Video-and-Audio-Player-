package com.google.android.material.canvas;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class CanvasCompat {

    public interface CanvasOperation {
        void run(@NonNull Canvas r3);
    }

    private CanvasCompat() {
    }

    public static int saveLayerAlpha(@NonNull Canvas r3, @Nullable RectF r4, int r5) {
        return r3.saveLayerAlpha(r4, r5);
    }

    public static int saveLayerAlpha(@NonNull Canvas r3, float r4, float r5, float r6, float r7, int r8) {
        return r3.saveLayerAlpha(r4, r5, r6, r7, r8);
    }
}
