package com.google.android.gms.cast.framework;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Session {
    private static final Logger zza = null;

    @Nullable
    private final zzam zzb;
    private final zzay zzc;

    static {
        zza = new Logger("Session");
    }

    protected Session(@NonNull Context r3, @NonNull String r4, @Nullable String r5) {
        zzay r6 = new zzay(this, null);
        this.zzc = r6;
        this.zzb = com.google.android.gms.internal.cast.zzaf.zzd(r3, r4, r5, r6);
    }

    protected abstract void end(boolean r3);

    @Nullable
    public final String getCategory() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return null;
    L9:
        return r3.zzh();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"getCategory", zzam.class.getSimpleName()});
        goto L8
    }

    @Nullable
    public final String getSessionId() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return null;
    L9:
        return r3.zzi();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"getSessionId", zzam.class.getSimpleName()});
        goto L8
    }

    public long getSessionRemainingTimeMs() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        return 0;
    }

    public boolean isConnected() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return false;
    L9:
        return r3.zzp();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"isConnected", zzam.class.getSimpleName()});
        goto L8
    }

    public boolean isConnecting() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return false;
    L9:
        return r3.zzq();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"isConnecting", zzam.class.getSimpleName()});
        goto L8
    }

    public boolean isDisconnected() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return true;
    L9:
        return r3.zzr();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"isDisconnected", zzam.class.getSimpleName()});
        goto L8
    }

    public boolean isDisconnecting() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return false;
    L9:
        return r3.zzs();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"isDisconnecting", zzam.class.getSimpleName()});
        goto L8
    }

    public boolean isResuming() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return false;
    L9:
        return r3.zzt();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"isResuming", zzam.class.getSimpleName()});
        goto L8
    }

    public boolean isSuspended() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return false;
    L9:
        return r3.zzu();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"isSuspended", zzam.class.getSimpleName()});
        goto L8
    }

    protected final void notifyFailedToResumeSession(int r4) {
        zzam r3 = this.zzb;
        if (r3 == null) goto L11;
        r3.zzj(r4);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"notifyFailedToResumeSession", zzam.class.getSimpleName()});
        return;
    }

    protected final void notifyFailedToStartSession(int r4) {
        zzam r3 = this.zzb;
        if (r3 == null) goto L11;
        r3.zzk(r4);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"notifyFailedToStartSession", zzam.class.getSimpleName()});
        return;
    }

    protected final void notifySessionEnded(int r4) {
        zzam r3 = this.zzb;
        if (r3 == null) goto L11;
        r3.zzl(r4);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"notifySessionEnded", zzam.class.getSimpleName()});
        return;
    }

    protected final void notifySessionResumed(boolean r4) {
        zzam r3 = this.zzb;
        if (r3 == null) goto L11;
        r3.zzm(r4);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"notifySessionResumed", zzam.class.getSimpleName()});
        return;
    }

    protected final void notifySessionStarted(@NonNull String r4) {
        zzam r3 = this.zzb;
        if (r3 == null) goto L11;
        r3.zzn(r4);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"notifySessionStarted", zzam.class.getSimpleName()});
        return;
    }

    protected final void notifySessionSuspended(int r4) {
        zzam r3 = this.zzb;
        if (r3 == null) goto L11;
        r3.zzo(r4);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"notifySessionSuspended", zzam.class.getSimpleName()});
        return;
    }

    protected void onResuming(@Nullable Bundle r3) {
    }

    protected void onStarting(@Nullable Bundle r3) {
    }

    protected abstract void resume(@Nullable Bundle r3);

    protected abstract void start(@Nullable Bundle r3);

    protected void zzi(@Nullable Bundle r3) {
    }

    public final int zzk() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        zzam r3 = this.zzb;
        if (r3 != null) goto L11;
    L10:
        return 0;
    L11:
    L8:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"getSessionStartType", zzam.class.getSimpleName()});
        goto L10
    L5:
        if (r3.zze() < 211100000) goto L10;
        return this.zzb.zzf();
    }

    @Nullable
    public final IObjectWrapper zzl() {
        zzam r3 = this.zzb;
        if (r3 != null) goto L9;
    L8:
        return null;
    L9:
        return r3.zzg();
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"getWrappedObject", zzam.class.getSimpleName()});
        goto L8
    }
}
