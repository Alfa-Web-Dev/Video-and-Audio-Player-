package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zznc extends zzsh implements zztq {
    private static final zznc zzb = null;
    private int zzd;
    private String zze;
    private String zzf;

    static {
        zznc r3 = new zznc();
        zzb = r3;
        zzsh.zzG(zznc.class, r3);
    }

    private zznc() {
        this.zze = "";
        this.zzf = "";
    }

    public static zznb zza() {
        return (zznb) zzb.zzu();
    }

    static /* synthetic */ zznc zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zznc r3, String r4) {
        r4.getClass();
        r3.zzd |= 1;
        r3.zze = r4;
    }

    @Override // com.google.android.gms.internal.cast.zzsh
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzlu r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zznb(r7);
    L18:
        return new zznc();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }
}
