package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkj extends zzgp implements zzhs {
    private static final zzkj zzb = null;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        zzkj r3 = new zzkj();
        zzb = r3;
        zzgp.zzB(zzkj.class, r3);
    }

    private zzkj() {
    }

    static /* bridge */ /* synthetic */ zzkj zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzki r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzkh(r7);
    L18:
        return new zzkj();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }
}
