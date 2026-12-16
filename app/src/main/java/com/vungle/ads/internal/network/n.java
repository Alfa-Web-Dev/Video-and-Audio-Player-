package com.vungle.ads.internal.network;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n {
    public static o a(Object r3, Response r4) {
        Intrinsics.h(r4, "rawResponse");
        if (r4.v0() == false) goto L7;
        return new o(r4, r3, 0);
    L7:
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public static o a(Response r3) {
        Intrinsics.h(r3, "rawResponse");
        if (r3.v0() == true) goto L7;
        return new o(r3, null, 0);
    L7:
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }
}
