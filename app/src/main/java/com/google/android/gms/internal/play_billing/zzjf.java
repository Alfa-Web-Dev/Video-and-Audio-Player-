package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjf extends zzgp implements zzhs {
    private static final zzjf zzb = null;
    private int zzd;
    private Object zze;

    static {
        zzjf r3 = new zzjf();
        zzb = r3;
        zzgp.zzB(zzjf.class, r3);
    }

    private zzjf() {
        this.zzd = 0;
    }

    public static zzjd zza() {
        return (zzjd) zzb.zzp();
    }

    static /* bridge */ /* synthetic */ zzjf zzb() {
        return zzb;
    }

    public static zzjf zzc() {
        return zzb;
    }

    static /* synthetic */ void zze(zzjf r3, String r4) {
        r4.getClass();
        r3.zzd = 3;
        r3.zze = r4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzje r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzjd(r7);
    L18:
        return new zzjf();
    L20:
        return new zzia(zzb, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zze", "zzd", zzim.class, zzhi.class});
    L22:
        return (byte) 1;
    }
}
