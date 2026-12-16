package com.apm.insight.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public a() {
        com.apm.insight.f.a.a();
    }

    public static void a(String r3) {
        if (com.apm.insight.e.i().isEnsureEnable() == false) goto L6;
        com.apm.insight.f.b.a(Thread.currentThread().getStackTrace(), r3, "EnsureNotReachHere");
        return;
    }
}
