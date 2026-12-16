package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjl implements zzjh {
    private final AtomicBoolean zza;

    @Nullable
    @GuardedBy("this")
    private HashMap zzb;

    @GuardedBy("this")
    private final HashMap zzc;

    @GuardedBy("this")
    private final HashMap zzd;

    @GuardedBy("this")
    private final HashMap zze;

    @GuardedBy("this")
    private final HashMap zzf;

    @Nullable
    @GuardedBy("this")
    private Object zzg;

    @GuardedBy("this")
    private boolean zzh;

    @GuardedBy("this")
    private final String[] zzi;

    public zzjl() {
        this.zza = new AtomicBoolean();
        this.zzb = null;
        this.zzc = new HashMap(16, 1.0f);
        this.zzd = new HashMap(16, 1.0f);
        this.zze = new HashMap(16, 1.0f);
        this.zzf = new HashMap(16, 1.0f);
        this.zzg = null;
        this.zzh = false;
        this.zzi = new String[0];
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    @Nullable
    public final String zza(@Nullable ContentResolver r10, String r11, @Nullable String r12) {
        if (r10 == null) goto L75;
        monitor-enter(this);
        String r3 = null;
        if (this.zzb != null) goto L10;
        this.zza.set(false);     // Catch: Throwable -> L7
        this.zzb = new HashMap(16, 1.0f);     // Catch: Throwable -> L7
        this.zzg = new Object();     // Catch: Throwable -> L7
        r10.registerContentObserver(zzjg.zza, true, new zzjj(this, null));     // Catch: Throwable -> L7
    L12:
        Object r13 = this.zzg;     // Catch: Throwable -> L7
        if (this.zzb.containsKey(r11) == false) goto L20;
        String r14 = (String) this.zzb.get(r11);     // Catch: Throwable -> L7
        if (r14 == null) goto L18;
        r3 = r14;
    L18:
        monitor-exit(this);     // Catch: Throwable -> L7
        return r3;
    L20:
        monitor-exit(this);     // Catch: Throwable -> L7
        Uri r4 = zzjg.zza;     // Catch: zzjk -> L71
        ContentProviderClient r5 = r10.acquireUnstableContentProviderClient(r4);     // Catch: zzjk -> L71
        if (r5 == null) goto L70;
        Cursor r15 = r5.query(r4, null, null, new String[]{r11}, null);     // Catch: Throwable -> L31 RemoteException -> L33
        if (r15 == null) goto L57;
        if (r15.moveToFirst() == false) goto L37;
        String r6 = r15.getString(1);     // Catch: Throwable -> L35
        r15.close();     // Catch: Throwable -> L31 RemoteException -> L33
        r5.release();     // Catch: zzjk -> L71
    L40:
        if (r6 != null) goto L42;
    L44:
        monitor-enter(this);
    L48:
        th = move-exception;
        throw th;
    L46:
        if (r13 != this.zzg) goto L50;
        this.zzb.put(r11, r6);     // Catch: Throwable -> L48
    L50:
        monitor-exit(this);     // Catch: Throwable -> L48
        if (r6 == null) goto L53;
        return r6;
    L53:
        return null;
    L42:
        if (r6.equals(null) == false) goto L44;
        r6 = null;
        goto L44
    L37:
        r15.close();     // Catch: Throwable -> L31 RemoteException -> L33
        r5.release();     // Catch: zzjk -> L71
        r6 = null;
        goto L40
    L57:
        throw new zzjk("ContentProvider query returned null cursor");     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        if (r15 == null) goto L85;
        r15.close();     // Catch: Throwable -> L61
        throw th;     // Catch: Throwable -> L31 RemoteException -> L33
    L61:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L31 RemoteException -> L33
        throw th;     // Catch: Throwable -> L31 RemoteException -> L33
    L85:
        throw th;     // Catch: Throwable -> L31 RemoteException -> L33
    L33:
        e = move-exception;
        throw new zzjk("ContentProvider query failed", e);     // Catch: Throwable -> L31
    L70:
        throw new zzjk("Unable to acquire ContentProviderClient");     // Catch: zzjk -> L71
    L31:
        th = move-exception;
        r5.release();     // Catch: zzjk -> L71
        throw th;     // Catch: zzjk -> L71
    L71:
        return null;
    L10:
        if (this.zza.getAndSet(false) == false) goto L12;
        this.zzb.clear();     // Catch: Throwable -> L7
        this.zzc.clear();     // Catch: Throwable -> L7
        this.zzd.clear();     // Catch: Throwable -> L7
        this.zze.clear();     // Catch: Throwable -> L7
        this.zzf.clear();     // Catch: Throwable -> L7
        this.zzg = new Object();     // Catch: Throwable -> L7
        this.zzh = false;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    L75:
        throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
    }

    final /* synthetic */ AtomicBoolean zzb() {
        return this.zza;
    }
}
