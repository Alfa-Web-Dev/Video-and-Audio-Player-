package com.inmobi.media;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class G2 implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G2 f46624a = null;

    static {
        f46624a = new G2();
    }

    public G2() {
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain r5) {
        Intrinsics.h(r5, "chain");
        Request r3 = r5.H();
        String r4 = H2.f46678a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        Objects.toString(r3);
        Response r6 = r5.a(r3);     // Catch: Exception -> L5
        Intrinsics.g(r4, "access$getTAG$p(...)");     // Catch: Exception -> L5
        Objects.toString(r6);     // Catch: Exception -> L5
        Intrinsics.e(r3);     // Catch: Exception -> L5
        Intrinsics.h(r3, "request");     // Catch: Exception -> L5
        Intrinsics.g(r4, "access$getTAG$p(...)");     // Catch: Exception -> L5
        Objects.toString(r3);     // Catch: Exception -> L5
        Objects.toString(r6);     // Catch: Exception -> L5
        Intrinsics.e(r6);     // Catch: Exception -> L5
        return r6;
    L5:
        e = move-exception;
        String r7 = H2.f46678a;
        Objects.toString(r3);
        Intrinsics.e(r3);
        Intrinsics.h(r3, "request");
        throw e;
    }
}
