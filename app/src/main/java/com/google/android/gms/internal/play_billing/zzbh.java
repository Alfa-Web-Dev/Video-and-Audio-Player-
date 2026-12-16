package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbh {
    private final String zza;
    private final zzbg zzb;
    private zzbg zzc;

    /* synthetic */ zzbh(String r3, zzbi r4) {
        zzbg r5 = new zzbg();
        this.zzb = r5;
        this.zzc = r5;
        r3.getClass();
        this.zza = r3;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder(32);
        r3.append(this.zza);
        r3.append('{');
        zzbg r4 = this.zzb.zzb;
        String r5 = "";
    L3:
        if (r4 == null) goto L11;
        Object r6 = r4.zza;
        r3.append(r5);
        if (r6 != null) goto L7;
    L9:
        r3.append(r6);
    L10:
        r4 = r4.zzb;
        r5 = ", ";
        goto L3
    L7:
        if (r6.getClass().isArray() == false) goto L9;
        String r7 = Arrays.deepToString(new Object[]{r6});
        r3.append(r7, 1, r7.length() - 1);
        goto L10
    L11:
        r3.append('}');
        return r3.toString();
    }

    public final zzbh zza(Object r3) {
        zzbg r4 = new zzbg();
        this.zzc.zzb = r4;
        this.zzc = r4;
        r4.zza = r3;
        return this;
    }
}
