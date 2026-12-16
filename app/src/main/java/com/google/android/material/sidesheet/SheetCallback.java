package com.google.android.material.sidesheet;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
interface SheetCallback {
    void onSlide(@NonNull View r3, float r4);

    void onStateChanged(@NonNull View r3, int r4);
}
