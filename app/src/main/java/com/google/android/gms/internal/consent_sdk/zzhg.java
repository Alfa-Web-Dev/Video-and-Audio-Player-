package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhg extends zzqm implements zzrr {
    private static final zzhg zzb = null;

    static {
        zzhg r3 = new zzhg();
        zzb = r3;
        zzqm.zzz(zzhg.class, r3);
    }

    private zzhg() {
    }

    static /* bridge */ /* synthetic */ zzhg zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        zzhk r7 = null;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzhf(r7);
    L18:
        return new zzhg();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0000", null);
    L22:
        return (byte) 1;
    }
}
