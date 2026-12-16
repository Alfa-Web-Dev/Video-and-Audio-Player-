package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.net.URISyntaxException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3054l5 {
    public static int a(Context r7, String r8, InterfaceC3116nh r9, String r10, InterfaceC3083m9 r11) {
        Intrinsics.h(r7, "context");
        Intrinsics.h(r8, "url");
        Intrinsics.h(r9, "redirectionValidator");
        Intrinsics.h(r10, "api");
        if (r11 == null) goto L6;
        ((C3108n9) r11).c("DeeplinkHandler", "In appLinkOrDeepLinkHandled");
    L6:
        if (r8.length() != 0) goto L29;
        if (r11 == null) goto L31;
        ((C3108n9) r11).c("DeeplinkHandler", "AppLink url is Empty or null");
        return 2;
    L31:
        return 2;
    L29:
        List r3 = AbstractC3351x3.a(r7, r8);     // Catch: URISyntaxException -> L24
        if (r3.isEmpty() == true) goto L20;
        if (r11 == null) goto L18;
        ((C3108n9) r11).c("DeeplinkHandler", "Resolve Info " + ((ResolveInfo) r3.get(0)).activityInfo.name);
    L18:
        return a(r7, r8, (ResolveInfo) r3.get(0), r9, r10, r11);
    L20:
        if (r11 == null) goto L23;
        ((C3108n9) r11).c("DeeplinkHandler", " Resolve Info Empty");
    L23:
        return b(r7, r8, r9, r10, r11);
    L25:
        if (r11 == null) goto L32;
        ((C3108n9) r11).b("DeeplinkHandler", "URISyntaxException for url: " + r8);
        return 5;
    L32:
        return 5;
    }

    public static int b(Context r6, String r7, InterfaceC3116nh r8, String r9, InterfaceC3083m9 r10) {
        return AbstractC3351x3.a(r6, r7, r8, r9);
    L10:
        if (r10 == null) goto L12;
        ((C3108n9) r10).b("DeeplinkHandler", "SecurityException");
    L12:
        return 12;
    L13:
        if (r10 == null) goto L15;
        ((C3108n9) r10).b("DeeplinkHandler", "uriSyntaxException");
    L15:
        return 5;
    L5:
        e = move-exception;
        if (r10 == null) goto L9;
        ((C3108n9) r10).b("DeeplinkHandler", "Exception: " + e);
    L9:
        return 9;
    L18:
        return a(r6, r7, null, r8, r9, r10);
    L24:
        return a(r6, r7, null, r8, r9, r10);
    }

    public static boolean a(String r6, Context r7, InterfaceC3116nh r8, InterfaceC3083m9 r9) {
        Intrinsics.h(r6, "url");
        Intrinsics.h(r7, "context");
        Intrinsics.h(r8, "redirectionValidator");
        C3353x5.f49592a.getClass();
        if (C3353x5.r() == true) goto L6;
        return false;
    L6:
        if (r8.a() == true) goto L8;
        return false;
    L8:
        C2979i4 r10 = Y3.f47724a;
        Intrinsics.h(TelemetryConfig.class, "clazz");
        if (((TelemetryConfig) Y3.f47724a.a(TelemetryConfig.class)).getLpConfig().getUniversalLinkEnabled() == true) goto L21;
        return false;
    L21:
        Uri r11 = Uri.parse(r6);     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        Intrinsics.g(r11, "Uri.parse(this)");     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        Intent r12 = new Intent("android.intent.action.VIEW", r11);     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        Intrinsics.h(r12, "<this>");     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        r12.addCategory("android.intent.category.BROWSABLE");     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        Intrinsics.h(r12, "<this>");     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        r12.setFlags(268436992);     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        Intrinsics.h(r12, "<this>");     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        Intrinsics.h(r7, "context");     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        r7.startActivity(r12);     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        if (r9 == null) goto L23;
        ((C3108n9) r9).a("DeeplinkHandler", "openDefaultApplication: SUCCESS");     // Catch: NullPointerException -> L16 ActivityNotFoundException -> L18
        return true;
    L23:
        return true;
    L18:
        if (r9 == null) goto L20;
        ((C3108n9) r9).b("DeeplinkHandler", "openDefaultApplication: ActivityNotFoundException");
    L20:
        return false;
    L16:
        if (r9 == null) goto L20;
        ((C3108n9) r9).b("DeeplinkHandler", "openDefaultApplication: NullPointerException");
        goto L20
    }

    public static int a(Context r3, String r4, ResolveInfo r5, InterfaceC3116nh r6, String r7, InterfaceC3083m9 r8) {
        return AbstractC3351x3.a(r3, r4, r5, r6, r7);
    L15:
        if (r8 == null) goto L17;
        ((C3108n9) r8).b("DeeplinkHandler", "ActivityNotFoundException for url: " + r4);
    L17:
        return 6;
    L12:
        if (r8 == null) goto L14;
        ((C3108n9) r8).b("DeeplinkHandler", "NullPointerException for url: " + r4);
    L14:
        return 13;
    L18:
        if (r8 == null) goto L20;
        ((C3108n9) r8).b("DeeplinkHandler", "SecurityException for url: " + r4);
    L20:
        return 12;
    L9:
        if (r8 == null) goto L11;
        ((C3108n9) r8).b("DeeplinkHandler", "URISyntaxException for url: " + r4);
    L11:
        return 5;
    L5:
        e = move-exception;
        if (r8 == null) goto L8;
        ((C3108n9) r8).b("DeeplinkHandler", "Exception: " + e);
    L8:
        return 9;
    }
}
