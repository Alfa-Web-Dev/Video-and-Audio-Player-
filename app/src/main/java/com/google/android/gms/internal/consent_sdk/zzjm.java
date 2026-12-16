package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjm extends zzqm implements zzrr {
    private static final zzjm zzb = null;
    private int zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        zzjm r3 = new zzjm();
        zzb = r3;
        zzqm.zzz(zzjm.class, r3);
    }

    private zzjm() {
    }

    static /* bridge */ /* synthetic */ zzjm zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r12, Object r13, Object r14) {
        int r15 = r12 - 1;
        if (r15 == 0) goto L22;
        if (r15 == 2) goto L20;
        if (r15 == 3) goto L18;
        zzjn r16 = null;
        if (r15 == 4) goto L16;
        if (r15 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzjh(r16);
    L18:
        return new zzjm();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0007᠌\u0005", new Object[]{"zzd", "zze", zzjk.zza, "zzf", "zzg", "zzh", zzjl.zza, "zzi", zzjj.zza, "zzj", zzji.zza});
    L22:
        return (byte) 1;
    }
}
