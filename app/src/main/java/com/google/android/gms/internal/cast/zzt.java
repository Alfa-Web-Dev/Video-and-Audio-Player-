package com.google.android.gms.internal.cast;

import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzt implements View.OnClickListener {
    final /* synthetic */ zzy zza;

    zzt(zzy r3) {
        this.zza = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        Iterator r4 = zzy.zza(this.zza).iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((zzv) r4.next()).zze();
        goto L4
    }
}
