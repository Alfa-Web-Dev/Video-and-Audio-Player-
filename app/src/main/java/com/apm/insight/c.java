package com.apm.insight;

import com.apm.insight.l.g;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.apm.insight.b.a f23925a;

    static {
        f23925a = new com.apm.insight.b.a();
    }

    public static com.apm.insight.b.a a() {
        return f23925a;
    }

    public static void a(Throwable r3, String r4) {
        if (e.i().isEnsureEnable() == true) goto L5;
        return;
    L5:
        if (g.a(r3) == true) goto L9;
        com.apm.insight.f.b.a(r3, r4, "core_exception_monitor");
        return;
    }
}
