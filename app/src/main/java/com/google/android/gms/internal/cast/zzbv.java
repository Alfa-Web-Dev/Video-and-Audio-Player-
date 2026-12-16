package com.google.android.gms.internal.cast;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbv implements com.google.android.gms.cast.framework.media.internal.zza {
    final /* synthetic */ zzbw zza;

    zzbv(zzbw r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.cast.framework.media.internal.zza
    public final void zza(@Nullable Bitmap r3) {
        if (r3 == null) goto L5;
        zzbw.zza(this.zza).setImageBitmap(r3);
        return;
    }
}
