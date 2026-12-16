package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class F1 {
    public static boolean a(Context r7, String r8, InterfaceC3116nh r9, String r10, InterfaceC3083m9 r11) {
        Intrinsics.h(r7, "context");
        Intrinsics.h(r8, "url");
        Intrinsics.h(r9, "redirectionValidator");
        Intrinsics.h(r10, "api");
        if (r11 == null) goto L5;
        ((C3108n9) r11).c("AppstoreLinkHandler", "In appStoreLinkHandled");
    L5:
        Intrinsics.h(r8, "url");
        if (r8.length() == 0) goto L15;
        Uri r3 = Uri.parse(r8);
        if (Intrinsics.c("market", r3.getScheme()) == false) goto L11;
    L16:
        Uri r4 = Uri.parse(r8);
        if (r7 != null) goto L48;
    L40:
        int r12 = AbstractC3054l5.a(r7, r8, r9, r10, r11);
        if (r12 == 0) goto L45;
        if (r12 == 1) goto L45;
        return false;
    L45:
        if (r11 == null) goto L47;
        ((C3108n9) r11).c("AppstoreLinkHandler", "Playstore link handled successfully");
    L47:
        return true;
    L48:
        r7.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: PackageManager.NameNotFoundException -> L38
        if (r9.c() == true) goto L50;
        r9.a("EX_" + r10);
        return false;
    L50:
        Intent r13 = new Intent("android.intent.action.VIEW", r4);     // Catch: Exception -> L28 IllegalArgumentException -> L30
        r13.setPackage("com.android.vending");     // Catch: Exception -> L28 IllegalArgumentException -> L30
        r13.addFlags(268435456);     // Catch: Exception -> L28 IllegalArgumentException -> L30
        r7.startActivity(r13);     // Catch: Exception -> L28 IllegalArgumentException -> L30
        if (r11 == null) goto L32;
        ((C3108n9) r11).c("AppstoreLinkHandler", "Playstore link handled successfully");     // Catch: Exception -> L28 IllegalArgumentException -> L30
    L32:
        return true;
    L30:
        e = move-exception;
        if (r11 == null) goto L37;
        C3108n9 r14 = (C3108n9) r11;
        r14.c("AppstoreLinkHandler", "IllegalArgumentException: Processing appStoreLinkHandling: " + e.getMessage());
    L37:
        return false;
    L28:
        e = move-exception;
        if (r11 == null) goto L37;
        C3108n9 r15 = (C3108n9) r11;
        r15.c("AppstoreLinkHandler", "ActivityNotFoundException: Processing appStoreLinkHandling: " + e.getMessage());
    L38:
        e = move-exception;
        e.printStackTrace();
        goto L40
    L11:
        if (Intrinsics.c("play.google.com", r3.getHost()) == true) goto L16;
        if (Intrinsics.c("market.android.com", r3.getHost()) == true) goto L16;
    L15:
        return false;
    }
}
