package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp {
    Object zza;
    zzt zzb;
    private zzv zzc;
    private boolean zzd;

    zzp() {
        this.zzc = zzv.zze();
    }

    protected final void finalize() {
        zzt r3 = this.zzb;
        if (r3 == null) goto L8;
        if (r3.isDone() == true) goto L8;
        r3.zzc(new zzq("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.zza))));
    L8:
        if (this.zzd == true) goto L13;
        zzv r4 = this.zzc;
        if (r4 == null) goto L14;
        r4.zzd(null);
        return;
    L14:
        return;
    }

    final void zza() {
        this.zza = null;
        this.zzb = null;
        this.zzc.zzd(null);
    }

    public final boolean zzb(Object r4) {
        boolean r3 = true;
        this.zzd = true;
        zzt r5 = this.zzb;
        if (r5 != null) goto L5;
    L7:
        r3 = false;
    L8:
        if (r3 == false) goto L10;
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    L10:
        return r3;
    L5:
        if (r5.zza(r4) == false) goto L7;
        goto L7
    }
}
