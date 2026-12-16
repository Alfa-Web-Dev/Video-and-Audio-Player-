package com.vungle.ads.internal.task;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.v;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f81313g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f81314h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f81315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f81316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f81317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f81318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f81319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f81320f;

    static {
        f81313g = new Handler(Looper.getMainLooper());
        f81314h = r.class.getSimpleName();
    }

    public r(d r3, com.vungle.ads.internal.executor.j r4, h r5) {
        Intrinsics.h(r3, "creator");
        Intrinsics.h(r4, "executor");
        this.f81315a = r3;
        this.f81316b = r4;
        this.f81317c = r5;
        this.f81320f = Long.MAX_VALUE;
        this.f81318d = new CopyOnWriteArrayList();
        this.f81319e = new q(new WeakReference(this));
    }

    public final synchronized void a(e r9) {
        monitor-enter(this);
        Intrinsics.h(r9, "jobInfo");     // Catch: Throwable -> L13
        e r10 = r9.a();     // Catch: Throwable -> L13
        if (r10 == null) goto L20;
        String r3 = r10.d();     // Catch: Throwable -> L13
        long r4 = r10.b();     // Catch: Throwable -> L13
        r10.g();     // Catch: Throwable -> L13
        if (r10.f() == false) goto L19;
        Iterator r5 = this.f81318d.iterator();     // Catch: Throwable -> L13
    L9:
        if (r5.hasNext() == false) goto L19;
        p r6 = (p) r5.next();     // Catch: Throwable -> L13
        e r7 = r6.a();     // Catch: Throwable -> L13
        if (r7 == null) goto L15;
        String r8 = r7.d();     // Catch: Throwable -> L13
    L17:
        if (Intrinsics.c(r8, r3) == false) goto L9;
        boolean r11 = v.f81488a;     // Catch: Throwable -> L13
        String r12 = f81314h;     // Catch: Throwable -> L13
        Intrinsics.g(r12, AbstractID3v1Tag.TAG);     // Catch: Throwable -> L13
        u.a(r12, "replacing pending job with new " + r3);     // Catch: Throwable -> L13
        this.f81318d.remove(r6);     // Catch: Throwable -> L13
        goto L9
    L15:
        r8 = null;
    L19:
        this.f81318d.add(new p(SystemClock.uptimeMillis() + r4, r10));     // Catch: Throwable -> L13
        a();     // Catch: Throwable -> L13
    L20:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final synchronized void a() {
        monitor-enter(this);
        long r3 = SystemClock.uptimeMillis();     // Catch: Throwable -> L11
        Iterator r4 = this.f81318d.iterator();     // Catch: Throwable -> L11
        long r5 = Long.MAX_VALUE;
    L5:
        if (r4.hasNext() == false) goto L15;
        p r7 = (p) r4.next();     // Catch: Throwable -> L11
        long r8 = r7.f81310a;     // Catch: Throwable -> L11
        if (r3 >= r8) goto L8;
        r5 = Math.min(r5, r8);     // Catch: Throwable -> L11
        goto L5
    L8:
        this.f81318d.remove(r7);     // Catch: Throwable -> L11
        e r9 = r7.f81311b;     // Catch: Throwable -> L11
        if (r9 == null) goto L5;
        this.f81316b.execute(new f(r9, this.f81315a, this, this.f81317c));     // Catch: Throwable -> L11
        goto L5
    L15:
        if (r5 != Long.MAX_VALUE) goto L17;
    L19:
        this.f81320f = r5;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L17:
        if (r5 == this.f81320f) goto L19;
        Handler r6 = f81313g;     // Catch: Throwable -> L11
        r6.removeCallbacks(this.f81319e);     // Catch: Throwable -> L11
        r6.postAtTime(this.f81319e, f81314h, r5);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
