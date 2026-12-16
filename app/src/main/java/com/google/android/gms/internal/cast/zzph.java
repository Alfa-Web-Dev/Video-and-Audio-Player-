package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zzph extends zzsh implements zztq {
    private static final zzph zzb = null;
    private int zzd;
    private String zze;

    static {
        zzph r3 = new zzph();
        zzb = r3;
        zzsh.zzG(zzph.class, r3);
    }

    private zzph() {
        this.zze = "";
    }

    static /* synthetic */ zzph zza() {
        return zzb;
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
        return new zzpg(r7);
    L18:
        return new zzph();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
    L22:
        return (byte) 1;
    }
}
