package com.google.android.gms.internal.cast;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzac {
    private static long zza = 6000;
    private static boolean zzb = false;

    static {
    }

    public static long zza() {
        return zza;
    }

    public static /* synthetic */ void zzb(Bundle r3) {
        r3.getLong("com.google.android.gms.cast.FLAG_MEDIA_ROUTE_DIALOG_UPDATE_DEVICES_DELAY_MS", 300);
        r3.getLong("com.google.android.gms.cast.FLAG_MEDIA_ROUTE_DIALOG_DISCOVERY_TIMEOUT_MS", 10000);
        zza = r3.getLong("com.google.android.gms.cast.FLAG_MEDIA_ROUTE_DIALOG_ZERO_DEVICE_TIMEOUT_MS", 6000);
        zzb = r3.getBoolean("com.google.android.gms.cast.FLAG_MEDIA_ROUTE_DIALOG_ENABLE_WIFI_WARNING", false);
    }

    public static boolean zzc() {
        return zzb;
    }
}
