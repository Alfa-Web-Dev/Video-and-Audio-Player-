package com.google.android.gms.internal.cast;

import android.content.Context;
import androidx.mediarouter.media.MediaRouter;

/* JADX INFO: loaded from: classes3.dex */
public final class zzax {
    public MediaRouter zza;
    private final Context zzb;

    zzax(Context r3) {
        this.zzb = r3;
    }

    public final MediaRouter zza() {
        if (this.zza != null) goto L6;
        this.zza = MediaRouter.getInstance(this.zzb);
    L6:
        return this.zza;
    }

    public final void zzb(MediaRouter.Callback r3) {
        MediaRouter r4 = zza();
        if (r4 == null) goto L6;
        r4.removeCallback(r3);
        return;
    }
}
