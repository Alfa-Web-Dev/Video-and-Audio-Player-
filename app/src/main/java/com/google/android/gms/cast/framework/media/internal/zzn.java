package com.google.android.gms.cast.framework.media.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.common.images.WebImage;

/* JADX INFO: loaded from: classes3.dex */
final class zzn {

    @Nullable
    public final Uri zza;
    public Bitmap zzb;

    public zzn(@Nullable WebImage r3) {
        if (r3 != null) goto L5;
        Uri r4 = null;
    L6:
        this.zza = r4;
        return;
    L5:
        r4 = r3.getUrl();
        goto L6
    }
}
