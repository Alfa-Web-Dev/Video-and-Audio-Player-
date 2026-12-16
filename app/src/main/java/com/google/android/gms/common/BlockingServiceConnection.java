package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class BlockingServiceConnection implements ServiceConnection {
    boolean zza;
    private final BlockingQueue zzb;

    public BlockingServiceConnection() {
        this.zza = false;
        this.zzb = new LinkedBlockingQueue();
    }

    @NonNull
    @KeepForSdk
    public IBinder getService() throws InterruptedException {
        Preconditions.checkNotMainThread("BlockingServiceConnection.getService() called on main thread");
        if (this.zza == true) goto L7;
        this.zza = true;
        return (IBinder) this.zzb.take();
    L7:
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    @NonNull
    @KeepForSdk
    public IBinder getServiceWithTimeout(long r3, @NonNull TimeUnit r4) throws InterruptedException, TimeoutException {
        Preconditions.checkNotMainThread("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.zza == true) goto L10;
        this.zza = true;
        IBinder r5 = (IBinder) this.zzb.poll(r3, r4);
        if (r5 == null) goto L8;
        return r5;
    L8:
        throw new TimeoutException("Timed out waiting for the service connection");
    L10:
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName r3, @NonNull IBinder r4) {
        this.zzb.add(r4);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName r3) {
    }
}
