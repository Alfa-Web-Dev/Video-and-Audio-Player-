package com.google.android.gms.internal.cast;

import android.app.Activity;

/* JADX INFO: loaded from: classes3.dex */
final class zzaq implements com.google.android.gms.cast.framework.internal.featurehighlight.zzg {
    final /* synthetic */ Activity zza;
    final /* synthetic */ com.google.android.gms.cast.framework.internal.featurehighlight.zzh zzb;
    final /* synthetic */ zzar zzc;

    zzaq(zzar r3, Activity r4, com.google.android.gms.cast.framework.internal.featurehighlight.zzh r5) {
        this.zzc = r3;
        this.zza = r4;
        this.zzb = r5;
    }

    @Override // com.google.android.gms.cast.framework.internal.featurehighlight.zzg
    public final void zza() {
        if (zzar.zzc(this.zzc) == true) goto L5;
        return;
    L5:
        com.google.android.gms.cast.framework.zzav.zza(this.zza);
        com.google.android.gms.cast.framework.internal.featurehighlight.zzh r3 = this.zzb;
        final Activity r4 = this.zza;
        r3.zzh(new zzao(this, r4));
    }

    @Override // com.google.android.gms.cast.framework.internal.featurehighlight.zzg
    public final void zzb() {
        if (zzar.zzc(this.zzc) == true) goto L5;
        return;
    L5:
        com.google.android.gms.cast.framework.zzav.zza(this.zza);
        com.google.android.gms.cast.framework.internal.featurehighlight.zzh r3 = this.zzb;
        final Activity r4 = this.zza;
        r3.zzg(new zzap(this, r4));
    }
}
