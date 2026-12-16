package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdx extends zzgp implements zzhs {
    private static final zzdx zzb = null;
    private int zzd;
    private Object zze;

    static {
        zzdx r3 = new zzdx();
        zzb = r3;
        zzgp.zzB(zzdx.class, r3);
    }

    private zzdx() {
        this.zzd = 0;
    }

    static /* bridge */ /* synthetic */ zzdx zza() {
        return zzb;
    }

    public static zzdx zzb(byte[] r3) throws zzhb {
        return (zzdx) zzgp.zzt(zzb, r3);
    }

    public final zzeg zzc() {
        if (this.zzd != 2) goto L7;
        return (zzeg) this.zze;
    L7:
        return zzeg.zzb();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzdw r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzdv(r7);
    L18:
        return new zzdx();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001;\u0000\u0002<\u0000", new Object[]{"zze", "zzd", zzeg.class});
    L22:
        return (byte) 1;
    }
}
