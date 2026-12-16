package com.mbridge.msdk.mbnative.controller;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.tools.e1;
import com.mbridge.msdk.foundation.tools.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<ViewTreeObserver> f54766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<View> f54767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f54768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f54769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f54770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f54771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54772g;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f54773a;

        a(c r3) {
            this.f54773a = r3;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            c.a(this.f54773a);
            return true;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f54774a;

        b(c r3) {
            this.f54774a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.b(this.f54774a);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.c$c, reason: collision with other inner class name */
    class RunnableC0277c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f54775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f54776b;

        RunnableC0277c(c r3, View r4) {
            this.f54776b = r3;
            this.f54775a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewTreeObserver r3 = this.f54775a.getViewTreeObserver();
            if (r3 != null) goto L5;
        L7:
            c.a(this.f54776b, new WeakReference(r3));
            if (c.c(this.f54776b) == null) goto L11;
            r3.addOnPreDrawListener(c.c(this.f54776b));
            return;
        L11:
            return;
        L5:
            if (r3.isAlive() == true) goto L7;
        }
    }

    public interface d {
        void a(ArrayList<View> r3, ArrayList<View> r4);
    }

    public c(List<View> r3, d r4, Handler r5, int r6) {
        ArrayList r7 = new ArrayList();
        this.f54767b = r7;
        this.f54768c = null;
        this.f54769d = r4;
        this.f54770e = r5;
        this.f54772g = r6;
        if (r3 == null) goto L5;
        this.f54767b = r3;
    L6:
        c();
        return;
    L5:
        r7.clear();
        goto L6
    }

    static /* synthetic */ void a(c r3) {
        r3.b();
    }

    static /* synthetic */ void b(c r3) {
        r3.d();
    }

    static /* synthetic */ ViewTreeObserver.OnPreDrawListener c(c r3) {
        return r3.f54768c;
    }

    private void d() {
        int r3 = 0;
        this.f54771f = false;     // Catch: Exception -> L23
        List<View> r4 = this.f54767b;     // Catch: Exception -> L23
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.size() <= 0) goto L30;
        ArrayList<View> r5 = new ArrayList();     // Catch: Exception -> L23
        ArrayList<View> r6 = new ArrayList();     // Catch: Exception -> L23
    L9:
        if (r3 >= this.f54767b.size()) goto L15;
        View r7 = this.f54767b.get(r3);     // Catch: Exception -> L23
        if (b(r7) == false) goto L13;
        r5.add(r7);     // Catch: Exception -> L23
    L14:
        r3 = r3 + 1;     // Catch: Exception -> L23
        goto L9
    L13:
        r6.add(r7);     // Catch: Exception -> L23
        goto L14
    L15:
        d r8 = this.f54769d;     // Catch: Exception -> L23
        if (r8 == null) goto L19;
        r8.a(r5, r6);     // Catch: Exception -> L23
    L19:
        if (r5.size() <= 0) goto L21;
        a();     // Catch: Exception -> L23
    L21:
        r5.clear();     // Catch: Exception -> L23
        r6.clear();     // Catch: Exception -> L23
        return;
    L30:
        return;
    }

    static /* synthetic */ WeakReference a(c r3, WeakReference r4) {
        r3.f54766a = r4;
        return r4;
    }

    private void b() {
        if (this.f54771f == false) goto L5;
        return;
    L5:
        Handler r3 = this.f54770e;
        if (r3 != null) goto L8;
    L11:
        this.f54771f = true;
        return;
    L8:
        if (this.f54772g != 1) goto L10;
        d();
        goto L11
    L10:
        r3.postDelayed(new b(this), 100);
        goto L11
    }

    private void c() {
        b();     // Catch: Throwable -> L5
    L12:
        this.f54768c = new a(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        q0.b("ImpressionTracker", th.getMessage(), th);
        return;
    L5:
        th = move-exception;
        q0.b("ImpressionTracker", th.getMessage(), th);
        goto L12
    }

    public void a(View r3) {
        if (r3 == null) goto L4;
        View r4 = f.a(r3.getContext(), r3);
        this.f54767b.add(r3);
    L16:
        if (r4 != null) goto L18;
        return;
    L18:
        r4.post(new RunnableC0277c(this, r4));
        return;
    L4:
        List<View> r5 = this.f54767b;
        r4 = null;
        if (r5 == null) goto L16;
        if (r5.size() <= 0) goto L16;
        int r6 = 0;
    L10:
        if (r6 >= this.f54767b.size()) goto L16;
        View r7 = this.f54767b.get(r6);
        if (r7 == null) goto L15;
        r4 = f.a(r7.getContext(), r7);
        if (r4 != null) goto L16;
    L15:
        r6 = r6 + 1;
        goto L10
    }

    private boolean b(View r3) {
        return !e1.a(r3, this.f54772g);
    }

    public void a() {
        this.f54771f = false;     // Catch: Throwable -> L18
        WeakReference<ViewTreeObserver> r3 = this.f54766a;     // Catch: Throwable -> L18
        if (r3 != null) goto L6;
    L13:
        this.f54769d = null;     // Catch: Throwable -> L18
        this.f54768c = null;     // Catch: Throwable -> L18
        List<View> r4 = this.f54767b;     // Catch: Throwable -> L18
        if (r4 == null) goto L16;
        r4.clear();     // Catch: Throwable -> L18
    L16:
        this.f54767b = null;     // Catch: Throwable -> L18
        return;
    L6:
        if (r3.get() == null) goto L13;
        ViewTreeObserver r5 = this.f54766a.get();     // Catch: Throwable -> L18
        if (r5 != null) goto L10;
    L12:
        this.f54766a.clear();     // Catch: Throwable -> L18
        goto L13
    L10:
        if (r5.isAlive() == false) goto L12;
        r5.removeOnPreDrawListener(this.f54768c);     // Catch: Throwable -> L18
    }
}
