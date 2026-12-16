package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeq extends zzgp implements zzhs {
    private static final zzeq zzb = null;
    private int zzd;
    private int zze;
    private String zzf;

    static {
        zzeq r3 = new zzeq();
        zzb = r3;
        zzgp.zzB(zzeq.class, r3);
    }

    private zzeq() {
        this.zzf = "";
    }

    static /* bridge */ /* synthetic */ zzeq zzb() {
        return zzb;
    }

    public static zzeq zzc(byte[] r3) throws zzhb {
        return (zzeq) zzgp.zzt(zzb, r3);
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzet r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzep(r7);
    L18:
        return new zzeq();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }

    public final String zze() {
        return this.zzf;
    }
}
