package com.google.android.gms.internal.cast;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class zzu implements View.OnClickListener {
    final /* synthetic */ zzy zza;

    zzu(zzy r3) {
        this.zza = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        this.zza.dismiss();
    }
}
