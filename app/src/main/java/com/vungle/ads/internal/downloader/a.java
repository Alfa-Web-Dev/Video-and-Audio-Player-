package com.vungle.ads.internal.downloader;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static boolean a(c r3) {
        Intrinsics.h(r3, "error");
        if (r3.b() != 1) goto L13;
        int r4 = r3.c();
        if (r4 != (-1)) goto L7;
    L12:
        return true;
    L7:
        if (r4 == 408) goto L12;
        if (r4 == 500) goto L12;
        switch(r4) {
            case 502: goto L12;
            case 503: goto L12;
            case 504: goto L12;
            default: goto L15;
        };
    L15:
        return false;
    L13:
        return false;
    }
}
