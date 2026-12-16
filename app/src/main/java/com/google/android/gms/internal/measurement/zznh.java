package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zznh {
    zznh() {
    }

    public static final Object zza(Object r3, Object r4) {
        zzng r5 = (zzng) r3;
        zzng r6 = (zzng) r4;
        if (r6.isEmpty() == false) goto L5;
    L8:
        return r5;
    L5:
        if (r5.zze() == true) goto L7;
        r5 = r5.zzc();
    L7:
        r5.zzb(r6);
        goto L8
    }
}
