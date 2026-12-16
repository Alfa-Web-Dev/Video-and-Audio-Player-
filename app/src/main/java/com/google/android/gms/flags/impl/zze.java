package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zze implements Callable<SharedPreferences> {
    final /* synthetic */ Context zza;

    zze(Context r3) {
        this.zza = r3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ SharedPreferences call() throws Exception {
        return this.zza.getSharedPreferences("google_sdk_flags", 0);
    }
}
