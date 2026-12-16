package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgy extends zzqm implements zzrr {
    private static final zzgy zzb = null;
    private int zzd;
    private int zze;
    private String zzf;
    private long zzg;

    static {
        zzgy r3 = new zzgy();
        zzb = r3;
        zzqm.zzz(zzgy.class, r3);
    }

    private zzgy() {
        this.zzf = "";
    }

    public static zzgx zza() {
        return (zzgx) zzb.zzp();
    }

    static /* bridge */ /* synthetic */ zzgy zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzgy r3, String r4) {
        r3.zzd |= 2;
        r3.zzf = r4;
    }

    static /* synthetic */ void zze(zzgy r3, long r4) {
        r3.zzd |= 4;
        r3.zzg = r4;
    }

    static /* synthetic */ void zzf(zzgy r3, int r4) {
        r3.zze = r4 - 2;
        r3.zzd |= 1;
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
        return new zzgx(r7);
    L18:
        return new zzgy();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
    L22:
        return (byte) 1;
    }
}
