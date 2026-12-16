package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzm extends zzj {
    private static final WeakReference zzb = null;
    private WeakReference zza;

    static {
        zzb = new WeakReference(null);
    }

    zzm(byte[] r3) {
        super(r3);
        this.zza = zzb;
    }

    protected abstract byte[] zzb();

    @Override // com.google.android.gms.common.zzj
    final byte[] zzc() {
        monitor-enter(this);
        byte[] r3 = (byte[]) this.zza.get();     // Catch: Throwable -> L6
        if (r3 != null) goto L8;
        r3 = zzb();     // Catch: Throwable -> L6
        this.zza = new WeakReference(r3);     // Catch: Throwable -> L6
    L8:
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
