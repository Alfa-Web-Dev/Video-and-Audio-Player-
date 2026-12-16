package com.google.android.material.resources;

import android.graphics.Typeface;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class CancelableFontCallback extends TextAppearanceFontCallback {
    private final ApplyFont applyFont;
    private boolean cancelled;
    private final Typeface fallbackFont;

    public interface ApplyFont {
        void apply(Typeface r3);
    }

    public CancelableFontCallback(ApplyFont r3, Typeface r4) {
        this.fallbackFont = r4;
        this.applyFont = r3;
    }

    private void updateIfNotCancelled(Typeface r3) {
        if (this.cancelled == true) goto L6;
        this.applyFont.apply(r3);
        return;
    }

    public void cancel() {
        this.cancelled = true;
    }

    @Override // com.google.android.material.resources.TextAppearanceFontCallback
    public void onFontRetrievalFailed(int r3) {
        updateIfNotCancelled(this.fallbackFont);
    }

    @Override // com.google.android.material.resources.TextAppearanceFontCallback
    public void onFontRetrieved(Typeface r3, boolean r4) {
        updateIfNotCancelled(r3);
    }
}
