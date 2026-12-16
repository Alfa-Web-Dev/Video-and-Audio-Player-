package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeg extends zzgp implements zzhs {
    private static final zzeg zzb = null;
    private int zzd;
    private String zze;

    static {
        zzeg r3 = new zzeg();
        zzb = r3;
        zzgp.zzB(zzeg.class, r3);
    }

    private zzeg() {
        this.zze = "";
    }

    static /* bridge */ /* synthetic */ zzeg zza() {
        return zzb;
    }

    public static zzeg zzb() {
        return zzb;
    }

    public final String zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzef r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzee(r7);
    L18:
        return new zzeg();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဈ\u0000", new Object[]{"zzd", "zze"});
    L22:
        return (byte) 1;
    }
}
