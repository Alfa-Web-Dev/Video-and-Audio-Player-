package com.apm.insight.l;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: com.apm.insight.l.k$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24171a = null;

        static {
            int[] r3 = new int[com.apm.insight.k.e.b.a().length];
            f24171a = r3;
            r3[com.apm.insight.k.e.b.f24111e.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            f24171a[com.apm.insight.k.e.b.f24109c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            f24171a[com.apm.insight.k.e.b.f24110d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            f24171a[com.apm.insight.k.e.b.f24112f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            f24171a[com.apm.insight.k.e.b.f24108b.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            f24171a[com.apm.insight.k.e.b.f24113g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    public static String a(Context r3) {
        return a(c(r3));
    }

    public static boolean b(Context r3) {
        ConnectivityManager r4 = (ConnectivityManager) r3.getSystemService("connectivity");     // Catch: Exception -> L13
        if (r4 != null) goto L6;
        return false;
    L6:
        NetworkInfo r5 = r4.getActiveNetworkInfo();     // Catch: Exception -> L13
        if (r5 == null) goto L12;
        if (r5.isAvailable() == false) goto L12;
        return true;
    L12:
        return false;
    }

    private static com.apm.insight.k.e.b c(Context r3) {
        ConnectivityManager r4 = (ConnectivityManager) r3.getSystemService("connectivity");     // Catch: Throwable -> L38
        if (r4 == null) goto L5;
        NetworkInfo r5 = r4.getActiveNetworkInfo();     // Catch: Throwable -> L38
        if (r5 == null) goto L37;
        if (r5.isAvailable() == false) goto L37;
        int r6 = r5.getType();     // Catch: Throwable -> L38
        if (1 == r6) goto L14;
        if (r6 != 0) goto L35;
        int r7 = ((TelephonyManager) r3.getSystemService("phone")).getNetworkType();     // Catch: Throwable -> L38
        if (r7 == 3) goto L33;
        if (r7 == 20) goto L31;
        if (r7 == 5) goto L33;
        if (r7 == 6) goto L33;
        switch(r7) {
            case 8: goto L33;
            case 9: goto L33;
            case 10: goto L33;
            default: goto L25;
        };     // Catch: Throwable -> L38
    L25:
        switch(r7) {
            case 12: goto L33;
            case 13: goto L29;
            case 14: goto L33;
            case 15: goto L33;
            default: goto L27;
        };     // Catch: Throwable -> L38
    L27:
        return com.apm.insight.k.e.b.f24108b;
    L29:
        return com.apm.insight.k.e.b.f24112f;
    L31:
        return com.apm.insight.k.e.b.f24113g;
    L33:
        return com.apm.insight.k.e.b.f24110d;
    L35:
        return com.apm.insight.k.e.b.f24108b;
    L14:
        return com.apm.insight.k.e.b.f24111e;
    L37:
        return com.apm.insight.k.e.b.f24107a;
    L5:
        return com.apm.insight.k.e.b.f24107a;
    L39:
        return com.apm.insight.k.e.b.f24108b;
    }

    private static String a(com.apm.insight.k.e.b r3) {
        switch(AnonymousClass1.f24171a[r3.ordinal()]) {
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L5;
            default: goto L17;
        };     // Catch: Exception -> L19
    L5:
        return "5g";
    L7:
        return "mobile";
    L9:
        return "4g";
    L11:
        return "3g";
    L13:
        return "2g";
    L15:
        return "wifi";
    L17:
        return "";
    L22:
        return "";
    }
}
