package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.manager.TargetTracker;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class RequestManager implements ComponentCallbacks2, LifecycleListener, ModelTypes<RequestBuilder<Drawable>> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final RequestOptions f24427m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final RequestOptions f24428n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final RequestOptions f24429o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Glide f24430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f24431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Lifecycle f24432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RequestTracker f24433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RequestManagerTreeNode f24434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TargetTracker f24435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f24436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ConnectivityMonitor f24437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArrayList f24438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RequestOptions f24439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24441l;

    private static class ClearTarget extends CustomViewTarget<View, Object> {
        ClearTarget(View r3) {
            super(r3);
        }

        @Override // com.bumptech.glide.request.target.Target
        public void e(Object r3, Transition r4) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void i(Drawable r3) {
        }

        @Override // com.bumptech.glide.request.target.CustomViewTarget
        protected void l(Drawable r3) {
        }
    }

    private class RequestManagerConnectivityListener implements ConnectivityMonitor.ConnectivityListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RequestTracker f24443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RequestManager f24444b;

        RequestManagerConnectivityListener(RequestManager r3, RequestTracker r4) {
            this.f24444b = r3;
            this.f24443a = r4;
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.ConnectivityListener
        public void a(boolean r3) {
            if (r3 == false) goto L11;
            RequestManager r4 = this.f24444b;
            monitor-enter(r4);
            this.f24443a.e();     // Catch: Throwable -> L8
            monitor-exit(r4);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        }
    }

    static {
        f24427m = (RequestOptions) RequestOptions.H0(Bitmap.class).d0();
        f24428n = (RequestOptions) RequestOptions.H0(GifDrawable.class).d0();
        f24429o = (RequestOptions) ((RequestOptions) RequestOptions.I0(DiskCacheStrategy.f24716c).n0(Priority.f24408d)).x0(true);
    }

    public RequestManager(Glide r8, Lifecycle r9, RequestManagerTreeNode r10, Context r11) {
        this(r8, r9, r10, new RequestTracker(), r8.g(), r11);
    }

    private void H(Target r3) {
        boolean r4 = G(r3);
        Request r5 = r3.b();
        if (r4 == false) goto L5;
        return;
    L5:
        if (this.f24430a.p(r3) == true) goto L10;
        if (r5 == null) goto L11;
        r3.h(null);
        r5.clear();
        return;
    L11:
        return;
    }

    private synchronized void I(RequestOptions r3) {
        monitor-enter(this);
        this.f24439j = (RequestOptions) this.f24439j.b(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void o() {
        monitor-enter(this);
        Iterator r3 = this.f24435f.f().iterator();     // Catch: Throwable -> L7
    L5:
        if (r3.hasNext() == false) goto L9;
        n((Target) r3.next());     // Catch: Throwable -> L7
        goto L5
    L9:
        this.f24435f.a();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void A() {
        monitor-enter(this);
        z();     // Catch: Throwable -> L8
        Iterator r3 = this.f24434e.a().iterator();     // Catch: Throwable -> L8
    L5:
        if (r3.hasNext() == false) goto L10;
        ((RequestManager) r3.next()).z();     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void B() {
        monitor-enter(this);
        this.f24433d.d();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void C() {
        monitor-enter(this);
        this.f24433d.f();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized RequestManager D(RequestOptions r3) {
        monitor-enter(this);
        E(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    protected synchronized void E(RequestOptions r3) {
        monitor-enter(this);
        this.f24439j = (RequestOptions) ((RequestOptions) r3.i()).c();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void F(Target r3, Request r4) {
        monitor-enter(this);
        this.f24435f.k(r3);     // Catch: Throwable -> L6
        this.f24433d.g(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean G(Target r4) {
        monitor-enter(this);
        Request r3 = r4.b();     // Catch: Throwable -> L13
        if (r3 != null) goto L9;
        monitor-exit(this);
        return true;
    L9:
        if (this.f24433d.a(r3) == false) goto L15;
        this.f24435f.l(r4);     // Catch: Throwable -> L13
        r4.h(null);     // Catch: Throwable -> L13
        monitor-exit(this);
        return true;
    L15:
        monitor-exit(this);
        return false;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized RequestManager a(RequestOptions r3) {
        monitor-enter(this);
        I(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public RequestBuilder f(Class r4) {
        return new RequestBuilder(this.f24430a, this, r4, this.f24431b);
    }

    public RequestBuilder k() {
        return f(Bitmap.class).I0(f24427m);
    }

    public RequestBuilder l() {
        return f(Drawable.class);
    }

    public void m(View r3) {
        n(new ClearTarget(r3));
    }

    public void n(Target r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        H(r3);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r3) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void onDestroy() {
        monitor-enter(this);
        this.f24435f.onDestroy();     // Catch: Throwable -> L6
        o();     // Catch: Throwable -> L6
        this.f24433d.b();     // Catch: Throwable -> L6
        this.f24432c.a(this);     // Catch: Throwable -> L6
        this.f24432c.a(this.f24437h);     // Catch: Throwable -> L6
        Util.x(this.f24436g);     // Catch: Throwable -> L6
        this.f24430a.s(this);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void onStart() {
        monitor-enter(this);
        C();     // Catch: Throwable -> L6
        this.f24435f.onStart();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void onStop() {
        monitor-enter(this);
        this.f24435f.onStop();     // Catch: Throwable -> L6
        if (this.f24441l == false) goto L8;
        o();     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return;
    L8:
        B();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int r3) {
        if (r3 == 60) goto L5;
        return;
    L5:
        if (this.f24440k == false) goto L9;
        A();
        return;
    }

    List p() {
        return this.f24438i;
    }

    synchronized RequestOptions q() {
        monitor-enter(this);
        RequestOptions r3 = this.f24439j;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    TransitionOptions r(Class r3) {
        return this.f24430a.i().e(r3);
    }

    public RequestBuilder s(Bitmap r3) {
        return l().W0(r3);
    }

    public RequestBuilder t(Uri r3) {
        return l().X0(r3);
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r3 = super.toString() + "{tracker=" + this.f24433d + ", treeNode=" + this.f24434e + "}";     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public RequestBuilder u(File r3) {
        return l().Y0(r3);
    }

    public RequestBuilder v(Integer r3) {
        return l().Z0(r3);
    }

    public RequestBuilder w(Object r3) {
        return l().a1(r3);
    }

    public RequestBuilder x(String r3) {
        return l().b1(r3);
    }

    public RequestBuilder y(byte[] r3) {
        return l().c1(r3);
    }

    public synchronized void z() {
        monitor-enter(this);
        this.f24433d.c();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    RequestManager(Glide r3, Lifecycle r4, RequestManagerTreeNode r5, RequestTracker r6, ConnectivityMonitorFactory r7, Context r8) {
        this.f24435f = new TargetTracker();
        Runnable r9 = new AnonymousClass1(this);
        this.f24436g = r9;
        this.f24430a = r3;
        this.f24432c = r4;
        this.f24434e = r5;
        this.f24433d = r6;
        this.f24431b = r8;
        ConnectivityMonitor r10 = r7.a(r8.getApplicationContext(), new RequestManagerConnectivityListener(this, r6));
        this.f24437h = r10;
        r3.o(this);
        if (Util.s() == false) goto L5;
        Util.w(r9);
    L6:
        r4.b(r10);
        this.f24438i = new CopyOnWriteArrayList(r3.i().c());
        E(r3.i().d());
        return;
    L5:
        r4.b(this);
        goto L6
    }
}
