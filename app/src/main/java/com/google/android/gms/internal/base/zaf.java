package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zaf extends Drawable {
    private static final zaf zaa = null;
    private static final zae zab = null;

    static {
        zaa = new zaf();
        zab = new zae(null);
    }

    private zaf() {
    }

    static /* synthetic */ zaf zaa() {
        return zaa;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r3) {
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return zab;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter r3) {
    }
}
