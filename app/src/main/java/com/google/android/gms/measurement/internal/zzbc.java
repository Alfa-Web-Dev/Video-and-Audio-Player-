package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
final class zzbc {
    final String zza;
    final String zzb;
    final long zzc;
    final long zzd;
    final long zze;
    final long zzf;
    final long zzg;
    final Long zzh;
    final Long zzi;
    final Long zzj;
    final Boolean zzk;

    zzbc(String r14, String r15, long r16, long r18, long r20, long r22, long r24, Long r26, Long r27, Long r28, Boolean r29) {
        Preconditions.checkNotEmpty(r14);
        Preconditions.checkNotEmpty(r15);
        boolean r11 = false;
        if (r16 < 0) goto L5;
        boolean r10 = true;
    L6:
        Preconditions.checkArgument(r10);
        if (r18 < 0) goto L9;
        boolean r12 = true;
    L10:
        Preconditions.checkArgument(r12);
        if (r20 < 0) goto L13;
        boolean r13 = true;
    L14:
        Preconditions.checkArgument(r13);
        if (r24 < 0) goto L17;
        r11 = true;
    L17:
        Preconditions.checkArgument(r11);
        this.zza = r14;
        this.zzb = r15;
        this.zzc = r16;
        this.zzd = r18;
        this.zze = r20;
        this.zzf = r22;
        this.zzg = r24;
        this.zzh = r26;
        this.zzi = r27;
        this.zzj = r28;
        this.zzk = r29;
        return;
    L13:
        r13 = false;
        goto L14
    L9:
        r12 = false;
        goto L10
    L5:
        r10 = false;
        goto L6
    }

    final zzbc zza(long r19) {
        long r12 = this.zzg;
        Long r14 = this.zzh;
        Long r15 = this.zzi;
        Long r3 = this.zzj;
        Boolean r4 = this.zzk;
        return new zzbc(this.zza, this.zzb, this.zzc, this.zzd, this.zze, r19, r12, r14, r15, r3, r4);
    }

    final zzbc zzb(long r19, long r21) {
        Long r14 = Long.valueOf(r21);
        Long r15 = this.zzi;
        Long r3 = this.zzj;
        Boolean r4 = this.zzk;
        return new zzbc(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, r19, r14, r15, r3, r4);
    }

    final zzbc zzc(Long r19, Long r20, Boolean r21) {
        return new zzbc(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, r19, r20, r21);
    }
}
