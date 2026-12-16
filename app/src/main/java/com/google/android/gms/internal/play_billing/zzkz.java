package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkz extends zzgp implements zzhs {
    private static final zzkz zzb = null;
    private int zzd;
    private zzgu zze;
    private int zzf;
    private String zzg;

    static {
        zzkz r3 = new zzkz();
        zzb = r3;
        zzgp.zzB(zzkz.class, r3);
    }

    private zzkz() {
        this.zze = zzgp.zzv();
        this.zzg = "";
    }

    static /* bridge */ /* synthetic */ zzkz zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzky r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzkx(r7);
    L18:
        return new zzkz();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
    L22:
        return (byte) 1;
    }
}
