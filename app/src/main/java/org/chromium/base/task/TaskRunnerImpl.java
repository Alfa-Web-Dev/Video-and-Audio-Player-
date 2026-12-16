package org.chromium.base.task;

import internal.J.N;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: classes7.dex */
public class TaskRunnerImpl implements zzf {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ReferenceQueue f97643j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f97644k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Runnable[] f97645l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f97646m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f97647n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Set f97648o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f97649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f97650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f97651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile long f97652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Runnable f97653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f97654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f97655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Queue f97656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f97657i;

    static {
        f97643j = new ReferenceQueue();
        f97644k = new Object();
        f97645l = new Runnable[50];
        f97646m = 50;
        f97647n = new HashMap();
        f97648o = new HashSet();
    }

    protected TaskRunnerImpl(int r3, String r4, int r5) {
        this.f97653e = new zzg(this);
        this.f97654f = new Object();
        this.f97649a = r3;
        this.f97650b = r4.concat(".PreNativeTask.run");
        this.f97651c = r5;
    }

    static /* bridge */ /* synthetic */ long a(TaskRunnerImpl r3) {
        return r3.f97652d;
    }

    static /* bridge */ /* synthetic */ ReferenceQueue b() {
        return f97643j;
    }

    static /* bridge */ /* synthetic */ void c(long r3, Runnable r4, long r5, zzd r6) {
        h(r3, r4, 0, null);
    }

    private static void g() {
    L2:
        zzi r3 = (zzi) f97643j.poll();
        if (r3 == null) goto L4;
        N.MERCiIV8(r3.f97666a);
        Set r4 = f97648o;
        monitor-enter(r4);
        r4.remove(r3);     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    private static void h(long r3, Runnable r4, long r5, zzd r6) {
        Object r7 = f97644k;
        monitor-enter(r7);
        int r8 = 0;
    L21:
        Runnable[] r9 = f97645l;     // Catch: Throwable -> L12
        int r10 = r9.length;     // Catch: Throwable -> L12
        if (r8 >= 50) goto L15;
        if (r9[r8] == null) goto L9;
        r8 = r8 + 1;     // Catch: Throwable -> L12
        goto L21
    L9:
        r9[r8] = r4;     // Catch: Throwable -> L12
        monitor-exit(r7);     // Catch: Throwable -> L12
    L17:
        N.MGnQU$47(r3, 0, r8);
        return;
    L15:
        r8 = f97646m;     // Catch: Throwable -> L12
        f97646m = r8 + 1;     // Catch: Throwable -> L12
        f97647n.put(Integer.valueOf(r8), r4);     // Catch: Throwable -> L12
        monitor-exit(r7);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.base.task.zze
    public final void U0(Runnable r3, zzd r4) {
        s0(r3, 0, null);
    }

    final void d() {
        long r3 = N.M5_IQXaH(this.f97651c, this.f97649a);
        Object r4 = this.f97654f;
        monitor-enter(r4);
        Queue r5 = this.f97656h;     // Catch: Throwable -> L10
        if (r5 == null) goto L13;
        Iterator r6 = r5.iterator();     // Catch: Throwable -> L10
    L8:
        if (r6.hasNext() == false) goto L12;
        ((zzh) r6.next()).a(r3);     // Catch: Throwable -> L10
        goto L8
    L12:
        this.f97656h = null;     // Catch: Throwable -> L10
    L13:
        List r7 = this.f97657i;     // Catch: Throwable -> L10
        if (r7 == null) goto L20;
        Iterator r8 = r7.iterator();     // Catch: Throwable -> L10
    L17:
        if (r8.hasNext() == false) goto L19;
        ((zzh) r8.next()).a(r3);     // Catch: Throwable -> L10
        goto L17
    L19:
        this.f97657i = null;     // Catch: Throwable -> L10
    L20:
        this.f97652d = r3;     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        Set r9 = f97648o;
        monitor-enter(r9);
        r9.add(new zzi(this));     // Catch: Throwable -> L28
        monitor-exit(r9);     // Catch: Throwable -> L28
        g();
        return;
    L28:
        th = move-exception;
        throw th;
    L10:
        th = move-exception;
        throw th;
    }

    protected final void e() {
        TraceEvent r3 = TraceEvent.a(this.f97650b, null);
        Object r4 = this.f97654f;     // Catch: Throwable -> L17
        monitor-enter(r4);     // Catch: Throwable -> L17
        Queue r5 = this.f97656h;     // Catch: Throwable -> L9
        if (r5 != null) goto L11;
        monitor-exit(r4);     // Catch: Throwable -> L9
    L14:
        if (r3 == null) goto L31;
        r3.close();
        return;
    L31:
        return;
    L11:
        Runnable r6 = (Runnable) r5.poll();     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        r6.run();     // Catch: Throwable -> L17
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        if (r3 != null) goto L29;
    L26:
        throw th;
    L29:
        r3.close();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        th.addSuppressed(th);
        goto L26
    }

    @Override // java.util.concurrent.Executor
    public final /* synthetic */ void execute(Runnable r3) {
        U0(r3, null);
    }

    protected void f() {
        PostTask.a().execute(this.f97653e);
    }

    @Override // org.chromium.base.task.zzf
    public final void s0(Runnable r19, long r20, zzd r22) {
        int r3 = PostTask.f97642e;
        if (this.f97652d == 0) goto L6;
        h(this.f97652d, r19, 0, null);
        return;
    L6:
        Object r4 = this.f97654f;
        monitor-enter(r4);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (this.f97655g == true) goto L18;
        this.f97655g = true;     // Catch: Throwable -> L14
        if (PostTask.e(this) == true) goto L16;
        d();     // Catch: Throwable -> L14
        goto L18
    L16:
        this.f97656h = new ArrayDeque();     // Catch: Throwable -> L14
        this.f97657i = new ArrayList();     // Catch: Throwable -> L14
    L18:
        if (this.f97652d == 0) goto L22;
        h(this.f97652d, r19, 0, null);     // Catch: Throwable -> L14
        monitor-exit(r4);     // Catch: Throwable -> L14
        return;
    L22:
        zzh r5 = new zzh(r19, 0, null);     // Catch: Throwable -> L14
        this.f97656h.add(r5);     // Catch: Throwable -> L14
        f();     // Catch: Throwable -> L14
        monitor-exit(r4);     // Catch: Throwable -> L14
    }

    TaskRunnerImpl(int r3) {
        this(r3, "TaskRunnerImpl", 0);
        g();
    }
}
