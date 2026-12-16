package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzha extends zzqm implements zzrr {
    private static final zzha zzb = null;
    private int zzd;
    private String zze;

    static {
        zzha r3 = new zzha();
        zzb = r3;
        zzqm.zzz(zzha.class, r3);
    }

    private zzha() {
        this.zze = "";
    }

    public static zzgz zza() {
        return (zzgz) zzb.zzp();
    }

    static /* bridge */ /* synthetic */ zzha zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzha r3, String r4) {
        r3.zzd |= 1;
        r3.zze = "4.0.0";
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
        return new zzgz(r7);
    L18:
        return new zzha();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zzd", "zze"});
    L22:
        return (byte) 1;
    }
}
