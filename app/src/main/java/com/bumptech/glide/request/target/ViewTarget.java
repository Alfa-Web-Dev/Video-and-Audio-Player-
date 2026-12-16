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
@Deprecated
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f25528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f25529h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f25530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SizeDeterminer f25531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnAttachStateChangeListener f25532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f25533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f25534f;

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.ViewTarget$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewTarget f25535a;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r3) {
            this.f25535a.o();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r3) {
            this.f25535a.n();
        }
    }

    @VisibleForTesting
    static final class SizeDeterminer {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f25536e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f25537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f25538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f25539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private SizeDeterminerLayoutListener f25540d;

        private static final class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f25541a;

            SizeDeterminerLayoutListener(SizeDeterminer r3) {
                this.f25541a = new WeakReference(r3);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2) == false) goto L5;
                Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
            L5:
                SizeDeterminer r3 = (SizeDeterminer) this.f25541a.get();
                if (r3 == null) goto L10;
                r3.a();
                return true;
            L10:
                return true;
            }
        }

        SizeDeterminer(View r3) {
            this.f25538b = new ArrayList();
            this.f25537a = r3;
        }

        private static int c(Context r3) {
            if (f25536e != null) goto L6;
            Display r4 = ((WindowManager) Preconditions.d((WindowManager) r3.getSystemService("window"))).getDefaultDisplay();
            Point r5 = new Point();
            r4.getSize(r5);
            f25536e = Integer.valueOf(Math.max(r5.x, r5.y));
        L6:
            return f25536e.intValue();
        }

        private int e(int r3, int r4, int r5) {
            int r6 = r4 - r5;
            if (r6 <= 0) goto L6;
            return r6;
        L6:
            if (this.f25539c == true) goto L8;
        L10:
            int r7 = r3 - r5;
            if (r7 <= 0) goto L14;
            return r7;
        L14:
            if (this.f25537a.isLayoutRequested() == false) goto L16;
        L22:
            return 0;
        L16:
            if (r4 != (-2)) goto L22;
            if (Log.isLoggable("ViewTarget", 4) == false) goto L21;
            Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        L21:
            return c(this.f25537a.getContext());
        L8:
            if (this.f25537a.isLayoutRequested() == false) goto L10;
            return 0;
        }

        private int f() {
            int r3 = this.f25537a.getPaddingTop() + this.f25537a.getPaddingBottom();
            ViewGroup.LayoutParams r4 = this.f25537a.getLayoutParams();
            if (r4 == null) goto L5;
            int r5 = r4.height;
        L7:
            return e(this.f25537a.getHeight(), r5, r3);
        L5:
            r5 = 0;
            goto L7
        }

        private int g() {
            int r3 = this.f25537a.getPaddingLeft() + this.f25537a.getPaddingRight();
            ViewGroup.LayoutParams r4 = this.f25537a.getLayoutParams();
            if (r4 == null) goto L5;
            int r5 = r4.width;
        L7:
            return e(this.f25537a.getWidth(), r5, r3);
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
            Iterator r5 = new ArrayList(this.f25538b).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((SizeReadyCallback) r5.next()).d(r3, r4);
            goto L4
        }

        void a() {
            if (this.f25538b.isEmpty() == true) goto L10;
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
            ViewTreeObserver r3 = this.f25537a.getViewTreeObserver();
            if (r3.isAlive() == false) goto L5;
            r3.removeOnPreDrawListener(this.f25540d);
        L5:
            this.f25540d = null;
            this.f25538b.clear();
        }

        void d(SizeReadyCallback r4) {
            int r3 = g();
            int r5 = f();
            if (i(r3, r5) == false) goto L7;
            r4.d(r3, r5);
            return;
        L7:
            if (this.f25538b.contains(r4) == true) goto L10;
            this.f25538b.add(r4);
        L10:
            if (this.f25540d != null) goto L13;
            ViewTreeObserver r6 = this.f25537a.getViewTreeObserver();
            SizeDeterminerLayoutListener r7 = new SizeDeterminerLayoutListener(this);
            this.f25540d = r7;
            r6.addOnPreDrawListener(r7);
            return;
        }

        void k(SizeReadyCallback r3) {
            this.f25538b.remove(r3);
        }
    }

    static {
        f25529h = R.id.glide_custom_view_target_tag;
    }

    public ViewTarget(View r3) {
        this.f25530b = (View) Preconditions.d(r3);
        this.f25531c = new SizeDeterminer(r3);
    }

    private Object k() {
        return this.f25530b.getTag(f25529h);
    }

    private void l() {
        View.OnAttachStateChangeListener r3 = this.f25532d;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.f25534f == true) goto L10;
        this.f25530b.addOnAttachStateChangeListener(r3);
        this.f25534f = true;
        return;
    }

    private void m() {
        View.OnAttachStateChangeListener r3 = this.f25532d;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.f25534f == false) goto L10;
        this.f25530b.removeOnAttachStateChangeListener(r3);
        this.f25534f = false;
        return;
    }

    private void p(Object r3) {
        f25528g = true;
        this.f25530b.setTag(f25529h, r3);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public Request b() {
        Object r3 = k();
        if (r3 != null) goto L5;
        return null;
    L5:
        if ((r3 instanceof Request) == false) goto L9;
        return (Request) r3;
    L9:
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // com.bumptech.glide.request.target.Target
    public void c(SizeReadyCallback r3) {
        this.f25531c.k(r3);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void d(Drawable r3) {
        super.d(r3);
        this.f25531c.b();
        if (this.f25533e == true) goto L6;
        m();
        return;
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void g(Drawable r3) {
        super.g(r3);
        l();
    }

    public View getView() {
        return this.f25530b;
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void h(Request r3) {
        p(r3);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void j(SizeReadyCallback r3) {
        this.f25531c.d(r3);
    }

    void n() {
        Request r3 = b();
        if (r3 == null) goto L6;
        this.f25533e = true;
        r3.clear();
        this.f25533e = false;
        return;
    }

    void o() {
        Request r3 = b();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.e() == false) goto L9;
        r3.h();
        return;
    }

    public String toString() {
        return "Target for: " + this.f25530b;
    }
}
