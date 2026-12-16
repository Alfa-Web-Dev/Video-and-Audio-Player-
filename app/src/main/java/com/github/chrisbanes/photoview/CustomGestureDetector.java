package com.github.chrisbanes.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes3.dex */
class CustomGestureDetector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f32098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScaleGestureDetector f32100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VelocityTracker f32101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f32103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f32104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f32105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f32106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private OnGestureListener f32107j;

    CustomGestureDetector(Context r3, OnGestureListener r4) {
        this.f32098a = -1;
        this.f32099b = 0;
        ViewConfiguration r5 = ViewConfiguration.get(r3);
        this.f32106i = r5.getScaledMinimumFlingVelocity();
        this.f32105h = r5.getScaledTouchSlop();
        this.f32107j = r4;
        this.f32100c = new ScaleGestureDetector(r3, new AnonymousClass1(this));
    }

    static /* bridge */ /* synthetic */ OnGestureListener a(CustomGestureDetector r3) {
        return r3.f32107j;
    }

    private float b(MotionEvent r3) {
        return r3.getX(this.f32099b);
    L5:
        return r3.getX();
    }

    private float c(MotionEvent r3) {
        return r3.getY(this.f32099b);
    L5:
        return r3.getY();
    }

    private boolean g(MotionEvent r12) {
        int r3 = r12.getAction() & 255;
        int r4 = 0;
        if (r3 != 0) goto L5;
        this.f32098a = r12.getPointerId(0);
        VelocityTracker r5 = VelocityTracker.obtain();
        this.f32101d = r5;
        if (r5 == null) goto L47;
        r5.addMovement(r12);
    L47:
        this.f32103f = b(r12);
        this.f32104g = c(r12);
        this.f32102e = false;
    L48:
        int r6 = this.f32098a;
        if (r6 == (-1)) goto L51;
        r4 = r6;
    L51:
        this.f32099b = r12.findPointerIndex(r4);
        return true;
    L5:
        if (r3 != 1) goto L7;
        this.f32098a = -1;
        if (this.f32102e == true) goto L37;
    L41:
        VelocityTracker r7 = this.f32101d;
        if (r7 == null) goto L48;
        r7.recycle();
        this.f32101d = null;
        goto L48
    L37:
        if (this.f32101d == null) goto L41;
        this.f32103f = b(r12);
        this.f32104g = c(r12);
        this.f32101d.addMovement(r12);
        this.f32101d.computeCurrentVelocity(1000);
        float r8 = this.f32101d.getXVelocity();
        float r9 = this.f32101d.getYVelocity();
        if (Math.max(Math.abs(r8), Math.abs(r9)) < this.f32106i) goto L41;
        this.f32107j.b(this.f32103f, this.f32104g, -r8, -r9);
        goto L41
    L7:
        if (r3 != 2) goto L9;
        float r10 = b(r12);
        float r11 = c(r12);
        float r13 = r10 - this.f32103f;
        float r14 = r11 - this.f32104g;
        if (this.f32102e == true) goto L30;
        if (Math.sqrt((r13 * r13) + (r14 * r14)) < this.f32105h) goto L27;
        boolean r15 = true;
    L28:
        this.f32102e = r15;
        goto L30
    L27:
        r15 = false;
    L30:
        if (this.f32102e == false) goto L48;
        this.f32107j.a(r13, r14);
        this.f32103f = r10;
        this.f32104g = r11;
        VelocityTracker r16 = this.f32101d;
        if (r16 == null) goto L48;
        r16.addMovement(r12);
        goto L48
    L9:
        if (r3 != 3) goto L11;
        this.f32098a = -1;
        VelocityTracker r17 = this.f32101d;
        if (r17 == null) goto L48;
        r17.recycle();
        this.f32101d = null;
        goto L48
    L11:
        if (r3 != 6) goto L48;
        int r18 = Util.b(r12.getAction());
        if (r12.getPointerId(r18) != this.f32098a) goto L48;
        if (r18 != 0) goto L17;
        int r19 = 1;
    L18:
        this.f32098a = r12.getPointerId(r19);
        this.f32103f = r12.getX(r19);
        this.f32104g = r12.getY(r19);
        goto L48
    L17:
        r19 = 0;
        goto L18
    }

    public boolean d() {
        return this.f32102e;
    }

    public boolean e() {
        return this.f32100c.isInProgress();
    }

    public boolean f(MotionEvent r3) {
        this.f32100c.onTouchEvent(r3);     // Catch: IllegalArgumentException -> L4
        return g(r3);
    L4:
        return true;
    }
}
