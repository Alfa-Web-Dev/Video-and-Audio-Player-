package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlr {
    static final zzlr zza = null;
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzlr zzd;
    private final Map zze;

    static {
        zza = new zzlr(true);
    }

    zzlr() {
        this.zze = new HashMap();
    }

    public static zzlr zza() {
        zzlr r3 = zzd;
        if (r3 == null) goto L6;
        return r3;
    L6:
        monitor-enter(zzlr.class);
        zzlr r4 = zzd;     // Catch: Throwable -> L11
        if (r4 == null) goto L13;
        monitor-exit(zzlr.class);     // Catch: Throwable -> L11
        return r4;
    L13:
        int r5 = zznu.zza;     // Catch: Throwable -> L11
        zzlr r6 = zzlz.zzb(zzlr.class);     // Catch: Throwable -> L11
        zzd = r6;     // Catch: Throwable -> L11
        monitor-exit(zzlr.class);     // Catch: Throwable -> L11
        return r6;
    L11:
        th = move-exception;
        throw th;
    }

    public final zzme zzb(zznm r3, int r4) {
        zzlq r5 = new zzlq(r3, r4);
        return (zzme) this.zze.get(r5);
    }

    zzlr(boolean r3) {
        this.zze = Collections.EMPTY_MAP;
    }
}
