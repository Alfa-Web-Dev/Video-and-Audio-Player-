package com.google.android.gms.common.util;

import android.os.StrictMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd {
    public static StrictMode.VmPolicy zza() {
        StrictMode.VmPolicy r3 = StrictMode.getVmPolicy();
        if (PlatformVersion.isAtLeastS() == false) goto L5;
        StrictMode.setVmPolicy(zzc.zza(new StrictMode.VmPolicy.Builder(r3)).build());
    L5:
        return r3;
    }
}
