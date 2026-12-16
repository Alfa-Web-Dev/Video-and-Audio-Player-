package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class RequestFutureTarget<R> implements FutureTarget<R>, RequestListener<R> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Waiter f25435k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f25438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Waiter f25439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f25440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Request f25441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private GlideException f25445j;

    @VisibleForTesting
    static class Waiter {
        Waiter() {
        }

        void a(Object r3) {
            r3.notifyAll();
        }

        void b(Object r3, long r4) {
            r3.wait(r4);
        }
    }

    static {
        f25435k = new Waiter();
    }

    public RequestFutureTarget(int r3, int r4) {
        this(r3, r4, true, f25435k);
    }

    private synchronized Object k(Long r5) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f25438c == false) goto L11;
        if (isDone() == true) goto L11;
        Util.a();     // Catch: Throwable -> L8
    L11:
        if (this.f25442g == true) goto L52;
        if (this.f25444i == true) goto L50;
        if (this.f25443h == false) goto L20;
        Object r6 = this.f25440e;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r6;
    L20:
        if (r5 != null) goto L23;
        this.f25439d.b(this, 0);     // Catch: Throwable -> L8
    L31:
        if (Thread.interrupted() == true) goto L48;
        if (this.f25444i == true) goto L46;
        if (this.f25442g == true) goto L44;
        if (this.f25443h == false) goto L42;
        Object r7 = this.f25440e;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r7;
    L42:
        throw new TimeoutException();     // Catch: Throwable -> L8
    L44:
        throw new CancellationException();     // Catch: Throwable -> L8
    L46:
        throw new ExecutionException(this.f25445j);     // Catch: Throwable -> L8
    L48:
        throw new InterruptedException();     // Catch: Throwable -> L8
    L23:
        if (r5.longValue() <= 0) goto L31;
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L8
        long r4 = r5.longValue() + r3;     // Catch: Throwable -> L8
    L26:
        if (isDone() == true) goto L31;
        if (r3 >= r4) goto L31;
        this.f25439d.b(this, r4 - r3);     // Catch: Throwable -> L8
        r3 = System.currentTimeMillis();     // Catch: Throwable -> L8
        goto L26
    L50:
        throw new ExecutionException(this.f25445j);     // Catch: Throwable -> L8
    L52:
        throw new CancellationException();     // Catch: Throwable -> L8
    }

    @Override // com.bumptech.glide.request.RequestListener
    public synchronized boolean a(GlideException r3, Object r4, Target r5, boolean r6) {
        monitor-enter(this);
        this.f25444i = true;     // Catch: Throwable -> L8
        this.f25445j = r3;     // Catch: Throwable -> L8
        this.f25439d.a(this);     // Catch: Throwable -> L8
        monitor-exit(this);
        return false;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized Request b() {
        monitor-enter(this);
        Request r3 = this.f25441f;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void c(SizeReadyCallback r3) {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r3) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (isDone() == true) goto L6;
        this.f25442g = true;     // Catch: Throwable -> L8
        this.f25439d.a(this);     // Catch: Throwable -> L8
        Request r4 = null;
        if (r3 == false) goto L13;
        Request r5 = this.f25441f;     // Catch: Throwable -> L8
        this.f25441f = null;     // Catch: Throwable -> L8
        r4 = r5;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L8
        if (r4 == null) goto L16;
        r4.clear();
    L16:
        return true;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void d(Drawable r3) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void e(Object r3, Transition r4) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.bumptech.glide.request.RequestListener
    public synchronized boolean f(Object r3, Object r4, Target r5, DataSource r6, boolean r7) {
        monitor-enter(this);
        this.f25443h = true;     // Catch: Throwable -> L8
        this.f25440e = r3;     // Catch: Throwable -> L8
        this.f25439d.a(this);     // Catch: Throwable -> L8
        monitor-exit(this);
        return false;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void g(Drawable r3) {
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return k(null);
    L5:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void h(Request r3) {
        monitor-enter(this);
        this.f25441f = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void i(Drawable r3) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        monitor-enter(this);
        boolean r3 = this.f25442g;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f25442g == false) goto L6;
    L13:
        boolean r3 = true;
    L14:
        monitor-exit(this);
        return r3;
    L6:
        if (this.f25443h == true) goto L13;
        if (this.f25444i == true) goto L13;
        r3 = false;
        goto L14
    }

    @Override // com.bumptech.glide.request.target.Target
    public void j(SizeReadyCallback r3) {
        r3.d(this.f25436a, this.f25437b);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
    }

    public String toString() {
        String r3 = super.toString() + "[status=";
        monitor-enter(this);
        Request r4 = null;
        if (this.f25442g == false) goto L10;
        String r5 = "CANCELLED";
    L16:
        monitor-exit(this);     // Catch: Throwable -> L7
        if (r4 == null) goto L21;
        return r3 + r5 + ", request=[" + r4 + "]]";
    L21:
        return r3 + r5 + "]";
    L10:
        if (this.f25444i == false) goto L13;
        r5 = "FAILURE";
        goto L16
    L13:
        if (this.f25443h == false) goto L15;
        r5 = "SUCCESS";
        goto L16
    L15:
        r5 = "PENDING";
        r4 = this.f25441f;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    RequestFutureTarget(int r3, int r4, boolean r5, Waiter r6) {
        this.f25436a = r3;
        this.f25437b = r4;
        this.f25438c = r5;
        this.f25439d = r6;
    }

    @Override // java.util.concurrent.Future
    public Object get(long r3, TimeUnit r4) {
        return k(Long.valueOf(r4.toMillis(r3)));
    }
}
