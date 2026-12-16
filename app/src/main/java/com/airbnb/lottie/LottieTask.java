package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieThreadFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public class LottieTask<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f22509e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f22510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f22511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f22512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile LottieResult f22513d;

    private static class LottieFutureTask<T> extends FutureTask<LottieResult<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LottieTask f22514a;

        LottieFutureTask(LottieTask r3, Callable r4) {
            super(r4);
            this.f22514a = r3;
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
        L9:
            th = move-exception;
            this.f22514a = null;
            throw th;
        L4:
            if (isCancelled() == false) goto L20;
            this.f22514a = null;
            return;
        L20:
            LottieTask.b(this.f22514a, get());     // Catch: Throwable -> L9 Throwable -> L11 InterruptedException -> L13
        L15:
            this.f22514a = null;
            return;
        L11:
            e = move-exception;
            LottieTask.b(this.f22514a, new LottieResult(e));     // Catch: Throwable -> L9
            goto L15
        }
    }

    static {
        f22509e = Executors.newCachedThreadPool(new LottieThreadFactory());
    }

    public LottieTask(Callable r3) {
        this(r3, false);
    }

    public static /* synthetic */ void a(LottieTask r3) {
        r3.h();
    }

    static /* synthetic */ void b(LottieTask r3, LottieResult r4) {
        r3.l(r4);
    }

    private synchronized void f(Throwable r3) {
        monitor-enter(this);
        ArrayList r4 = new ArrayList(this.f22511b);     // Catch: Throwable -> L8
        if (r4.isEmpty() == false) goto L10;
        Logger.d("Lottie encountered an error but no failure listener was added:", r3);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        Iterator r5 = r4.iterator();     // Catch: Throwable -> L8
    L12:
        if (r5.hasNext() == false) goto L15;
        ((LottieListener) r5.next()).onResult(r3);     // Catch: Throwable -> L8
        goto L12
    L15:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void g() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        h();
        return;
    L6:
        this.f22512c.post(new d0(this));
    }

    private void h() {
        LottieResult r3 = this.f22513d;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.b() == null) goto L9;
        i(r3.b());
        return;
    L9:
        f(r3.a());
    }

    private synchronized void i(Object r3) {
        monitor-enter(this);
        Iterator r4 = new ArrayList(this.f22510a).iterator();     // Catch: Throwable -> L8
    L5:
        if (r4.hasNext() == false) goto L10;
        ((LottieListener) r4.next()).onResult(r3);     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void l(LottieResult r3) {
        if (this.f22513d != null) goto L7;
        this.f22513d = r3;
        g();
        return;
    L7:
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized LottieTask c(LottieListener r3) {
        monitor-enter(this);
        LottieResult r4 = this.f22513d;     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
    L10:
        this.f22511b.add(r3);     // Catch: Throwable -> L8
        monitor-exit(this);
        return this;
    L6:
        if (r4.a() == null) goto L10;
        r3.onResult(r4.a());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized LottieTask d(LottieListener r3) {
        monitor-enter(this);
        LottieResult r4 = this.f22513d;     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
    L10:
        this.f22510a.add(r3);     // Catch: Throwable -> L8
        monitor-exit(this);
        return this;
    L6:
        if (r4.b() == null) goto L10;
        r3.onResult(r4.b());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public LottieResult e() {
        return this.f22513d;
    }

    public synchronized LottieTask j(LottieListener r3) {
        monitor-enter(this);
        this.f22511b.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized LottieTask k(LottieListener r3) {
        monitor-enter(this);
        this.f22510a.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public LottieTask(Object r3) {
        this.f22510a = new LinkedHashSet(1);
        this.f22511b = new LinkedHashSet(1);
        this.f22512c = new Handler(Looper.getMainLooper());
        this.f22513d = null;
        l(new LottieResult(r3));
    }

    LottieTask(Callable r3, boolean r4) {
        this.f22510a = new LinkedHashSet(1);
        this.f22511b = new LinkedHashSet(1);
        this.f22512c = new Handler(Looper.getMainLooper());
        this.f22513d = null;
        if (r4 == true) goto L11;
        f22509e.execute(new LottieFutureTask(this, r3));
        return;
    L11:
        l((LottieResult) r3.call());     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        l(new LottieResult(th));
    }
}
