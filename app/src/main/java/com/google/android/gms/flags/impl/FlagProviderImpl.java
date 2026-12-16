package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
@DynamiteApi
public class FlagProviderImpl extends com.google.android.gms.flags.zzd {
    private boolean zza;
    private SharedPreferences zzb;

    public FlagProviderImpl() {
        this.zza = false;
    }

    @Override // com.google.android.gms.flags.zze
    public boolean getBooleanFlagValue(@NonNull String r3, boolean r4, int r5) {
        if (this.zza == true) goto L5;
        return r4;
    L5:
        SharedPreferences r6 = this.zzb;
        Boolean r7 = Boolean.valueOf(r4);
        r7 = (Boolean) com.google.android.gms.internal.flags.zzd.zza(new zza(r6, r3, r7));     // Catch: Exception -> L8
    L15:
        return r7.booleanValue();
    L8:
        e = move-exception;
        String r8 = String.valueOf(e.getMessage());
        if (r8.length() == 0) goto L12;
        String r9 = "Flag value not available, returning default: ".concat(r8);
    L13:
        Log.w("FlagDataUtils", r9);
        goto L15
    L12:
        r9 = new String("Flag value not available, returning default: ");
        goto L13
    }

    @Override // com.google.android.gms.flags.zze
    public int getIntFlagValue(@NonNull String r3, int r4, int r5) {
        if (this.zza == true) goto L5;
        return r4;
    L5:
        SharedPreferences r6 = this.zzb;
        Integer r7 = Integer.valueOf(r4);
        r7 = (Integer) com.google.android.gms.internal.flags.zzd.zza(new zzb(r6, r3, r7));     // Catch: Exception -> L8
    L15:
        return r7.intValue();
    L8:
        e = move-exception;
        String r8 = String.valueOf(e.getMessage());
        if (r8.length() == 0) goto L12;
        String r9 = "Flag value not available, returning default: ".concat(r8);
    L13:
        Log.w("FlagDataUtils", r9);
        goto L15
    L12:
        r9 = new String("Flag value not available, returning default: ");
        goto L13
    }

    @Override // com.google.android.gms.flags.zze
    public long getLongFlagValue(@NonNull String r3, long r4, int r5) {
        if (this.zza == true) goto L5;
        return r4;
    L5:
        SharedPreferences r6 = this.zzb;
        Long r7 = Long.valueOf(r4);
        r7 = (Long) com.google.android.gms.internal.flags.zzd.zza(new zzc(r6, r3, r7));     // Catch: Exception -> L8
    L15:
        return r7.longValue();
    L8:
        e = move-exception;
        String r8 = String.valueOf(e.getMessage());
        if (r8.length() == 0) goto L12;
        String r9 = "Flag value not available, returning default: ".concat(r8);
    L13:
        Log.w("FlagDataUtils", r9);
        goto L15
    L12:
        r9 = new String("Flag value not available, returning default: ");
        goto L13
    }

    @Override // com.google.android.gms.flags.zze
    @NonNull
    public String getStringFlagValue(@NonNull String r3, @NonNull String r4, int r5) {
        if (this.zza == true) goto L15;
        return r4;
    L15:
        return (String) com.google.android.gms.internal.flags.zzd.zza(new zzd(this.zzb, r3, r4));
    L8:
        e = move-exception;
        String r6 = String.valueOf(e.getMessage());
        if (r6.length() == 0) goto L12;
        String r7 = "Flag value not available, returning default: ".concat(r6);
    L13:
        Log.w("FlagDataUtils", r7);
        return r4;
    L12:
        r7 = new String("Flag value not available, returning default: ");
        goto L13
    }

    @Override // com.google.android.gms.flags.zze
    public void init(@NonNull IObjectWrapper r3) {
        Context r4 = (Context) ObjectWrapper.unwrap(r3);
        if (this.zza == true) goto L17;
        this.zzb = zzf.zza(r4.createPackageContext("com.google.android.gms", 0));     // Catch: Exception -> L7 PackageManager.NameNotFoundException -> L14
        this.zza = true;     // Catch: Exception -> L7 PackageManager.NameNotFoundException -> L14
        return;
    L7:
        e = move-exception;
        String r5 = String.valueOf(e.getMessage());
        if (r5.length() == 0) goto L11;
        String r6 = "Could not retrieve sdk flags, continuing with defaults: ".concat(r5);
    L12:
        Log.w("FlagProviderImpl", r6);
        return;
    L11:
        r6 = new String("Could not retrieve sdk flags, continuing with defaults: ");
    L18:
        return;
    }
}
