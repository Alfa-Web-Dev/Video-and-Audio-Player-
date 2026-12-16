package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgh extends zzmf implements zznn {
    private static final zzgh zzg = null;
    private int zzb;
    private String zzd;
    private zzmo zze;
    private boolean zzf;

    static {
        zzgh r3 = new zzgh();
        zzg = r3;
        zzmf.zzcp(zzgh.class, r3);
    }

    private zzgh() {
        this.zzd = "";
        this.zze = zzmf.zzcv();
    }

    static /* synthetic */ zzgh zzb() {
        return zzg;
    }

    public final String zza() {
        return this.zzd;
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
        return new zzgg(r7);
    L18:
        return new zzgh();
    L20:
        return zzmf.zzcq(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", zzgr.class, "zzf"});
    L22:
        return (byte) 1;
    }
}
