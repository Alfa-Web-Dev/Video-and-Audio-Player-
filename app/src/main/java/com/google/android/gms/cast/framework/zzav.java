package com.google.android.gms.cast.framework;

import android.content.Context;
import android.preference.PreferenceManager;

/* JADX INFO: loaded from: classes3.dex */
public final class zzav {
    public static void zza(Context r3) {
        PreferenceManager.getDefaultSharedPreferences(r3).edit().putBoolean("googlecast-introOverlayShown", true).apply();
    }
}
