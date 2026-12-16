package com.inmobi.media;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class Ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T9 f46285a;

    public Ak(T9 r3) {
        Intrinsics.h(r3, "mConfigIncludeIdMaskMap");
        this.f46285a = r3;
    }

    public final HashMap a() {
        HashMap r3 = new HashMap();
        HashMap r4 = new HashMap();
    L11:
        Intrinsics.g(Ak.class.getSimpleName(), "getSimpleName(...)");
    L12:
        String r5 = new JSONObject(r4).toString();
        Intrinsics.g(r5, "toString(...)");
        r3.put("u-id-map", r5);
        return r3;
    L4:
        if (this.f46285a.a() == false) goto L12;
        C3249t1 r6 = AbstractC3418zk.f49772a;     // Catch: Exception -> L11
        if (r6 == null) goto L12;
        String r7 = r6.f49273b;     // Catch: Exception -> L11
        if (r7 == null) goto L12;
        Intrinsics.e(r7);     // Catch: Exception -> L11
        r4.put("GPID", r7);     // Catch: Exception -> L11
        goto L12
    }
}
