package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzv extends zzk {
    final CharSequence zzb;
    final zzp zzc;
    final boolean zzd;
    int zze;
    int zzf;

    zzv(zzw r3, CharSequence r4) {
        this.zze = 0;
        this.zzc = r3.zzf();
        this.zzd = r3.zzg();
        this.zzf = Integer.MAX_VALUE;
        this.zzb = r4;
    }

    @Override // com.google.android.gms.internal.common.zzk
    protected final /* bridge */ /* synthetic */ Object zza() {
        int r3 = this.zze;
    L3:
        int r4 = this.zze;
        if (r4 == (-1)) goto L30;
        int r5 = zzc(r4);
        if (r5 != (-1)) goto L8;
        r5 = this.zzb.length();
        this.zze = -1;
        int r6 = -1;
    L9:
        if (r6 == r3) goto L10;
        if (r3 >= r5) goto L15;
        this.zzb.charAt(r3);
    L15:
        if (r3 >= r5) goto L18;
        this.zzb.charAt(r5 - 1);
    L18:
        if (this.zzd == false) goto L21;
        if (r3 != r5) goto L21;
        r3 = this.zze;
    L21:
        int r7 = this.zzf;
        if (r7 != 1) goto L27;
        CharSequence r8 = this.zzb;
        int r9 = r8.length();
        this.zze = -1;
        if (r9 <= r3) goto L26;
        r8.charAt(r9 - 1);
    L26:
        r5 = r9;
    L29:
        return this.zzb.subSequence(r3, r5).toString();
    L27:
        this.zzf = r7 - 1;
        goto L29
    L10:
        int r10 = r6 + 1;
        this.zze = r10;
        if (r10 <= this.zzb.length()) goto L3;
        this.zze = -1;
        goto L3
    L8:
        r6 = zzd(r5);
        this.zze = r6;
        goto L9
    L30:
        zzb();
        return null;
    }

    abstract int zzc(int r3);

    abstract int zzd(int r3);
}
