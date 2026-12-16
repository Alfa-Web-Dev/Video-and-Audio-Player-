package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgr extends zzmf implements zznn {
    private static final zzgr zzf = null;
    private int zzb;
    private String zzd;
    private String zze;

    static {
        zzgr r3 = new zzgr();
        zzf = r3;
        zzmf.zzcp(zzgr.class, r3);
    }

    private zzgr() {
        this.zzd = "";
        this.zze = "";
    }

    static /* synthetic */ zzgr zza() {
        return zzf;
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
        return new zzgq(r7);
    L18:
        return new zzgr();
    L20:
        return zzmf.zzcq(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
    L22:
        return (byte) 1;
    }
}
