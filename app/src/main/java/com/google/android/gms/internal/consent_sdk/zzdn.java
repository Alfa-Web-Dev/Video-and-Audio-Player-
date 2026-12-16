package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzdn extends zzdc {
    final CharSequence zza;
    int zzb;
    int zzc;

    zzdn(zzdo r3, CharSequence r4) {
        this.zzb = 0;
        this.zzc = Integer.MAX_VALUE;
        this.zza = r4;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdc
    protected final /* bridge */ /* synthetic */ Object zza() {
        int r3 = this.zzb;
    L3:
        int r4 = this.zzb;
        if (r4 == (-1)) goto L26;
        int r5 = zzd(r4);
        if (r5 != (-1)) goto L8;
        r5 = this.zza.length();
        this.zzb = -1;
        int r6 = -1;
    L9:
        if (r6 != r3) goto L13;
        int r7 = r6 + 1;
        this.zzb = r7;
        if (r7 <= this.zza.length()) goto L3;
        this.zzb = -1;
        goto L3
    L13:
        if (r3 >= r5) goto L15;
        this.zza.charAt(r3);
    L15:
        if (r3 >= r5) goto L17;
        this.zza.charAt(r5 - 1);
    L17:
        int r8 = this.zzc;
        if (r8 != 1) goto L23;
        CharSequence r9 = this.zza;
        int r10 = r9.length();
        this.zzb = -1;
        if (r10 <= r3) goto L22;
        r9.charAt(r10 - 1);
    L22:
        r5 = r10;
    L25:
        return this.zza.subSequence(r3, r5).toString();
    L23:
        this.zzc = r8 - 1;
        goto L25
    L8:
        r6 = zzc(r5);
        this.zzb = r6;
        goto L9
    L26:
        zzb();
        return null;
    }

    abstract int zzc(int r3);

    abstract int zzd(int r3);
}
