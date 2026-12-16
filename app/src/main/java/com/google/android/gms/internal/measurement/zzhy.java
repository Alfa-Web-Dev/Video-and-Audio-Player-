package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhy extends zzmf implements zznn {
    private static final zzhy zzg = null;
    private int zzb;
    private String zzd;
    private String zze;
    private zzhc zzf;

    static {
        zzhy r3 = new zzhy();
        zzg = r3;
        zzmf.zzcp(zzhy.class, r3);
    }

    private zzhy() {
        this.zzd = "";
        this.zze = "";
    }

    static /* synthetic */ zzhy zza() {
        return zzg;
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
        return zzg;
    L16:
        return new zzhx(r7);
    L18:
        return new zzhy();
    L20:
        return zzmf.zzcq(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }
}
