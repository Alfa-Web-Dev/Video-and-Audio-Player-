package com.google.android.gms.internal.location;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final enum zzfb extends Enum implements Executor {
    public static final zzfb zza = null;
    private static final /* synthetic */ zzfb[] zzb = null;

    static {
        zzfb r3 = new zzfb("INSTANCE", 0);
        zza = r3;
        zzb = new zzfb[]{r3};
    }

    private zzfb(String r3, int r4) {
        super("INSTANCE", 0);
    }

    public static zzfb[] values() {
        return (zzfb[]) zzb.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        r3.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
