package org.chromium.base;

import internal.J.N;
import java.util.ArrayList;
import org.chromium.base.task.PostTask;

/* JADX INFO: loaded from: classes7.dex */
public final class TraceEvent implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f97634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f97635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f97636d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f97637a;

    private TraceEvent(String r3, String r4) {
        this.f97637a = r3;
        b(r3, null);
    }

    public static TraceEvent a(String r3, String r4) {
        Object r5 = EarlyTraceEvent.f97592a;
        if (f97634b == true) goto L6;
        return null;
    L6:
        return new TraceEvent(r3, null);
    }

    public static void b(String r3, String r4) {
        Object r5 = EarlyTraceEvent.f97592a;
        if (f97634b == false) goto L6;
        N.M9XfPu17(r3, r4);
        return;
    }

    public static void c(String r3, String r4, long r5) {
        Object r6 = EarlyTraceEvent.f97592a;
        if (f97634b == false) goto L6;
        N.Mw73xTww(null, r5);
        return;
    }

    public static void d(String r3, long r4) {
        Object r5 = EarlyTraceEvent.f97592a;
        if (f97634b == false) goto L6;
        N.MffNhCLU(r4);
        return;
    }

    public static void e(String r3, String r4) {
        if (f97634b == false) goto L6;
        N.ML40H8ed("TraceEvent.LooperMonitor:IdleStats", r4);
        return;
    }

    static void h() {
        f97635c = true;
        if (f97634b == false) goto L6;
        zzab.b();
        ThreadUtils.a().getLooper().setMessageLogging(zzz.a());
        return;
    }

    public static void k() {
        if (f97634b == true) goto L5;
        return;
    L5:
        if (N.MnfJQqTB() == false) goto L13;
        b("instantAndroidViewHierarchy", null);
        ApplicationStatus.f();
        final ArrayList r3 = new ArrayList();
        if (r3.isEmpty() == false) goto L10;
        c("instantAndroidViewHierarchy", null, 0);
        return;
    L10:
        final long r6 = r3.hashCode();
        PostTask.b(0, new zzw(r6, r3), 0, null);
        c("instantAndroidViewHierarchy", null, r6);
        return;
    }

    static /* bridge */ /* synthetic */ boolean l() {
        return f97634b;
    }

    static /* bridge */ /* synthetic */ boolean m() {
        return f97636d;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        c(this.f97637a, null, 0);
    }
}
