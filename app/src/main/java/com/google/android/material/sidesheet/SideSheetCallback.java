package com.google.android.material.sidesheet;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SideSheetCallback implements SheetCallback {
    public SideSheetCallback() {
    }

    void onLayout(@NonNull View r3) {
    }

    @Override // com.google.android.material.sidesheet.SheetCallback
    public abstract void onSlide(@NonNull View r3, float r4);

    @Override // com.google.android.material.sidesheet.SheetCallback
    public abstract void onStateChanged(@NonNull View r3, int r4);
}
