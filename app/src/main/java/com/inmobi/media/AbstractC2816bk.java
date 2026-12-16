package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.bk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2816bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ea f47987a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f47988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Integer f47989c;

    static {
        Context r3 = Ji.f46860a;
        if (r3 == null) goto L5;
        ConcurrentHashMap r4 = Ea.f46485b;
        Ea r5 = Da.a(r3, "imtelemetrydboverflow");
    L6:
        f47987a = r5;
        f47988b = -1;
        return;
    L5:
        r5 = null;
        goto L6
    }

    public static int a() {
        if (f47988b != (-1)) goto L9;
        Ea r3 = f47987a;
        int r4 = 0;
        if (r3 == null) goto L7;
        Intrinsics.h("count", "key");
        r4 = r3.f46486a.getInt("count", 0);
    L7:
        f47988b = r4;
    L9:
        return f47988b;
    }
}
