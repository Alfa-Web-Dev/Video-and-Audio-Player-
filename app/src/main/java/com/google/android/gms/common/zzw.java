package com.google.android.gms.common;

import android.content.Context;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzw {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;

    /* synthetic */ zzw(String r3, boolean r4, boolean r5, boolean r6, boolean r7, boolean r8, byte[] r9) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r7;
    }

    final boolean zza() {
        return this.zzc;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    final zzp zzb(Context r9) {
        ?? r4 = ObjectWrapper.wrap(r9);
        return new zzp(this.zza, this.zzb, false, r4, false, true, false);
    }
}
