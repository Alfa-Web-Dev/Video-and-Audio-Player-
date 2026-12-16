package com.google.android.gms.internal.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdd implements zzcl {

    @GuardedBy("SharedPreferencesLoader.class")
    private static final Map zza = null;
    private final SharedPreferences zzb;
    private final SharedPreferences.OnSharedPreferenceChangeListener zzc;

    static {
        zza = new ArrayMap();
    }

    @Nullable
    static zzdd zza(Context r3, String r4, Runnable r5) {
        if (zzcc.zzb() == false) goto L5;
        throw null;
    L5:
        monitor-enter(zzdd.class);
        zzdd r6 = (zzdd) zza.get(null);     // Catch: Throwable -> L10
        if (r6 == null) goto L12;
        monitor-exit(zzdd.class);     // Catch: Throwable -> L10
        return r6;
    L12:
        StrictMode.ThreadPolicy r7 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L10
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        StrictMode.setThreadPolicy(r7);     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    static synchronized void zzc() {
        monitor-enter(zzdd.class);
        Map r3 = zza;     // Catch: Throwable -> L9
        Iterator r4 = r3.values().iterator();     // Catch: Throwable -> L9
        if (r4.hasNext() == true) goto L11;
        r3.clear();     // Catch: Throwable -> L9
        monitor-exit(zzdd.class);
        return;
    L11:
        SharedPreferences r5 = ((zzdd) r4.next()).zzb;     // Catch: Throwable -> L9
        throw null;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.auth.zzcl
    @Nullable
    public final Object zzb(String r3) {
        throw null;
    }
}
