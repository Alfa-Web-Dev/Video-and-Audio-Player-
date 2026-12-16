package com.google.android.gms.cast.framework.media;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
final class zzbr implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbu zza;
    final /* synthetic */ zzbu zzb;
    final /* synthetic */ TracksChooserDialogFragment zzc;

    zzbr(TracksChooserDialogFragment r3, zzbu r4, zzbu r5) {
        this.zzc = r3;
        this.zza = r4;
        this.zzb = r5;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r3, int r4) {
        TracksChooserDialogFragment.zzc(this.zzc, this.zza, this.zzb);
    }
}
