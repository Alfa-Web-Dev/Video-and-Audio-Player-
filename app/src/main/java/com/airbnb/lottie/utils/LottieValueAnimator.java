package com.airbnb.lottie.utils;

import android.view.Choreographer;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: classes2.dex */
public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f23251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f23254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f23255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f23257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f23258k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private LottieComposition f23259l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f23260m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f23261n;

    public LottieValueAnimator() {
        this.f23251d = 1.0f;
        this.f23252e = false;
        this.f23253f = 0;
        this.f23254g = 0.0f;
        this.f23255h = 0.0f;
        this.f23256i = 0;
        this.f23257j = -2.1474836E9f;
        this.f23258k = 2.1474836E9f;
        this.f23260m = false;
        this.f23261n = false;
    }

    private void L() {
        if (this.f23259l == null) goto L12;
        float r3 = this.f23255h;
        if (r3 < this.f23257j) goto L11;
        if (r3 > this.f23258k) goto L11;
        return;
    L11:
        throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", new Object[]{Float.valueOf(this.f23257j), Float.valueOf(this.f23258k), Float.valueOf(this.f23255h)}));
    }

    private void j(float r3) {
        if (this.f23261n == true) goto L5;
    L8:
        i();
        return;
    L5:
        if (this.f23254g != r3) goto L8;
    }

    private float q() {
        LottieComposition r3 = this.f23259l;
        if (r3 != null) goto L7;
        return Float.MAX_VALUE;
    L7:
        return (1.0E9f / r3.i()) / Math.abs(this.f23251d);
    }

    private boolean u() {
        if (t() >= 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public void A() {
        this.f23260m = true;
        x();
        this.f23253f = 0;
        if (u() == false) goto L8;
        if (o() != s()) goto L8;
        D(r());
    L12:
        g();
        return;
    L8:
        if (u() == true) goto L12;
        if (o() != r()) goto L12;
        D(s());
        goto L12
    }

    public void B() {
        J(-t());
    }

    public void C(LottieComposition r3) {
        if (this.f23259l != null) goto L5;
        boolean r4 = true;
    L6:
        this.f23259l = r3;
        if (r4 == false) goto L9;
        F(Math.max(this.f23257j, r3.p()), Math.min(this.f23258k, r3.f()));
    L10:
        float r5 = this.f23255h;
        this.f23255h = 0.0f;
        this.f23254g = 0.0f;
        D((int) r5);
        i();
        return;
    L9:
        F((int) r3.p(), (int) r3.f());
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    public void D(float r3) {
        if (this.f23254g != r3) goto L5;
        return;
    L5:
        float r4 = MiscUtils.b(r3, s(), r());
        this.f23254g = r4;
        if (this.f23261n == false) goto L8;
        r4 = (float) Math.floor(r4);
    L8:
        this.f23255h = r4;
        this.f23253f = 0;
        i();
    }

    public void E(float r3) {
        F(this.f23257j, r3);
    }

    public void F(float r3, float r4) {
        if (r3 > r4) goto L21;
        LottieComposition r5 = this.f23259l;
        if (r5 != null) goto L7;
        float r6 = -3.4028235E38f;
    L8:
        LottieComposition r7 = this.f23259l;
        if (r7 != null) goto L11;
        float r8 = Float.MAX_VALUE;
    L12:
        float r9 = MiscUtils.b(r3, r6, r8);
        float r10 = MiscUtils.b(r4, r6, r8);
        if (r9 == this.f23257j) goto L15;
    L18:
        this.f23257j = r9;
        this.f23258k = r10;
        D((int) MiscUtils.b(this.f23255h, r9, r10));
        return;
    L15:
        if (r10 != this.f23258k) goto L18;
        return;
    L11:
        r8 = r7.f();
        goto L12
    L7:
        r6 = r5.p();
        goto L8
    L21:
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", new Object[]{Float.valueOf(r3), Float.valueOf(r4)}));
    }

    public void G(int r3) {
        F(r3, (int) this.f23258k);
    }

    public void J(float r3) {
        this.f23251d = r3;
    }

    public void K(boolean r3) {
        this.f23261n = r3;
    }

    @Override // com.airbnb.lottie.utils.BaseLottieAnimator
    void b() {
        super.b();
        c(u());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        b();
        y();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r7) {
        x();
        if (this.f23259l != null) goto L5;
        return;
    L5:
        if (isRunning() == true) goto L8;
        return;
    L8:
        if (L.h() == false) goto L10;
        L.b("LottieValueAnimator#doFrame");
    L10:
        long r3 = this.f23253f;
        long r4 = 0;
        if (r3 == 0) goto L14;
        r4 = r7 - r3;
    L14:
        float r5 = r4 / q();
        float r6 = this.f23254g;
        if (u() == false) goto L17;
        r5 = -r5;
    L17:
        float r8 = r6 + r5;
        boolean r9 = MiscUtils.d(r8, s(), r());
        float r10 = this.f23254g;
        float r11 = MiscUtils.b(r8, s(), r());
        this.f23254g = r11;
        if (this.f23261n == false) goto L20;
        r11 = (float) Math.floor(r11);
    L20:
        this.f23255h = r11;
        this.f23253f = r7;
        if (r9 == false) goto L23;
        j(r10);
    L41:
        L();
        if (L.h() == false) goto L46;
        L.c("LottieValueAnimator#doFrame");
        return;
    L46:
        return;
    L23:
        if (getRepeatCount() == (-1)) goto L32;
        if (this.f23256i < getRepeatCount()) goto L32;
        if (this.f23251d >= 0.0f) goto L29;
        float r12 = s();
    L30:
        this.f23254g = r12;
        this.f23255h = r12;
        y();
        j(r10);
        c(u());
        goto L41
    L29:
        r12 = r();
    L32:
        if (getRepeatMode() != 2) goto L35;
        this.f23252e = !this.f23252e;
        B();
    L39:
        this.f23253f = r7;
        j(r10);
        f();
        this.f23256i++;
        goto L41
    L35:
        if (u() == false) goto L37;
        float r13 = r();
    L38:
        this.f23254g = r13;
        this.f23255h = r13;
        goto L39
    L37:
        r13 = s();
        goto L38
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        if (this.f23259l != null) goto L7;
        return 0.0f;
    L7:
        if (u() == false) goto L11;
        float r3 = r() - this.f23255h;
        float r4 = r();
        float r5 = s();
    L10:
        return r3 / (r4 - r5);
    L11:
        r3 = this.f23255h - s();
        r4 = r();
        r5 = s();
        goto L10
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(n());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        LottieComposition r3 = this.f23259l;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return (long) r3.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f23260m;
    }

    public void l() {
        this.f23259l = null;
        this.f23257j = -2.1474836E9f;
        this.f23258k = 2.1474836E9f;
    }

    public void m() {
        y();
        c(u());
    }

    public float n() {
        LottieComposition r3 = this.f23259l;
        if (r3 != null) goto L7;
        return 0.0f;
    L7:
        return (this.f23255h - r3.p()) / (this.f23259l.f() - this.f23259l.p());
    }

    public float o() {
        return this.f23255h;
    }

    public float r() {
        LottieComposition r3 = this.f23259l;
        if (r3 != null) goto L6;
        return 0.0f;
    L6:
        float r4 = this.f23258k;
        if (r4 == 2.1474836E9f) goto L9;
        return r4;
    L9:
        return r3.f();
    }

    public float s() {
        LottieComposition r3 = this.f23259l;
        if (r3 != null) goto L6;
        return 0.0f;
    L6:
        float r4 = this.f23257j;
        if (r4 == (-2.1474836E9f)) goto L9;
        return r4;
    L9:
        return r3.p();
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int r3) {
        super.setRepeatMode(r3);
        if (r3 != 2) goto L5;
        return;
    L5:
        if (this.f23252e == false) goto L9;
        this.f23252e = false;
        B();
        return;
    }

    public float t() {
        return this.f23251d;
    }

    public void v() {
        y();
        e();
    }

    public void w() {
        this.f23260m = true;
        h(u());
        if (u() == false) goto L5;
        float r3 = r();
    L6:
        D((int) r3);
        this.f23253f = 0;
        this.f23256i = 0;
        x();
        return;
    L5:
        r3 = s();
        goto L6
    }

    protected void x() {
        if (isRunning() == false) goto L6;
        z(false);
        Choreographer.getInstance().postFrameCallback(this);
        return;
    }

    protected void y() {
        z(true);
    }

    protected void z(boolean r3) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (r3 == false) goto L6;
        this.f23260m = false;
        return;
    }
}
