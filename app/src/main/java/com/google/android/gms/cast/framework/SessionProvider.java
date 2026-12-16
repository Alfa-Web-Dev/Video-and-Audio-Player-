package com.google.android.gms.cast.framework;

import android.content.Context;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SessionProvider {
    private final Context zza;
    private final String zzb;
    private final zzbb zzc;

    protected SessionProvider(@NonNull Context r3, @NonNull String r4) {
        this.zzc = new zzbb(this, null);
        this.zza = ((Context) Preconditions.checkNotNull(r3)).getApplicationContext();
        this.zzb = Preconditions.checkNotEmpty(r4);
    }

    @Nullable
    public abstract Session createSession(@Nullable String r3);

    @NonNull
    public final String getCategory() {
        return this.zzb;
    }

    @NonNull
    public final Context getContext() {
        return this.zza;
    }

    public abstract boolean isSessionRecoverable();

    @NonNull
    public final IBinder zza() {
        return this.zzc;
    }
}
