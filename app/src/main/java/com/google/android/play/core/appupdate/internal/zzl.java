package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.media3.common.util.r;
import com.google.android.play.core.listener.StateUpdatedListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final zzm f34209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntentFilter f34210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f34211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Set f34212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private zzk f34213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f34214f;

    protected zzl(zzm r3, IntentFilter r4, Context r5) {
        this.f34212d = new HashSet();
        this.f34213e = null;
        this.f34214f = false;
        this.f34209a = r3;
        this.f34210b = r4;
        this.f34211c = zzz.a(r5);
    }

    private final void e() {
        if (this.f34212d.isEmpty() == true) goto L11;
        if (this.f34213e != null) goto L11;
        zzk r3 = new zzk(this, null);
        this.f34213e = r3;
        if (Build.VERSION.SDK_INT < 33) goto L9;
        r.a(this.f34211c, r3, this.f34210b, 2);
        goto L11
    L9:
        this.f34211c.registerReceiver(r3, this.f34210b);
    L11:
        if (this.f34212d.isEmpty() == false) goto L16;
        zzk r4 = this.f34213e;
        if (r4 == null) goto L17;
        this.f34211c.unregisterReceiver(r4);
        this.f34213e = null;
        return;
    L17:
        return;
    }

    protected abstract void a(Context r3, Intent r4);

    public final synchronized void b(StateUpdatedListener r4) {
        monitor-enter(this);
        this.f34209a.d("registerListener", new Object[0]);     // Catch: Throwable -> L6
        zzac.a(r4, "Registered Play Core listener should not be null.");     // Catch: Throwable -> L6
        this.f34212d.add(r4);     // Catch: Throwable -> L6
        e();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void c(StateUpdatedListener r4) {
        monitor-enter(this);
        this.f34209a.d("unregisterListener", new Object[0]);     // Catch: Throwable -> L6
        zzac.a(r4, "Unregistered Play Core listener should not be null.");     // Catch: Throwable -> L6
        this.f34212d.remove(r4);     // Catch: Throwable -> L6
        e();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void d(Object r3) {
        monitor-enter(this);
        Iterator r4 = new HashSet(this.f34212d).iterator();     // Catch: Throwable -> L8
    L5:
        if (r4.hasNext() == false) goto L10;
        ((StateUpdatedListener) r4.next()).a(r3);     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
