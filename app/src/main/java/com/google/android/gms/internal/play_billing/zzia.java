package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzia implements zzhp {
    private final zzhr zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    zzia(zzhr r4, String r5, Object[] r6) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        char r7 = r5.charAt(0);
        if (r7 >= 55296) goto L6;
        this.zzd = r7;
        return;
    L6:
        int r8 = r7 & 8191;
        int r3 = 1;
        int r9 = 13;
    L7:
        int r10 = r3 + 1;
        char r11 = r5.charAt(r3);
        if (r11 < 55296) goto L10;
        r8 = r8 | ((r11 & 8191) << r9);
        r9 = r9 + 13;
        r3 = r10;
        goto L7
    L10:
        this.zzd = r8 | (r11 << r9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhp
    public final zzhr zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhp
    public final boolean zzb() {
        if ((this.zzd & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhp
    public final int zzc() {
        int r3 = this.zzd;
        if ((r3 & 1) == 0) goto L7;
        return 1;
    L7:
        if ((r3 & 4) != 4) goto L10;
        return 3;
    L10:
        return 2;
    }

    final String zzd() {
        return this.zzb;
    }

    final Object[] zze() {
        return this.zzc;
    }
}
