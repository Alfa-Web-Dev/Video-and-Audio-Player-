package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.l;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.s;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.mbridge.msdk.thrid.okio.f f56447a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.mbridge.msdk.thrid.okio.f f56448b = null;

    static {
        f56447a = com.mbridge.msdk.thrid.okio.f.c("\"\\");
        f56448b = com.mbridge.msdk.thrid.okio.f.c("\t ,=");
    }

    public static long a(a0 r3) {
        return a(r3.m());
    }

    public static boolean b(a0 r8) {
        if (r8.s().e().equals("HEAD") == false) goto L5;
        return false;
    L5:
        int r3 = r8.k();
        if (r3 < 100) goto L10;
        if (r3 >= 200) goto L10;
    L15:
        if (a(r8) == (-1)) goto L17;
    L20:
        return true;
    L17:
        if ("chunked".equalsIgnoreCase(r8.b("Transfer-Encoding")) == true) goto L20;
        return false;
    L10:
        if (r3 == 204) goto L15;
        if (r3 == 304) goto L15;
        return true;
    }

    public static long a(r r3) {
        return a(r3.b("Content-Length"));
    }

    private static long a(String r3) {
        if (r3 != null) goto L8;
        return -1;
    L8:
        return Long.parseLong(r3);
    L10:
        return -1;
    }

    public static void a(l r3, s r4, r r5) {
        if (r3 == l.f56743a) goto L10;
        List<com.mbridge.msdk.thrid.okhttp.k> r6 = com.mbridge.msdk.thrid.okhttp.k.a(r4, r5);
        if (r6.isEmpty() == false) goto L8;
        return;
    L8:
        r3.a(r4, r6);
        return;
    }

    public static int b(String r3, int r4) {
    L3:
        if (r4 >= r3.length()) goto L10;
        char r5 = r3.charAt(r4);
        if (r5 == ' ') goto L9;
        if (r5 != '\t') goto L10;
    L9:
        r4 = r4 + 1;
    L10:
        return r4;
    }

    public static int a(String r3, int r4, String r5) {
    L3:
        if (r4 >= r3.length()) goto L8;
        if (r5.indexOf(r3.charAt(r4)) != (-1)) goto L8;
        r4 = r4 + 1;
    L8:
        return r4;
    }

    public static int a(String r3, int r4) {
        long r5 = Long.parseLong(r3);     // Catch: NumberFormatException -> L13
        if (r5 <= 2147483647L) goto L8;
        return Integer.MAX_VALUE;
    L8:
        if (r5 >= 0) goto L12;
        return 0;
    L12:
        return (int) r5;
    L13:
        return r4;
    }
}
