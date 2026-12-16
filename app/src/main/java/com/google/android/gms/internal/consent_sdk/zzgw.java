package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgw extends zzqm implements zzrr {
    private static final zzgw zzb = null;
    private int zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private int zzh;

    static {
        zzgw r3 = new zzgw();
        zzb = r3;
        zzqm.zzz(zzgw.class, r3);
    }

    private zzgw() {
        this.zzf = "";
        this.zzg = "";
    }

    public static zzgv zza() {
        return (zzgv) zzb.zzp();
    }

    static /* bridge */ /* synthetic */ zzgw zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzgw r3, int r4) {
        r3.zzd |= 8;
        r3.zzh = r4;
    }

    static /* synthetic */ void zze(zzgw r3, String r4) {
        r4.getClass();
        r3.zzd |= 4;
        r3.zzg = r4;
    }

    static /* synthetic */ void zzf(zzgw r3, String r4) {
        r4.getClass();
        r3.zzd |= 2;
        r3.zzf = r4;
    }

    static /* synthetic */ void zzg(zzgw r3, int r4) {
        r3.zze = 1;
        r3.zzd = 1 | r3.zzd;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzhb r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzgv(r7);
    L18:
        return new zzgw();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
    L22:
        return (byte) 1;
    }
}
