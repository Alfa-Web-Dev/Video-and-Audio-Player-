package com.google.android.gms.internal.consent_sdk;

import ads_mobile_sdk.km4;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzco {
    private final Application zza;
    private zzha zzb;
    private zzgt zzc;
    private zzgw zzd;
    private String zze;

    zzco(Application r3) {
        this.zzc = null;
        this.zze = null;
        this.zza = r3;
    }

    public final zzif zza(int r5, String r6, long r7) {
        zzid r3 = zzif.zza();
        zzgu r4 = zzhc.zza();
        zzgx r8 = zzgy.zza();
        r8.zzc(r5);
        if (r6 == null) goto L6;
        r8.zza(r6);
    L6:
        if (r7 <= 0) goto L8;
        r8.zzb(r7);
    L8:
        r4.zze((zzgy) r8.zzi());
        String r9 = this.zze;
        PackageInfo r10 = null;
        if (r9 == null) goto L54;
    L19:
        if (r9 == null) goto L21;
        r4.zzb(r9);
    L21:
        zzha r11 = this.zzb;
        if (r11 != null) goto L24;
        zzgz r12 = zzha.zza();
        r12.zza("4.0.0");
        r11 = (zzha) r12.zzi();
        this.zzb = r11;
    L24:
        r4.zzf(r11);
        zzgw r13 = this.zzd;
        if (r13 != null) goto L27;
        zzgv r14 = zzgw.zza();
        r14.zza(Build.VERSION.SDK_INT);
        r14.zzb(Build.MODEL);
        r14.zzd(3);
        r14.zzc(Build.VERSION.RELEASE);
        r13 = (zzgw) r14.zzi();
        this.zzd = r13;
    L27:
        r4.zzd(r13);
        zzgt r15 = this.zzc;
        if (r15 != null) goto L38;
        Application r16 = this.zza;
        String r17 = r16.getPackageName();
        r10 = r16.getPackageManager().getPackageInfo(r17, 0);     // Catch: PackageManager.NameNotFoundException -> L51
    L31:
        if (r10 == null) goto L37;
        zzgs r18 = zzgt.zza();
        if (Build.VERSION.SDK_INT < 28) goto L35;
        long r19 = km4.a(r10);
    L36:
        r18.zzb(Long.toString(r19));
        r18.zza(r17);
        this.zzc = (zzgt) r18.zzi();
        goto L37
    L35:
        r19 = r10.versionCode;
    L37:
        r15 = this.zzc;
    L38:
        if (r15 == null) goto L40;
        r4.zzc(r15);
    L40:
        String r20 = PreferenceManager.getDefaultSharedPreferences(this.zza).getString("UMP_eids", "");
        if (r20 != null) goto L43;
    L49:
        r3.zza((zzhc) r4.zzi());
        r3.zzb(System.currentTimeMillis());
        return (zzif) r3.zzi();
    L43:
        if (r20.isEmpty() == true) goto L49;
        Iterator r21 = zzdo.zza(',').zzb(r20).iterator();
    L47:
        if (r21.hasNext() == false) goto L49;
        r4.zza((String) r21.next());
        goto L47
    L54:
        Application r22 = this.zza;     // Catch: PackageManager.NameNotFoundException -> L12
        Bundle r23 = r22.getPackageManager().getApplicationInfo(r22.getPackageName(), 128).metaData;     // Catch: PackageManager.NameNotFoundException -> L12
    L13:
        if (r23 == null) goto L16;
        this.zze = r23.getString("com.google.android.gms.ads.APPLICATION_ID");
    L16:
        if (TextUtils.isEmpty(this.zze) == false) goto L18;
        Log.w("UserMessagingPlatform", "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
    L18:
        r9 = this.zze;
    L12:
        r23 = null;
        goto L13
    }
}
