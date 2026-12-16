package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzj extends com.google.android.gms.common.internal.zzw {
    private final int zza;

    protected zzj(byte[] r3) {
        if (r3.length != 25) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.checkArgument(r4);
        this.zza = Arrays.hashCode(r3);
        return;
    L5:
        r4 = false;
        goto L6
    }

    protected static byte[] zzf(String r3) {
        return r3.getBytes("ISO-8859-1");
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof com.google.android.gms.common.internal.zzx) == true) goto L17;
        return false;
    L17:
        com.google.android.gms.common.internal.zzx r5 = (com.google.android.gms.common.internal.zzx) r4;     // Catch: RemoteException -> L12
        if (r5.zze() == this.zza) goto L8;
        return false;
    L8:
        IObjectWrapper r6 = r5.zzd();     // Catch: RemoteException -> L12
        if (r6 == null) goto L14;
        byte[] r7 = (byte[]) ObjectWrapper.unwrap(r6);     // Catch: RemoteException -> L12
        return Arrays.equals(zzc(), r7);
    L14:
        return false;
    L12:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        return false;
    }

    public final int hashCode() {
        return this.zza;
    }

    abstract byte[] zzc();

    @Override // com.google.android.gms.common.internal.zzx
    public final IObjectWrapper zzd() {
        return ObjectWrapper.wrap(zzc());
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final int zze() {
        return this.zza;
    }
}
