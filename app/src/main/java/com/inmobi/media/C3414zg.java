package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3414zg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ea f49753a;

    public C3414zg(Context r3, String r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "sharePrefFile");
        ConcurrentHashMap r5 = Ea.f46485b;
        this.f49753a = Da.a(r3, r4);
    }

    public final String a(String r3) {
        Intrinsics.h(r3, "key");
        Ea r4 = this.f49753a;
        r4.getClass();
        Intrinsics.h(r3, "key");
        return r4.f46486a.getString(r3, null);
    }
}
