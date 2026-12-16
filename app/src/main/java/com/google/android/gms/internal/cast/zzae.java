package com.google.android.gms.internal.cast;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzae extends com.google.android.gms.cast.framework.zzt {

    @VisibleForTesting
    public final Set zza;

    public zzae() {
        this.zza = Collections.synchronizedSet(new HashSet());
    }

    @Override // com.google.android.gms.cast.framework.zzu
    public final IObjectWrapper zzb() {
        return ObjectWrapper.wrap(this);
    }

    @Override // com.google.android.gms.cast.framework.zzu
    public final void zzc() {
        Iterator r3 = this.zza.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((zzad) r3.next()).zza();
        goto L4
    }

    @Override // com.google.android.gms.cast.framework.zzu
    public final void zzd() {
        Iterator r3 = this.zza.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((zzad) r3.next()).zzb();
        goto L4
    }

    public final void zze(zzad r3) {
        this.zza.add(r3);
    }
}
