package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Da {
    public static String a(String r3) {
        Intrinsics.h(r3, "fileKey");
        return "com.im.keyValueStore." + r3;
    }

    public static Ea a(Context r3, String r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "fileKey");
        String r5 = a(r4);
        ConcurrentHashMap r6 = Ea.f46485b;
        Ea r7 = (Ea) r6.get(r5);
        if (r7 != null) goto L7;
        r7 = new Ea(r3, r5);
        Ea r8 = (Ea) r6.putIfAbsent(r5, r7);
        if (r8 == null) goto L7;
        return r8;
    L7:
        return r7;
    }
}
