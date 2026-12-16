package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    private static final Object zza = null;
    private boolean zzb;

    static {
        zza = new Object();
    }

    public DowngradeableSafeParcel() {
        this.zzb = false;
    }

    @KeepForSdk
    protected static boolean canUnparcelSafely(@NonNull String r3) {
        Object r4 = zza;
        monitor-enter(r4);
        monitor-exit(r4);     // Catch: Throwable -> L7
        return true;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    @KeepForSdk
    protected static Integer getUnparcelClientVersion() {
        Object r3 = zza;
        monitor-enter(r3);
        monitor-exit(r3);     // Catch: Throwable -> L7
        return null;
    L7:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    protected abstract boolean prepareForClientVersion(int r3);

    @KeepForSdk
    public void setShouldDowngrade(boolean r3) {
        this.zzb = r3;
    }

    @KeepForSdk
    protected boolean shouldDowngrade() {
        return this.zzb;
    }
}
