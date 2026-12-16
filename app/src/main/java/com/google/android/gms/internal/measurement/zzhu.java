package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhu extends zzmf implements zznn {
    private static final zzhu zzf = null;
    private int zzb;
    private String zzd;
    private long zze;

    static {
        zzhu r3 = new zzhu();
        zzf = r3;
        zzmf.zzcp(zzhu.class, r3);
    }

    private zzhu() {
        this.zzd = "";
    }

    public static zzht zza() {
        return (zzht) zzf.zzck();
    }

    static /* synthetic */ zzhu zzd() {
        return zzf;
    }

    final /* synthetic */ void zzb(String r3) {
        r3.getClass();
        this.zzb |= 1;
        this.zzd = r3;
    }

    final /* synthetic */ void zzc(long r3) {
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
        return new zzht(r7);
    L18:
        return new zzhu();
    L20:
        return zzmf.zzcq(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
    L22:
        return (byte) 1;
    }
}
