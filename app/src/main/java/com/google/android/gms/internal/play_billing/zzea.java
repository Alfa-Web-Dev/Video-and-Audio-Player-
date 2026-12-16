package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzea extends zzgp implements zzhs {
    private static final zzea zzb = null;
    private int zzd;
    private String zze;
    private String zzf;

    static {
        zzea r3 = new zzea();
        zzb = r3;
        zzgp.zzB(zzea.class, r3);
    }

    private zzea() {
        this.zze = "";
        this.zzf = "";
    }

    static /* bridge */ /* synthetic */ zzea zza() {
        return zzb;
    }

    public static zzea zzb(byte[] r3) throws zzhb {
        return (zzea) zzgp.zzt(zzb, r3);
    }

    public final String zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzdz r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzdy(r7);
    L18:
        return new zzea();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }

    public final String zze() {
        return this.zzf;
    }
}
