package com.mbridge.msdk.util;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBConfiguration;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Boolean f57218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Boolean f57219b;

    static {
    }

    public static boolean a() {
        if (f57218a != null) goto L15;
    L10:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L15;
        q0.b("CommonUtils", "isChina", e);
        goto L15
    L5:
        if (Integer.parseInt(String.valueOf(MBConfiguration.SDK_VERSION.charAt(10))) != 2) goto L7;
        boolean r3 = true;
    L8:
        f57218a = Boolean.valueOf(r3);     // Catch: Exception -> L10
        return r3;
    L7:
        r3 = false;
    L15:
        if (f57218a != null) goto L17;
        return false;
    L17:
        if (f57218a.booleanValue() == true) goto L19;
        return false;
    L19:
        return true;
    }

    public static boolean b() {
        if (f57219b != null) goto L15;
    L10:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L15;
        q0.b("CommonUtils", "isOversea", e);
        goto L15
    L5:
        if (Integer.parseInt(String.valueOf(MBConfiguration.SDK_VERSION.charAt(10))) != 1) goto L7;
        boolean r3 = true;
    L8:
        f57219b = Boolean.valueOf(r3);     // Catch: Exception -> L10
        return r3;
    L7:
        r3 = false;
    L15:
        if (f57219b != null) goto L17;
        return false;
    L17:
        if (f57219b.booleanValue() == true) goto L19;
        return false;
    L19:
        return true;
    }
}
