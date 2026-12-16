package com.google.android.gms.internal.cast;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
final class zzbx implements com.google.android.gms.cast.framework.media.internal.zza {
    final /* synthetic */ zzbz zza;

    zzbx(zzbz r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.cast.framework.media.internal.zza
    public final void zza(Bitmap r3) {
        if (r3 == null) goto L10;
        zzbz r4 = this.zza;
        if (zzbz.zza(r4) == null) goto L6;
        zzbz.zza(r4).setVisibility(4);
    L6:
        zzbz.zzb(this.zza).setVisibility(0);
        zzbz.zzb(this.zza).setImageBitmap(r3);
        zzbz r5 = this.zza;
        if (zzbz.zzc(r5) == null) goto L11;
        zzbz.zzc(r5).zza();
        return;
    L11:
        return;
    }
}
