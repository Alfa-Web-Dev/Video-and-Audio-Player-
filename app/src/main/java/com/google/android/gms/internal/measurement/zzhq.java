package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhq extends zzmf implements zznn {
    private static final zzhq zzf = null;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        zzhq r3 = new zzhq();
        zzf = r3;
        zzmf.zzcp(zzhq.class, r3);
    }

    private zzhq() {
    }

    public static zzhp zze() {
        return (zzhp) zzf.zzck();
    }

    static /* synthetic */ zzhq zzh() {
        return zzf;
    }

    public final boolean zza() {
        if ((this.zzb & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final int zzb() {
        return this.zzd;
    }

    public final boolean zzc() {
        if ((this.zzb & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final long zzd() {
        return this.zze;
    }

    final /* synthetic */ void zzf(int r3) {
        this.zzb |= 1;
        this.zzd = r3;
    }

    final /* synthetic */ void zzg(long r3) {
        this.zzb |= 2;
        this.zze = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        byte[] r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzf;
    L16:
        return new zzhp(r7);
    L18:
        return new zzhq();
    L20:
        return zzmf.zzcq(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
    L22:
        return (byte) 1;
    }
}
