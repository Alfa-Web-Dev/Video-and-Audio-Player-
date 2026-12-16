package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjr implements zzjv {
    public static final String[] zza = null;
    private static final ConcurrentMap zzb = null;
    private final ContentResolver zzc;
    private final Uri zzd;
    private final Runnable zze;

    @GuardedBy("this")
    private ContentObserver zzf;
    private volatile boolean zzg;
    private final Object zzh;
    private volatile Map zzi;

    @GuardedBy("this")
    private final List zzj;

    static {
        zzb = new ConcurrentHashMap();
        zza = new String[]{"key", "value"};
    }

    private zzjr(ContentResolver r3, Uri r4, Runnable r5) {
        this.zzf = null;
        this.zzg = true;
        this.zzh = new Object();
        this.zzj = new ArrayList();
        Preconditions.t(r3);
        Preconditions.t(r4);
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    public static zzjr zza(final ContentResolver r3, final Uri r4, final Runnable r5) {
        zzjr r6 = (zzjr) zzb.computeIfAbsent(r4, new zzjq(r3, r4, r5));
    L16:
        return null;
    L4:
        if (r6.zzg == false) goto L15;
        monitor-enter(r6);     // Catch: SecurityException -> L16
    L9:
        th = move-exception;
        throw th;     // Catch: SecurityException -> L16
    L7:
        if (r6.zzg == false) goto L11;
        zzjo r7 = new zzjo(r6, null);     // Catch: Throwable -> L9
        r6.zzc.registerContentObserver(r6.zzd, false, r7);     // Catch: Throwable -> L9
        r6.zzf = r7;     // Catch: Throwable -> L9
        r6.zzg = false;     // Catch: Throwable -> L9
    L11:
        monitor-exit(r6);     // Catch: Throwable -> L9
        return r6;
    L15:
        return r6;
    }

    static void zzd() {
        Iterator r3 = zzb.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L19;
        zzjr r4 = (zzjr) r3.next();
        monitor-enter(r4);
        if (r4.zzg == false) goto L12;
        r4.zzg = false;     // Catch: Throwable -> L10
    L15:
        monitor-exit(r4);     // Catch: Throwable -> L10
        r3.remove();
        goto L4
    L12:
        ContentObserver r5 = r4.zzf;     // Catch: Throwable -> L10
        if (r5 == null) goto L15;
        r4.zzc.unregisterContentObserver(r5);     // Catch: Throwable -> L10
        r4.zzf = null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ zzjr zzf(ContentResolver r3, Uri r4, Runnable r5, Uri r6) {
        return new zzjr(r3, r4, r5);
    }

    public final Map zzb() {
        Map r3 = this.zzi;
        if (r3 != null) goto L30;
        Object r4 = this.zzh;
        monitor-enter(r4);
        r3 = this.zzi;     // Catch: Throwable -> L12
        if (r3 != null) goto L26;
        StrictMode.ThreadPolicy r5 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L12
        Map r6 = (Map) zzjv.zzh(new zzjp(this));     // Catch: Throwable -> L14 IllegalStateException -> L16 SQLiteException -> L18 Throwable -> L20
    L10:
        StrictMode.setThreadPolicy(r5);     // Catch: Throwable -> L12
        this.zzi = r6;     // Catch: Throwable -> L12
        r3 = r6;
        goto L26
    L14:
        th = move-exception;
        StrictMode.setThreadPolicy(r5);     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L20:
        e = move-exception;
        Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e);     // Catch: Throwable -> L14
        r6 = Collections.EMPTY_MAP;     // Catch: Throwable -> L14
    L26:
        monitor-exit(r4);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L30:
        if (r3 == null) goto L33;
        return r3;
    L33:
        return Collections.EMPTY_MAP;
    }

    public final void zzc() {
        Object r3 = this.zzh;
        monitor-enter(r3);
        this.zzi = null;     // Catch: Throwable -> L18
        this.zze.run();     // Catch: Throwable -> L18
        monitor-exit(r3);     // Catch: Throwable -> L18
        monitor-enter(this);
        Iterator r4 = this.zzj.iterator();     // Catch: Throwable -> L12
    L10:
        if (r4.hasNext() == false) goto L14;
        ((zzjs) r4.next()).zza();     // Catch: Throwable -> L12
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

    @Override // com.google.android.gms.internal.measurement.zzjv
    public final /* bridge */ /* synthetic */ Object zze(String r3) {
        return (String) zzb().get(r3);
    }

    final /* synthetic */ Map zzg() {
        ContentResolver r3 = this.zzc;
        Uri r4 = this.zzd;
        ContentProviderClient r5 = r3.acquireUnstableContentProviderClient(r4);
        if (r5 != null) goto L52;
        Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
        return Collections.EMPTY_MAP;
    L52:
        Cursor r6 = r5.query(r4, zza, null, null, null);     // Catch: Throwable -> L19 RemoteException -> L21
        if (r6 != null) goto L13;
        Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");     // Catch: Throwable -> L11
        Map r7 = Collections.EMPTY_MAP;     // Catch: Throwable -> L11
        r5.release();
        return r7;
    L13:
        int r8 = r6.getCount();     // Catch: Throwable -> L11
        if (r8 != 0) goto L24;
        Map r9 = Collections.EMPTY_MAP;     // Catch: Throwable -> L11
        r6.close();     // Catch: Throwable -> L19 RemoteException -> L21
        r5.release();
        return r9;
    L24:
        if (r8 > 256) goto L26;
        Map r10 = new ArrayMap(r8);     // Catch: Throwable -> L11
    L28:
        if (r6.moveToNext() == false) goto L31;
        r10.put(r6.getString(0), r6.getString(1));     // Catch: Throwable -> L11
        goto L28
    L31:
        if (r6.isAfterLast() == true) goto L36;
        Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");     // Catch: Throwable -> L11
        Map r11 = Collections.EMPTY_MAP;     // Catch: Throwable -> L11
        r6.close();     // Catch: Throwable -> L19 RemoteException -> L21
        r5.release();
        return r11;
    L36:
        r6.close();     // Catch: Throwable -> L19 RemoteException -> L21
        r5.release();
        return r10;
    L26:
        r10 = new HashMap(r8, 1.0f);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        if (r6 == null) goto L57;
        r6.close();     // Catch: Throwable -> L42
        throw th;     // Catch: Throwable -> L19 RemoteException -> L21
    L42:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L19 RemoteException -> L21
        throw th;     // Catch: Throwable -> L19 RemoteException -> L21
    L57:
        throw th;     // Catch: Throwable -> L19 RemoteException -> L21
    L21:
        e = move-exception;
        Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e);     // Catch: Throwable -> L19
        Map r12 = Collections.EMPTY_MAP;     // Catch: Throwable -> L19
        r5.release();
        return r12;
    L19:
        th = move-exception;
        r5.release();
        throw th;
    }
}
