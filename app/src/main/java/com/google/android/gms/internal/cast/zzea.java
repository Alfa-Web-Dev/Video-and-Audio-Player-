package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzea extends zzef {
    final /* synthetic */ zzeb zza;

    zzea(zzeb r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.cast.zzef
    public final void zza(long r3) {
        zzeb r4 = this.zza;
        zzeb.zzc(r4, zzeb.zzb(r4) + 1);
        zzeb r5 = this.zza;
        if (r5.zza(r5.zza) == false) goto L5;
        return;
    L5:
        if (this.zza.zza.isStarted() == true) goto L11;
        zzeb r6 = this.zza;
        if (zzeb.zze(r6) == true) goto L12;
        r6.zza.start();
        return;
    L12:
        return;
    }
}
