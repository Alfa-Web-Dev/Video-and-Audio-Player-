package org.chromium.base;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.chromium.net.RegistrationPolicyApplicationStatus;

/* JADX INFO: loaded from: classes7.dex */
public final class ApplicationStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f97581a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static zzc f97582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static zzq f97583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static zzq f97584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f97585e = 0;

    static {
        f97581a = new HashMap();
        Collections.synchronizedMap(new HashMap());
    }

    public static int a() {
        Map r3 = f97581a;
        monitor-enter(r3);
        monitor-exit(r3);     // Catch: Throwable -> L7
        return 0;
    L7:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ zzc b() {
        return f97582b;
    }

    static /* bridge */ /* synthetic */ void c(zzc r3) {
        f97582b = r3;
    }

    public static void d(zzc r3) {
        if (f97583c != null) goto L5;
        f97583c = new zzq();
    L5:
        f97583c.f(r3);
    }

    public static void e(zzc r3) {
        zzq r4 = f97583c;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.h(r3);
    }

    public static boolean f() {
        Map r3 = f97581a;
        monitor-enter(r3);
        monitor-exit(r3);     // Catch: Throwable -> L7
        return false;
    L7:
        th = move-exception;
        throw th;
    }

    public static void g(RegistrationPolicyApplicationStatus r3) {
        if (f97584d != null) goto L5;
        f97584d = new zzq();
    L5:
        f97584d.f(r3);
    }

    public static void h(RegistrationPolicyApplicationStatus r3) {
        zzq r4 = f97584d;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.h(r3);
    }
}
