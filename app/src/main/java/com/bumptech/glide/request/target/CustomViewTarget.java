package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.R;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CustomViewTarget<T extends View, Z> implements Target<Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f25495f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SizeDeterminer f25496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f25497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f25498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f25500e;

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.CustomViewTarget$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomViewTarget f25501a;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r3) {
            this.f25501a.o();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r3) {
            this.f25501a.n();
        }
    }

    @VisibleForTesting
    static final class SizeDeterminer {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f25502e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f25503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f25504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f25505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private SizeDeterminerLayoutListener f25506d;

        private static final class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f25507a;

            SizeDeterminerLayoutListener(SizeDeterminer r3) {
                this.f25507a = new WeakReference(r3);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2) == false) goto L5;
                Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
            L5:
                SizeDeterminer r3 = (SizeDeterminer) this.f25507a.get();
                if (r3 == null) goto L10;
                r3.a();
                return true;
            L10:
                return true;
            }
        }

        SizeDeterminer(View r3) {
            this.f25504b = new ArrayList();
            this.f25503a = r3;
        }

        private static int c(Context r3) {
            if (f25502e != null) goto L6;
            Display r4 = ((WindowManager) Preconditions.d((WindowManager) r3.getSystemService("window"))).getDefaultDisplay();
            Point r5 = new Point();
            r4.getSize(r5);
            f25502e = Integer.valueOf(Math.max(r5.x, r5.y));
        L6:
            return f25502e.intValue();
        }

        private int e(int r3, int r4, int r5) {
            int r6 = r4 - r5;
            if (r6 <= 0) goto L6;
            return r6;
        L6:
            if (this.f25505c == true) goto L8;
        L10:
            int r7 = r3 - r5;
            if (r7 <= 0) goto L14;
            return r7;
        L14:
            if (this.f25503a.isLayoutRequested() == false) goto L16;
        L22:
            return 0;
        L16:
            if (r4 != (-2)) goto L22;
            if (Log.isLoggable("CustomViewTarget", 4) == false) goto L21;
            Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        L21:
            return c(this.f25503a.getContext());
        L8:
            if (this.f25503a.isLayoutRequested() == false) goto L10;
            return 0;
        }

        private int f() {
            int r3 = this.f25503a.getPaddingTop() + this.f25503a.getPaddingBottom();
            ViewGroup.LayoutParams r4 = this.f25503a.getLayoutParams();
            if (r4 == null) goto L5;
            int r5 = r4.height;
        L7:
            return e(this.f25503a.getHeight(), r5, r3);
        L5:
            r5 = 0;
            goto L7
        }

        private int g() {
            int r3 = this.f25503a.getPaddingLeft() + this.f25503a.getPaddingRight();
            ViewGroup.LayoutParams r4 = this.f25503a.getLayoutParams();
            if (r4 == null) goto L5;
            int r5 = r4.width;
        L7:
            return e(this.f25503a.getWidth(), r5, r3);
        L5:
            r5 = 0;
            goto L7
        }

        private boolean h(int r3) {
            if (r3 <= 0) goto L4;
            return true;
        L4:
            if (r3 == Integer.MIN_VALUE) goto L10;
            return false;
        L10:
            return true;
        }

        private boolean i(int r3, int r4) {
            if (h(r3) == true) goto L5;
            return false;
        L5:
            if (h(r4) == false) goto L10;
            return true;
        L10:
            return false;
        }

        private void j(int r3, int r4) {
            Iterator r5 = new ArrayList(this.f25504b).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((SizeReadyCallback) r5.next()).d(r3, r4);
            goto L4
        }

        void a() {
            if (this.f25504b.isEmpty() == true) goto L10;
            int r3 = g();
            int r4 = f();
            if (i(r3, r4) == true) goto L8;
            return;
        L8:
            j(r3, r4);
            b();
            return;
        }

        void b() {
            ViewTreeObserver r3 = this.f25503a.getViewTreeObserver();
            if (r3.isAlive() == false) goto L5;
            r3.removeOnPreDrawListener(this.f25506d);
        L5:
            this.f25506d = null;
            this.f25504b.clear();
        }

        void d(SizeReadyCallback r4) {
            int r3 = g();
            int r5 = f();
            if (i(r3, r5) == false) goto L7;
            r4.d(r3, r5);
            return;
        L7:
            if (this.f25504b.contains(r4) == true) goto L10;
            this.f25504b.add(r4);
        L10:
            if (this.f25506d != null) goto L13;
            ViewTreeObserver r6 = this.f25503a.getViewTreeObserver();
            SizeDeterminerLayoutListener r7 = new SizeDeterminerLayoutListener(this);
            this.f25506d = r7;
            r6.addOnPreDrawListener(r7);
            return;
        }

        void k(SizeReadyCallback r3) {
            this.f25504b.remove(r3);
        }
    }

    static {
        f25495f = R.id.glide_custom_view_target_tag;
    }

    public CustomViewTarget(View r3) {
        this.f25497b = (View) Preconditions.d(r3);
        this.f25496a = new SizeDeterminer(r3);
    }

    private Object a() {
        return this.f25497b.getTag(f25495f);
    }

    private void f() {
        View.OnAttachStateChangeListener r3 = this.f25498c;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.f25500e == true) goto L10;
        this.f25497b.addOnAttachStateChangeListener(r3);
        this.f25500e = true;
        return;
    }

    private void k() {
        View.OnAttachStateChangeListener r3 = this.f25498c;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.f25500e == false) goto L10;
        this.f25497b.removeOnAttachStateChangeListener(r3);
        this.f25500e = false;
        return;
    }

    private void p(Object r3) {
        this.f25497b.setTag(f25495f, r3);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final Request b() {
        Object r3 = a();
        if (r3 != null) goto L5;
        return null;
    L5:
        if ((r3 instanceof Request) == false) goto L9;
        return (Request) r3;
    L9:
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void c(SizeReadyCallback r3) {
        this.f25496a.k(r3);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void d(Drawable r3) {
        this.f25496a.b();
        l(r3);
        if (this.f25499d == true) goto L6;
        k();
        return;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void g(Drawable r3) {
        f();
        m(r3);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void h(Request r3) {
        p(r3);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void j(SizeReadyCallback r3) {
        this.f25496a.d(r3);
    }

    protected abstract void l(Drawable r3);

    protected void m(Drawable r3) {
    }

    final void n() {
        Request r3 = b();
        if (r3 == null) goto L6;
        this.f25499d = true;
        r3.clear();
        this.f25499d = false;
        return;
    }

    final void o() {
        Request r3 = b();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.e() == false) goto L9;
        r3.h();
        return;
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
        return "Target for: " + this.f25497b;
    }
}
