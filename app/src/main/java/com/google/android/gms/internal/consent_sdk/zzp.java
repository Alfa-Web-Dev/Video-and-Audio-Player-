package com.google.android.gms.internal.consent_sdk;

import ads_mobile_sdk.km4;
import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.u1;
import com.bytedance.sdk.openadsdk.activity.single.b;
import com.bytedance.sdk.openadsdk.activity.single.f;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class zzp {
    private final zzn zza;
    private final Activity zzb;
    private final ConsentDebugSettings zzc;
    private final ConsentRequestParameters zzd;

    /* synthetic */ zzp(zzn r3, Activity r4, ConsentDebugSettings r5, ConsentRequestParameters r6, zzo r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    static /* bridge */ /* synthetic */ zzcl zza(zzp r10) {
        zzcl r3 = new zzcl();
        String r4 = r10.zzd.d();
        String r5 = null;
        if (TextUtils.isEmpty(r4) == true) goto L72;
    L12:
        r3.zza = r4;
        ConsentDebugSettings r6 = r10.zzc;
        if (r6.b() == true) goto L15;
        List r7 = Collections.EMPTY_LIST;
    L27:
        r3.zzj = r7;
        zzn r8 = r10.zza;
        r3.zzf = zzn.zzb(r8).zzc();
        r3.zze = Boolean.valueOf(r10.zzd.c());
        r3.zzd = Locale.getDefault().toLanguageTag();
        zzch r9 = new zzch();
        int r11 = Build.VERSION.SDK_INT;
        r9.zzb = Integer.valueOf(r11);
        r9.zza = Build.MODEL;
        r9.zzc = 2;
        r3.zzc = r9;
        Configuration r12 = zzn.zza(r8).getResources().getConfiguration();
        zzn.zza(r8).getResources().getConfiguration();
        zzcj r13 = new zzcj();
        r13.zza = Integer.valueOf(r12.screenWidthDp);
        r13.zzb = Integer.valueOf(r12.screenHeightDp);
        r13.zzc = Double.valueOf(zzn.zza(r8).getResources().getDisplayMetrics().density);
        if (r11 >= 28) goto L30;
        List r14 = Collections.EMPTY_LIST;
    L52:
        r13.zzd = r14;
        r3.zzg = r13;
        Application r15 = zzn.zza(r8);
        PackageInfo r16 = zzn.zza(r8).getPackageManager().getPackageInfo(r15.getPackageName(), 0);     // Catch: PackageManager.NameNotFoundException -> L55
    L56:
        zzcf r17 = new zzcf();
        r17.zza = r15.getPackageName();
        zzn r18 = r10.zza;
        CharSequence r19 = zzn.zza(r18).getPackageManager().getApplicationLabel(zzn.zza(r18).getApplicationInfo());
        if (r19 == null) goto L59;
        r5 = r19.toString();
    L59:
        r17.zzb = r5;
        if (r16 != null) goto L62;
    L66:
        r3.zzh = r17;
        zzck r20 = new zzck();
        r20.zza = "4.0.0";
        r3.zzi = r20;
        r3.zzb = r10.zzd.b();
        return r3;
    L62:
        if (Build.VERSION.SDK_INT < 28) goto L64;
        long r21 = km4.a(r16);
    L65:
        r17.zzc = Long.toString(r21);
        goto L66
    L64:
        r21 = r16.versionCode;
    L55:
        r16 = null;
        goto L56
    L30:
        Activity r22 = r10.zzb;
        if (r22 != null) goto L33;
        Window r23 = null;
    L34:
        if (r23 != null) goto L36;
        View r24 = null;
    L37:
        if (r24 != null) goto L39;
        WindowInsets r25 = null;
    L40:
        if (r25 != null) goto L42;
        DisplayCutout r26 = null;
    L43:
        if (r26 != null) goto L45;
        r14 = Collections.EMPTY_LIST;
        goto L52
    L45:
        f.a(r26);
        ArrayList r27 = new ArrayList();
        Iterator r28 = b.a(r26).iterator();
    L47:
        if (r28.hasNext() == false) goto L51;
        Rect r29 = (Rect) r28.next();
        if (r29 == null) goto L47;
        zzci r30 = new zzci();
        r30.zzb = Integer.valueOf(r29.left);
        r30.zzc = Integer.valueOf(r29.right);
        r30.zza = Integer.valueOf(r29.top);
        r30.zzd = Integer.valueOf(r29.bottom);
        r27.add(r30);
        goto L47
    L51:
        r14 = r27;
        goto L52
    L42:
        r26 = u1.a(r25);
        goto L43
    L39:
        r25 = r24.getRootWindowInsets();
        goto L40
    L36:
        r24 = r23.getDecorView();
        goto L37
    L33:
        r23 = r22.getWindow();
        goto L34
    L15:
        ArrayList r31 = new ArrayList();
        int r32 = r6.a();
        if (r32 == 1) goto L25;
        if (r32 == 2) goto L24;
        if (r32 != 3) goto L20;
        r31.add(zzcg.zzd);
    L26:
        r31.add(zzcg.zzg);
        r7 = r31;
        goto L27
    L20:
        if (r32 != 4) goto L26;
        r31.add(zzcg.zze);
        goto L26
    L24:
        r31.add(zzcg.zzf);
        goto L26
    L25:
        r31.add(zzcg.zzc);
        goto L26
    L72:
        zzn r33 = r10.zza;     // Catch: PackageManager.NameNotFoundException -> L7
        Bundle r34 = zzn.zza(r33).getPackageManager().getApplicationInfo(zzn.zza(r33).getPackageName(), 128).metaData;     // Catch: PackageManager.NameNotFoundException -> L7
    L8:
        if (r34 == null) goto L11;
        r4 = r34.getString("com.google.android.gms.ads.APPLICATION_ID");
    L11:
        if (TextUtils.isEmpty(r4) == false) goto L12;
        throw new zzg(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
    L7:
        r34 = null;
        goto L8
    }
}
