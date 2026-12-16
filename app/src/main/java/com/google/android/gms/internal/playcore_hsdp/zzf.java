package com.google.android.gms.internal.playcore_hsdp;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzf {
    private static final zzd zza = null;

    static {
        zza = new zzd("PhoneskyVerificationUtils");
    }

    public static int zza(Context r3) {
        PackageInfo r4 = r3.getPackageManager().getPackageInfo("com.android.vending", 64);     // Catch: PackageManager.NameNotFoundException -> L14
        ApplicationInfo r5 = r4.applicationInfo;
        if (r5 != null) goto L6;
        return 0;
    L6:
        if (r5.enabled == true) goto L8;
        return 0;
    L8:
        if (zzc(r4.signatures) == true) goto L11;
        return 0;
    L11:
        return r4.versionCode;
    L19:
        return 0;
    }

    public static boolean zzb(Context r4) {
        if (r4.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled == true) goto L16;
        zza.zza("Play Store package is disabled.", new Object[0]);
    L13:
        return false;
    L16:
        if (zzc(r4.getPackageManager().getPackageInfo("com.android.vending", 64).signatures) == false) goto L13;
        return true;
    L11:
        zza.zza("Play Store package is not found.", new Object[0]);
    L12:
        zza.zza("Play Store package is not found.", new Object[0]);
        goto L13
    }

    private static boolean zzc(Signature[] r7) {
        if (r7 == null) goto L28;
        int r3 = r7.length;
        if (r3 == 0) goto L28;
        ArrayList r4 = new ArrayList();
        int r5 = 0;
    L8:
        if (r5 >= r3) goto L21;
        String r6 = zze.zza(r7[r5].toByteArray());
        r4.add(r6);
        if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(r6) == true) goto L36;
        String r8 = Build.TAGS;
        if (r8.contains("dev-keys") == true) goto L16;
        if (r8.contains("test-keys") == true) goto L16;
    L18:
        r5 = r5 + 1;
    L16:
        if ("GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(r6) == false) goto L18;
        return true;
    L36:
        return true;
    L21:
        zzd r9 = zza;
        StringBuilder r10 = new StringBuilder();
        Iterator r11 = r4.iterator();
        if (r11.hasNext() == false) goto L26;
    L23:
        r10.append((CharSequence) r11.next());
        if (r11.hasNext() == false) goto L26;
        r10.append(", ");
    L26:
        r9.zza(String.format("Play Store package certs are not valid. Found these sha256 certs: [%s].", new Object[]{r10.toString()}), new Object[0]);
        return false;
    L28:
        zza.zza("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
        return false;
    }
}
