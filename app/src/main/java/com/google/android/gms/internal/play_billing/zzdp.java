package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzdp extends zzdb {
    private zzdk zzd;
    private ScheduledFuture zze;

    private zzdp(zzdk r3) {
        this.zzd = r3;
    }

    static /* bridge */ /* synthetic */ zzdk zzr(zzdp r3) {
        return r3.zzd;
    }

    static zzdk zzs(zzdk r3, long r4, TimeUnit r5, ScheduledExecutorService r6) {
        zzdp r7 = new zzdp(r3);
        zzdm r8 = new zzdm(r7);
        r7.zze = r6.schedule(r8, 28500, r5);
        r3.zzb(r8, zzda.zza);
        return r7;
    }

    static /* bridge */ /* synthetic */ ScheduledFuture zzt(zzdp r3) {
        return r3.zze;
    }

    static /* bridge */ /* synthetic */ void zzu(zzdp r3, ScheduledFuture r4) {
        r3.zze = null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcu
    protected final String zzd() {
        zzdk r3 = this.zzd;
        ScheduledFuture r4 = this.zze;
        if (r3 == null) goto L10;
        String r5 = "inputFuture=[" + r3.toString() + "]";
        if (r4 == null) goto L12;
        long r6 = r4.getDelay(TimeUnit.MILLISECONDS);
        if (r6 > 0) goto L9;
        return r5;
    L9:
        return r5 + ", remaining delay=[" + r6 + " ms]";
    L12:
        return r5;
    L10:
        return null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcu
    protected final void zzg() {
        zzdk r3 = this.zzd;
        boolean r4 = this.valueField instanceof zzcu.zza;
        boolean r5 = true;
        if (r3 == null) goto L5;
        boolean r6 = true;
    L7:
        if ((r4 & r6) == false) goto L15;
        Object r7 = this.valueField;
        if ((r7 instanceof zzcu.zza) == true) goto L11;
    L13:
        r5 = false;
    L14:
        r3.cancel(r5);
        goto L15
    L11:
        if (((zzcu.zza) r7).zzc == false) goto L13;
    L15:
        ScheduledFuture r8 = this.zze;
        if (r8 == null) goto L18;
        r8.cancel(false);
    L18:
        this.zzd = null;
        this.zze = null;
        return;
    L5:
        r6 = false;
        goto L7
    }
}
