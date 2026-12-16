package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcd implements SharedPreferences {
    private final Map zza;
    private final Set zzb;

    public zzcd() {
        this.zza = new HashMap();
        this.zzb = new HashSet();
    }

    private final Object zzc(String r3, Object r4) {
        Object r5 = this.zza.get(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return r4;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String r3) {
        return this.zza.containsKey(r3);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new zzcc(this, null);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        return this.zza;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String r3, boolean r4) {
        return ((Boolean) zzc(r3, Boolean.valueOf(r4))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String r3, float r4) {
        return ((Float) zzc(r3, Float.valueOf(r4))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String r3, int r4) {
        return ((Integer) zzc(r3, Integer.valueOf(r4))).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String r3, long r4) {
        return ((Long) zzc(r3, Long.valueOf(r4))).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String r3, String r4) {
        return (String) zzc(r3, r4);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String r3, Set r4) {
        return (Set) zzc(r3, r4);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r3) {
        this.zzb.add(r3);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r3) {
        this.zzb.remove(r3);
    }

    final /* synthetic */ Map zza() {
        return this.zza;
    }

    final /* synthetic */ Set zzb() {
        return this.zzb;
    }
}
