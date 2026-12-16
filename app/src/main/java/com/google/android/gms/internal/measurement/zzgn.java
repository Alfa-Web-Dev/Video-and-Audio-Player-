package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgn extends zzmf implements zznn {
    private static final zzgn zzd = null;
    private zzmo zzb;

    static {
        zzgn r3 = new zzgn();
        zzd = r3;
        zzmf.zzcp(zzgn.class, r3);
    }

    private zzgn() {
        this.zzb = zzmf.zzcv();
    }

    static /* synthetic */ zzgn zza() {
        return zzd;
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
        return new zzgm(r7);
    L18:
        return new zzgn();
    L20:
        return zzmf.zzcq(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
    L22:
        return (byte) 1;
    }
}
