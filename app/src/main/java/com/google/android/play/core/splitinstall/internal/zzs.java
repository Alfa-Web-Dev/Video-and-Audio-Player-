package com.google.android.play.core.splitinstall.internal;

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
public abstract class zzs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final zzu f34747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntentFilter f34748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f34749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Set f34750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private zzr f34751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f34752f;

    protected zzs(zzu r3, IntentFilter r4, Context r5) {
        this.f34750d = new HashSet();
        this.f34751e = null;
        this.f34752f = false;
        this.f34747a = r3;
        this.f34748b = r4;
        this.f34749c = zzbr.a(r5);
    }

    private final void f() {
        if (this.f34752f == true) goto L7;
        if (this.f34750d.isEmpty() == false) goto L7;
    L13:
        if (this.f34752f == false) goto L15;
        return;
    L15:
        if (this.f34750d.isEmpty() == false) goto L21;
        zzr r3 = this.f34751e;
        if (r3 == null) goto L22;
        this.f34749c.unregisterReceiver(r3);
        this.f34751e = null;
        return;
    L22:
        return;
    L21:
        return;
    L7:
        if (this.f34751e != null) goto L13;
        zzr r4 = new zzr(this, null);
        this.f34751e = r4;
        if (Build.VERSION.SDK_INT < 33) goto L11;
        r.a(this.f34749c, r4, this.f34748b, 2);
        goto L13
    L11:
        this.f34749c.registerReceiver(r4, this.f34748b);
        goto L13
    }

    protected abstract void a(Context r3, Intent r4);

    public final synchronized void b(StateUpdatedListener r4) {
        monitor-enter(this);
        this.f34747a.d("registerListener", new Object[0]);     // Catch: Throwable -> L6
        zzbv.a(r4, "Registered Play Core listener should not be null.");     // Catch: Throwable -> L6
        this.f34750d.add(r4);     // Catch: Throwable -> L6
        f();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void c(boolean r3) {
        monitor-enter(this);
        this.f34752f = true;     // Catch: Throwable -> L7
        f();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void d(StateUpdatedListener r4) {
        monitor-enter(this);
        this.f34747a.d("unregisterListener", new Object[0]);     // Catch: Throwable -> L6
        zzbv.a(r4, "Unregistered Play Core listener should not be null.");     // Catch: Throwable -> L6
        this.f34750d.remove(r4);     // Catch: Throwable -> L6
        f();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void e(Object r3) {
        monitor-enter(this);
        Iterator r4 = new HashSet(this.f34750d).iterator();     // Catch: Throwable -> L8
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
