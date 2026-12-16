package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd implements Parcelable {
    public static final Parcelable.Creator<zzd> CREATOR = null;
    Messenger zza;
    IMessengerCompat zzb;

    static {
        CREATOR = new zzb();
    }

    public zzd(IBinder r3) {
        this.zza = new Messenger(r3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r3) {
        if (r3 != null) goto L8;
        return false;
    L8:
        return zza().equals(((zzd) r3).zza());
    L7:
        return false;
    }

    public final int hashCode() {
        return zza().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        Messenger r5 = this.zza;
        if (r5 == null) goto L6;
        r3.writeStrongBinder(r5.getBinder());
        return;
    L6:
        r3.writeStrongBinder(this.zzb.asBinder());
    }

    public final IBinder zza() {
        Messenger r3 = this.zza;
        if (r3 == null) goto L7;
        return r3.getBinder();
    L7:
        return this.zzb.asBinder();
    }

    public final void zzb(Message r3) throws RemoteException {
        Messenger r4 = this.zza;
        if (r4 == null) goto L6;
        r4.send(r3);
        return;
    L6:
        this.zzb.send(r3);
    }
}
