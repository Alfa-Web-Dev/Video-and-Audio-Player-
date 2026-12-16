package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.internal.base.zaj;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zag {
    final zad zaa;
    protected int zab;

    public zag(Uri r3, int r4) {
        this.zab = 0;
        this.zaa = new zad(r3);
        this.zab = r4;
    }

    protected abstract void zaa(@Nullable Drawable r3, boolean r4, boolean r5, boolean r6);

    final void zab(Context r3, Bitmap r4, boolean r5) {
        Asserts.checkNotNull(r4);
        zaa(new BitmapDrawable(r3.getResources(), r4), false, false, true);
    }

    final void zac(Context r3, zaj r4, boolean r5) {
        int r6 = this.zab;
        if (r6 == 0) goto L5;
        Drawable r7 = r3.getResources().getDrawable(r6);
    L6:
        zaa(r7, r5, false, false);
        return;
    L5:
        r7 = null;
        goto L6
    }
}
