package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgt extends zzqm implements zzrr {
    private static final zzgt zzb = null;
    private int zzd;
    private String zze;
    private String zzf;

    static {
        zzgt r3 = new zzgt();
        zzb = r3;
        zzqm.zzz(zzgt.class, r3);
    }

    private zzgt() {
        this.zze = "";
        this.zzf = "";
    }

    public static zzgs zza() {
        return (zzgs) zzb.zzp();
    }

    static /* bridge */ /* synthetic */ zzgt zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzgt r3, String r4) {
        r4.getClass();
        r3.zzd |= 1;
        r3.zze = r4;
    }

    static /* synthetic */ void zze(zzgt r3, String r4) {
        r4.getClass();
        r3.zzd |= 2;
        r3.zzf = r4;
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
        return new zzgs(r7);
    L18:
        return new zzgt();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }
}
