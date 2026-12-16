package com.google.android.gms.cast.framework;

import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaz extends zzap {

    @NotOnlyInitialized
    private final SessionManagerListener zza;
    private final Class zzb;

    public zzaz(SessionManagerListener r3, Class r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final IObjectWrapper zzb() {
        return ObjectWrapper.wrap(this.zza);
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zzc(IObjectWrapper r3, int r4) throws RemoteException {
        Session r5 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r5) == false) goto L8;
        SessionManagerListener r6 = this.zza;
        if (r6 == null) goto L9;
        r6.onSessionEnded((Session) this.zzb.cast(r5), r4);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zzd(IObjectWrapper r3) throws RemoteException {
        Session r4 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r4) == false) goto L8;
        SessionManagerListener r5 = this.zza;
        if (r5 == null) goto L9;
        r5.onSessionEnding((Session) this.zzb.cast(r4));
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zze(IObjectWrapper r3, int r4) throws RemoteException {
        Session r5 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r5) == false) goto L8;
        SessionManagerListener r6 = this.zza;
        if (r6 == null) goto L9;
        r6.onSessionResumeFailed((Session) this.zzb.cast(r5), r4);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zzf(IObjectWrapper r3, boolean r4) throws RemoteException {
        Session r5 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r5) == false) goto L8;
        SessionManagerListener r6 = this.zza;
        if (r6 == null) goto L9;
        r6.onSessionResumed((Session) this.zzb.cast(r5), r4);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zzg(IObjectWrapper r3, String r4) throws RemoteException {
        Session r5 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r5) == false) goto L8;
        SessionManagerListener r6 = this.zza;
        if (r6 == null) goto L9;
        r6.onSessionResuming((Session) this.zzb.cast(r5), r4);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zzh(IObjectWrapper r3, int r4) throws RemoteException {
        Session r5 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r5) == false) goto L8;
        SessionManagerListener r6 = this.zza;
        if (r6 == null) goto L9;
        r6.onSessionStartFailed((Session) this.zzb.cast(r5), r4);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zzi(IObjectWrapper r3, String r4) throws RemoteException {
        Session r5 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r5) == false) goto L8;
        SessionManagerListener r6 = this.zza;
        if (r6 == null) goto L9;
        r6.onSessionStarted((Session) this.zzb.cast(r5), r4);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zzj(IObjectWrapper r3) throws RemoteException {
        Session r4 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r4) == false) goto L8;
        SessionManagerListener r5 = this.zza;
        if (r5 == null) goto L9;
        r5.onSessionStarting((Session) this.zzb.cast(r4));
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.zzaq
    public final void zzk(IObjectWrapper r3, int r4) throws RemoteException {
        Session r5 = (Session) ObjectWrapper.unwrap(r3);
        if (this.zzb.isInstance(r5) == false) goto L8;
        SessionManagerListener r6 = this.zza;
        if (r6 == null) goto L9;
        r6.onSessionSuspended((Session) this.zzb.cast(r5), r4);
        return;
    L9:
        return;
    }
}
