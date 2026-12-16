package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f24292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Printer> f24294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Printer> f24295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24296e;

    static {
        new AnonymousClass1();
    }

    private i() {
        this.f24293b = -1;
        this.f24294c = new ArrayList();
        this.f24295d = new ArrayList();
        this.f24296e = false;
    }

    public static i a() {
        if (f24292a != null) goto L16;
        monitor-enter(i.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f24292a != null) goto L11;
        f24292a = new i();     // Catch: Throwable -> L9
    L11:
        monitor-exit(i.class);     // Catch: Throwable -> L9
    L16:
        return f24292a;
    }

    static /* synthetic */ Printer c() {
        return null;
    }

    public final boolean b() {
        if (this.f24293b != (-1)) goto L5;
        return false;
    L5:
        if ((SystemClock.uptimeMillis() - this.f24293b) <= 5000) goto L10;
        return true;
    L10:
        return false;
    }

    final void b(String r3) {
        this.f24293b = SystemClock.uptimeMillis();
        a(this.f24295d, r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.apm.insight.a.b(e);
    }

    final void a(String r3) {
        this.f24293b = -1;
        a(this.f24294c, r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.apm.insight.a.a(e);
    }

    private static void a(List<? extends Printer> r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L20;
        int r5 = r3.size();     // Catch: Throwable -> L12
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L21;
        Printer r7 = r3.get(r6);     // Catch: Throwable -> L12
        if (r7 == null) goto L22;
        r7.println(r4);     // Catch: Throwable -> L12
        r6 = r6 + 1;
        goto L7
    L22:
        return;
    L21:
        return;
    L12:
        th = move-exception;
        com.apm.insight.a.a(th);
        return;
    }
}
