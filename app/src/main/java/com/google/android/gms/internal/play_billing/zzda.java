package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final enum zzda extends Enum implements Executor {
    public static final zzda zza = null;
    private static final /* synthetic */ zzda[] zzb = null;

    static {
        zzda r3 = new zzda("INSTANCE", 0);
        zza = r3;
        zzb = new zzda[]{r3};
    }

    private zzda(String r3, int r4) {
        super("INSTANCE", 0);
    }

    public static zzda[] values() {
        return (zzda[]) zzb.clone();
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
