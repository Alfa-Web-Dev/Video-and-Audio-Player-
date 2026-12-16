package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zziw extends zzmf implements zznn {
    private static final zziw zzd = null;
    private zzmo zzb;

    static {
        zziw r3 = new zziw();
        zzd = r3;
        zzmf.zzcp(zziw.class, r3);
    }

    private zziw() {
        this.zzb = zzmf.zzcv();
    }

    public static zziw zzc() {
        return zzd;
    }

    static /* synthetic */ zziw zzd() {
        return zzd;
    }

    public final List zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzb.size();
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
        return zzd;
    L16:
        return new zziv(r7);
    L18:
        return new zziw();
    L20:
        return zzmf.zzcq(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zziy.class});
    L22:
        return (byte) 1;
    }
}
