package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public abstract class RemoteCreator<T> {
    private final String zza;
    private Object zzb;

    @KeepForSdk
    public static class RemoteCreatorException extends Exception {
        @KeepForSdk
        public RemoteCreatorException(@NonNull String r3) {
            super(r3);
        }

        @KeepForSdk
        public RemoteCreatorException(@NonNull String r3, @NonNull Throwable r4) {
            super(r3, r4);
        }
    }

    @KeepForSdk
    protected RemoteCreator(@NonNull String r3) {
        this.zza = r3;
    }

    @NonNull
    @KeepForSdk
    protected abstract T getRemoteCreator(@NonNull IBinder r3);

    @NonNull
    @KeepForSdk
    protected final T getRemoteCreatorInstance(@NonNull Context r3) throws RemoteCreatorException {
        if (this.zzb != null) goto L24;
        Preconditions.checkNotNull(r3);
        Context r4 = GooglePlayServicesUtilLight.getRemoteContext(r3);
        if (r4 == null) goto L22;
        ClassLoader r5 = r4.getClassLoader();
        this.zzb = getRemoteCreator((IBinder) r5.loadClass(this.zza).newInstance());     // Catch: IllegalAccessException -> L9 InstantiationException -> L11 ClassNotFoundException -> L13
    L13:
        e = move-exception;
        throw new RemoteCreatorException("Could not load creator class.", e);
    L9:
        e = move-exception;
        throw new RemoteCreatorException("Could not access creator.", e);
    L11:
        e = move-exception;
        throw new RemoteCreatorException("Could not instantiate creator.", e);
    L22:
        throw new RemoteCreatorException("Could not get remote context.");
    L24:
        return (T) this.zzb;
    }
}
