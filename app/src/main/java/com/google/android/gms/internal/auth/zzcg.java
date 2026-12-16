package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcg implements zzcl {
    public static final String[] zza = null;

    @GuardedBy("ConfigurationContentLoader.class")
    private static final Map zzb = null;
    private final ContentResolver zzc;
    private final Uri zzd;
    private final Runnable zze;
    private final ContentObserver zzf;
    private final Object zzg;
    private volatile Map zzh;

    @GuardedBy("this")
    private final List zzi;

    static {
        zzb = new ArrayMap();
        zza = new String[]{"key", "value"};
    }

    private zzcg(ContentResolver r3, Uri r4, Runnable r5) {
        zzcf r6 = new zzcf(this, null);
        this.zzf = r6;
        this.zzg = new Object();
        this.zzi = new ArrayList();
        r3.getClass();
        r4.getClass();
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        r3.registerContentObserver(r4, false, r6);
    }

    public static zzcg zza(ContentResolver r4, Uri r5, Runnable r6) {
        monitor-enter(zzcg.class);
        Map r3 = zzb;     // Catch: Throwable -> L9
        zzcg r7 = (zzcg) r3.get(r5);     // Catch: Throwable -> L9
        if (r7 == null) goto L22;
    L12:
        monitor-exit(zzcg.class);     // Catch: Throwable -> L9
        return r7;
    L22:
        zzcg r8 = new zzcg(r4, r5, r6);     // Catch: Throwable -> L9 SecurityException -> L17
        r3.put(r5, r8);     // Catch: Throwable -> L9 SecurityException -> L16
    L11:
        r7 = r8;
    L9:
        th = move-exception;
        throw th;
    }

    static synchronized void zzd() {
        monitor-enter(zzcg.class);
        Iterator r3 = zzb.values().iterator();     // Catch: Throwable -> L8
    L6:
        if (r3.hasNext() == false) goto L10;
        zzcg r4 = (zzcg) r3.next();     // Catch: Throwable -> L8
        r4.zzc.unregisterContentObserver(r4.zzf);     // Catch: Throwable -> L8
        goto L6
    L10:
        zzb.clear();     // Catch: Throwable -> L8
        monitor-exit(zzcg.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // com.google.android.gms.internal.auth.zzcl
    public final /* bridge */ /* synthetic */ Object zzb(String r5) {
        Map r3 = this.zzh;
        Map r4 = r3;
        if (r3 != null) goto L26;
        Object r6 = this.zzg;
        monitor-enter(r6);
        Map r7 = this.zzh;     // Catch: Throwable -> L13
        if (r7 == null) goto L9;
        ?? r8 = r7;
    L20:
        monitor-exit(r6);     // Catch: Throwable -> L13
        r4 = r8;
        goto L26
    L9:
        StrictMode.ThreadPolicy r9 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L13
        Map r10 = (Map) zzcj.zza(new zzce(this));     // Catch: Throwable -> L15 Throwable -> L17
        StrictMode.setThreadPolicy(r9);     // Catch: Throwable -> L13
    L19:
        this.zzh = r10;     // Catch: Throwable -> L13
        r9 = r10;
        r8 = r9;
    L15:
        th = move-exception;
        StrictMode.setThreadPolicy(r9);     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L17:
        Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");     // Catch: Throwable -> L15
        StrictMode.setThreadPolicy(r9);     // Catch: Throwable -> L13
        r10 = null;
    L13:
        th = move-exception;
        throw th;
    L26:
        if (r4 != 0) goto L29;
        r4 = Collections.EMPTY_MAP;
    L29:
        return (String) r4.get(r5);
    }

    final /* synthetic */ Map zzc() {
        Cursor r3 = this.zzc.query(this.zzd, zza, null, null, null);
        if (r3 == null) goto L5;
        int r4 = r3.getCount();     // Catch: Throwable -> L11
        if (r4 != 0) goto L14;
        Map r5 = Collections.EMPTY_MAP;     // Catch: Throwable -> L11
        r3.close();
        return r5;
    L14:
        if (r4 > 256) goto L16;
        Map r6 = new ArrayMap(r4);     // Catch: Throwable -> L11
    L18:
        if (r3.moveToNext() == false) goto L21;
        r6.put(r3.getString(0), r3.getString(1));     // Catch: Throwable -> L11
        goto L18
    L21:
        r3.close();
        return r6;
    L16:
        r6 = new HashMap(r4, 1.0f);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        r3.close();
        throw th;
    L5:
        return Collections.EMPTY_MAP;
    }

    public final void zze() {
        Object r3 = this.zzg;
        monitor-enter(r3);
        this.zzh = null;     // Catch: Throwable -> L18
        zzdc.zzc();     // Catch: Throwable -> L18
        monitor-exit(r3);     // Catch: Throwable -> L18
        monitor-enter(this);
        Iterator r4 = this.zzi.iterator();     // Catch: Throwable -> L12
    L10:
        if (r4.hasNext() == false) goto L14;
        ((zzch) r4.next()).zza();     // Catch: Throwable -> L12
        goto L10
    L14:
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    }
}
