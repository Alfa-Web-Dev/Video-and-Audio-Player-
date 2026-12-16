package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzqs extends zzpy.zzi implements Runnable {
    private final Runnable zzb;

    public zzqs(Runnable r3) {
        r3.getClass();
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.run();     // Catch: Error -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        zzl(e);
        throw e;
    }

    @Override // com.google.android.gms.internal.cast.zzpy
    protected final String zze() {
        return "task=[" + this.zzb.toString() + "]";
    }
}
