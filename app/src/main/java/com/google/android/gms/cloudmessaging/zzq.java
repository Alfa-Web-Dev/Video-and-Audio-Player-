package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzq {

    @Nullable
    private final Messenger zza;

    @Nullable
    private final zzd zzb;

    zzq(IBinder r4) throws RemoteException {
        String r3 = r4.getInterfaceDescriptor();
        if (Objects.equals(r3, "android.os.IMessenger") == false) goto L7;
        this.zza = new Messenger(r4);
        this.zzb = null;
        return;
    L7:
        if (Objects.equals(r3, IMessengerCompat.DESCRIPTOR) == false) goto L10;
        this.zzb = new zzd(r4);
        this.zza = null;
        return;
    L10:
        Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(r3)));
        throw new RemoteException();
    }

    final void zza(Message r3) throws RemoteException {
        Messenger r4 = this.zza;
        if (r4 == null) goto L6;
        r4.send(r3);
        return;
    L6:
        zzd r5 = this.zzb;
        if (r5 == null) goto L11;
        r5.zzb(r3);
        return;
    L11:
        throw new IllegalStateException("Both messengers are null");
    }
}
