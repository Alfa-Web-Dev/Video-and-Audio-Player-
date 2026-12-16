package com.google.android.gms.cast.framework.media;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
final class zzbq implements DialogInterface.OnClickListener {
    final /* synthetic */ TracksChooserDialogFragment zza;

    zzbq(TracksChooserDialogFragment r3) {
        this.zza = r3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r3, int r4) {
        TracksChooserDialogFragment r5 = this.zza;
        if (TracksChooserDialogFragment.zza(r5) == null) goto L6;
        TracksChooserDialogFragment.zza(r5).cancel();
        TracksChooserDialogFragment.zzb(this.zza, null);
        return;
    }
}
