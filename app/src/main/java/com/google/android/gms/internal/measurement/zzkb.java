package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkb {
    public static final /* synthetic */ int zza = 0;

    @GuardedBy("PhenotypeConstants.class")
    private static final ArrayMap zzb = null;

    static {
        zzb = new ArrayMap();
    }

    public static synchronized Uri zza(String r4) {
        monitor-enter(zzkb.class);
        ArrayMap r3 = zzb;     // Catch: Throwable -> L9
        Uri r5 = (Uri) r3.get("com.google.android.gms.measurement");     // Catch: Throwable -> L9
        if (r5 != null) goto L11;
        Uri r6 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));     // Catch: Throwable -> L9
        r3.put("com.google.android.gms.measurement", r6);     // Catch: Throwable -> L9
        monitor-exit(zzkb.class);
        return r6;
    L11:
        monitor-exit(zzkb.class);
        return r5;
    L9:
        th = move-exception;
        throw th;
    }
}
