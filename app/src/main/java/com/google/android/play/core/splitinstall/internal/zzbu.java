package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final zzu f34725a = null;

    static {
        f34725a = new zzu("PhoneskyVerificationUtils");
    }

    public static boolean a(Context r6) {
        if (r6.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled == false) goto L24;
        Signature[] r7 = r6.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;     // Catch: PackageManager.NameNotFoundException -> L25
        if (r7 == null) goto L23;
        int r3 = r7.length;
        if (r3 == 0) goto L23;
        int r4 = 0;
    L11:
        if (r4 >= r3) goto L24;
        String r5 = zzbt.a(r7[r4].toByteArray());
        if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(r5) == true) goto L33;
        String r8 = Build.TAGS;
        if (r8.contains("dev-keys") == true) goto L19;
        if (r8.contains("test-keys") == true) goto L19;
    L20:
        r4 = r4 + 1;
    L19:
        if ("GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(r5) == false) goto L20;
        return true;
    L33:
        return true;
    L23:
        f34725a.e("Phonesky package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
    L24:
        return false;
    }
}
