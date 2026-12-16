package com.vungle.ads.internal;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f80415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f80416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f80417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewTreeObserver.OnPreDrawListener f80418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b1 f80419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f80420f;

    public c1(WeakHashMap r3, Handler r4) {
        Intrinsics.h(r3, "trackedViews");
        Intrinsics.h(r4, "visibilityHandler");
        this.f80415a = r3;
        this.f80416b = r4;
        this.f80417c = new Rect();
        this.f80418d = new d2.g(this);
        this.f80419e = new b1(this);
    }

    public static final /* synthetic */ Map a(c1 r3) {
        return r3.f80415a;
    }

    public static final void b(c1 r3, View r4) {
        a1 r5 = (a1) r3.f80415a.get(r4);
        if (r5 == null) goto L13;
        ViewTreeObserver r6 = r5.f80397d;
        if (r6 == null) goto L14;
        r5.f80397d = null;
        if (r6.isAlive() == false) goto L12;
        r6.removeOnPreDrawListener(r3.f80418d);
        return;
    L12:
        return;
    L14:
        return;
    }

    public static final /* synthetic */ void c(c1 r3) {
        r3.f80420f = false;
    }

    public static final boolean d(c1 r4) {
        Intrinsics.h(r4, "this$0");
        if (r4.f80420f == true) goto L6;
        r4.f80420f = true;
        r4.f80416b.postDelayed(r4.f80419e, 100);
    L6:
        return true;
    }

    public static final boolean a(c1 r5, View r6, int r7) {
        r5.getClass();
        if (r6 != null) goto L5;
    L27:
        return false;
    L5:
        if (r6.getVisibility() != 0) goto L27;
        if (r6.getParent() == null) goto L27;
        ViewParent r3 = r6.getParent();
    L11:
        if ((r3 instanceof ViewGroup) == false) goto L18;
        ViewGroup r4 = (ViewGroup) r3;
        if (r4.getVisibility() != 0) goto L14;
        r3 = r4.getParent();
        goto L11
    L14:
        boolean r8 = com.vungle.ads.internal.util.v.f81488a;
        com.vungle.ads.internal.util.u.c("ImpressionTracker", "Parent visibility is not visible: " + r3);
        return false;
    L18:
        if (r6.getGlobalVisibleRect(r5.f80417c) == false) goto L27;
        long r9 = ((long) r5.f80417c.height()) * ((long) r5.f80417c.width());
        long r10 = ((long) r6.getHeight()) * ((long) r6.getWidth());
        if (r10 <= 0) goto L27;
        if ((((long) 100) * r9) < (((long) r7) * r10)) goto L27;
        return true;
    }

    public static final void b(c1 r3) {
        if (r3.f80420f == false) goto L5;
        return;
    L5:
        r3.f80420f = true;
        r3.f80416b.postDelayed(r3.f80419e, 100);
    }

    public c1() {
        this(new WeakHashMap(10), new Handler(Looper.getMainLooper()));
    }

    public final void a(View r6, z0 r7) {
        Intrinsics.h(r6, "view");
        a1 r3 = (a1) this.f80415a.get(r6);
        if (r3 != null) goto L29;
        r3 = new a1(new y0(this));
        this.f80415a.put(r6, r3);
        r6.addOnAttachStateChangeListener(r3.a());
        if (r6.isAttachedToWindow() == false) goto L26;
        a1 r4 = (a1) this.f80415a.get(r6);
        if (r4 == null) goto L26;
        ViewTreeObserver r5 = r6.getViewTreeObserver();
        if (r4.d() == r5) goto L26;
        a1 r8 = (a1) this.f80415a.get(r6);
        if (r8 == null) goto L22;
        ViewTreeObserver r9 = r8.f80397d;
        if (r9 == null) goto L22;
        r8.f80397d = null;
        if (r9.isAlive() == false) goto L22;
        r9.removeOnPreDrawListener(this.f80418d);
    L22:
        if (r5.isAlive() == true) goto L24;
        boolean r10 = com.vungle.ads.internal.util.v.f81488a;
        Intrinsics.g("c1", AbstractID3v1Tag.TAG);
        com.vungle.ads.internal.util.u.a("c1", "ViewTreeObserver of the tracked view's window is not alive, falling back to polling");
        goto L26
    L24:
        r5.addOnPreDrawListener(this.f80418d);
        r4.a(r5);
    L26:
        if (this.f80420f == true) goto L29;
        this.f80420f = true;
        this.f80416b.postDelayed(this.f80419e, 100);
    L29:
        r3.e();
        r3.a(r7);
    }

    public static final void a(c1 r4, View r5) {
        if (r4.f80415a.get(r5) == null) goto L28;
        a1 r3 = (a1) r4.f80415a.get(r5);
        if (r3 == null) goto L24;
        ViewTreeObserver r6 = r5.getViewTreeObserver();
        if (r3.d() == r6) goto L24;
        a1 r7 = (a1) r4.f80415a.get(r5);
        if (r7 == null) goto L20;
        ViewTreeObserver r8 = r7.f80397d;
        if (r8 == null) goto L20;
        r7.f80397d = null;
        if (r8.isAlive() == false) goto L20;
        r8.removeOnPreDrawListener(r4.f80418d);
    L20:
        if (r6.isAlive() == true) goto L22;
        boolean r9 = com.vungle.ads.internal.util.v.f81488a;
        Intrinsics.g("c1", AbstractID3v1Tag.TAG);
        com.vungle.ads.internal.util.u.a("c1", "ViewTreeObserver of the tracked view's window is not alive, falling back to polling");
        goto L24
    L22:
        r6.addOnPreDrawListener(r4.f80418d);
        r3.a(r6);
    L24:
        if (r4.f80420f == true) goto L29;
        r4.f80420f = true;
        r4.f80416b.postDelayed(r4.f80419e, 100);
        return;
    L29:
        return;
    }

    public final void a(View r4) {
        Intrinsics.h(r4, "view");
        a1 r3 = (a1) this.f80415a.get(r4);
        if (r3 == null) goto L11;
        ViewTreeObserver r5 = r3.f80397d;
        if (r5 == null) goto L11;
        r3.f80397d = null;
        if (r5.isAlive() == false) goto L11;
        r5.removeOnPreDrawListener(this.f80418d);
    L11:
        a1 r6 = (a1) this.f80415a.remove(r4);
        if (r6 == null) goto L15;
        r4.removeOnAttachStateChangeListener(r6.a());
        return;
    }

    public final void a() {
        Iterator r3 = CollectionsKt.j1(this.f80415a.keySet()).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        a((View) r3.next());
        goto L4
    L6:
        this.f80416b.removeCallbacks(this.f80419e);
        this.f80420f = false;
    }
}
