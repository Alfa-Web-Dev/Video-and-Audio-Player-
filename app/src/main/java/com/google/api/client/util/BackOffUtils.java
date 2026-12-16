package com.google.api.client.util;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class BackOffUtils {
    public static boolean a(Sleeper r4, BackOff r5) {
        long r3 = r5.a();
        if (r3 != (-1)) goto L6;
        return false;
    L6:
        r4.sleep(r3);
        return true;
    }
}
