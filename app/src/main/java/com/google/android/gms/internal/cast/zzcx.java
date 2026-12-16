package com.google.android.gms.internal.cast;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcx {
    protected final Logger zza;

    @Nullable
    protected final zzcz zzb;

    public zzcx(@NonNull Context r3) {
        zzdc r4 = new zzdc(r3, zzqu.zza(Executors.newFixedThreadPool(3)));
        this.zza = new Logger("BaseNetUtils");
        this.zzb = r4;
        r4.zza();
    }

    public final boolean zza() {
        zzcz r3 = this.zzb;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.zzb() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
