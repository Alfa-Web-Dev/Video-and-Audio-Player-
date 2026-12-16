package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class S9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Ea f47404a;

    public static final Ea a() {
        if (f47404a != null) goto L10;
        Context r3 = Ji.f46860a;
        if (r3 == null) goto L7;
        ConcurrentHashMap r4 = Ea.f46485b;
        Ea r5 = Da.a(r3, "CrashSession-store");
    L8:
        f47404a = r5;
        goto L10
    L7:
        r5 = null;
    L10:
        return f47404a;
    }
}
