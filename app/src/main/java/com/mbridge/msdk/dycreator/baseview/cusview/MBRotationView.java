package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class MBRotationView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Camera f52986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Matrix f52987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f52993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f52994i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f52995j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f52996k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f52997l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f52998m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f52999n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f53000o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Runnable f53001p;

    public MBRotationView(Context r3) {
        super(r3);
        this.f52990e = 40;
        this.f52991f = 20;
        this.f52992g = 0;
        this.f52993h = 0;
        this.f52995j = 0;
        this.f52996k = 0.5f;
        this.f52997l = 0.9f;
        this.f52998m = true;
        this.f52999n = false;
        this.f53000o = false;
        this.f53001p = new AnonymousClass1(this);
        a();
    }

    static /* synthetic */ void a(MBRotationView r3) {
        r3.b();
    }

    private void b(Canvas r7) {
        int r3 = getHeight() / 2;
        int r4 = ((this.f52992g * this.f52988c) / 2) / this.f52990e;
        a(r7, r4, r3, 0);
        a(r7, r4, r3, 1);
        if (Math.abs(this.f52992g) <= (this.f52990e / 2)) goto L6;
        a(r7, r4, r3, 3);
        a(r7, r4, r3, 2);
        return;
    L6:
        a(r7, r4, r3, 2);
        a(r7, r4, r3, 3);
    }

    private int c(int r3) {
        if (r3 == 0) goto L22;
        if (r3 == 1) goto L18;
        if (r3 == 2) goto L12;
        if (r3 == 3) goto L10;
        int r4 = 0;
    L25:
        int r5 = r4 % getChildCount();
        if (r5 < 0) goto L29;
        return r5;
    L29:
        return r5 + getChildCount();
    L10:
        r4 = this.f52993h;
        goto L25
    L12:
        if (this.f53000o == false) goto L15;
        int r6 = this.f52993h;
    L14:
        r4 = r6 - 1;
        goto L25
    L15:
        int r7 = this.f52993h;
    L16:
        r4 = r7 + 1;
        goto L25
    L18:
        if (this.f53000o == false) goto L20;
        r7 = this.f52993h;
        goto L16
    L20:
        r6 = this.f52993h;
        goto L14
    L22:
        if (this.f53000o == false) goto L24;
        r4 = this.f52993h - 2;
        goto L25
    L24:
        r4 = this.f52993h + 2;
        goto L25
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r3) {
        if (getChildCount() != 0) goto L6;
        return;
    L6:
        if (this.f52999n == false) goto L9;
        b(r3);
        return;
    L9:
        a(r3);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        int r11 = r9 - r7;
        float r12 = r11;
        float r13 = this.f52996k;
        int r3 = (int) (((1.0f - r13) * r12) / 2.0f);
        int r14 = r10 - r8;
        float r15 = r14;
        float r4 = this.f52997l;
        int r5 = (int) (((1.0f - r4) * r15) / 2.0f);
        this.f52988c = (int) (r15 * r4);
        this.f52989d = (int) (r12 * r13);
        int r16 = getChildCount();
        int r17 = 0;
    L3:
        if (r17 >= r16) goto L8;
        View r18 = getChildAt(r17);
        r18.layout(r3, r5, r11 - r3, r14 - r5);
        r18.setClickable(true);
        ViewGroup.LayoutParams r19 = r18.getLayoutParams();
        int r20 = r19.width;
        int r21 = this.f52989d;
        if (r20 == r21) goto L7;
        r19.width = r21;
        r19.height = this.f52988c;
        r18.setLayoutParams(r19);
    L7:
        r17 = r17 + 1;
        goto L3
    }

    public void setAutoscroll(boolean r4) {
        if (r4 == false) goto L4;
        postDelayed(this.f53001p, 1000 / this.f52991f);
    L4:
        this.f52998m = r4;
    }

    public void setHeightRatio(float r3) {
        this.f52997l = r3;
    }

    public void setRotateV(boolean r3) {
        this.f52999n = r3;
        invalidate();
    }

    public void setWidthRatio(float r3) {
        this.f52996k = r3;
    }

    private void a() {
        this.f52986a = new Camera();
        this.f52987b = new Matrix();
        setWillNotDraw(false);
    }

    private void a(Canvas r7) {
        int r3 = getWidth() / 2;
        int r4 = ((this.f52992g * this.f52989d) / 2) / this.f52990e;
        b(r7, r4, r3, 0);
        b(r7, r4, r3, 1);
        if (Math.abs(this.f52992g) <= (this.f52990e / 2)) goto L6;
        b(r7, r4, r3, 3);
        b(r7, r4, r3, 2);
        return;
    L6:
        b(r7, r4, r3, 2);
        b(r7, r4, r3, 3);
    }

    private void b(int r3, int r4, int r5) {
        float r6 = (-r3) / 2.0f;
        if (r5 != 0) goto L5;
        this.f52986a.translate(0.0f, r6, 0.0f);
        float r7 = -r4;
        this.f52986a.rotateX(r7);
        this.f52986a.translate(0.0f, r6, 0.0f);
        this.f52986a.translate(0.0f, r6, 0.0f);
        this.f52986a.rotateX(r7);
        this.f52986a.translate(0.0f, r6, 0.0f);
        return;
    L5:
        if (r5 != 1) goto L7;
        this.f52986a.translate(0.0f, r6, 0.0f);
        this.f52986a.rotateX(r4);
        this.f52986a.translate(0.0f, r6, 0.0f);
        return;
    L7:
        if (r5 != 2) goto L9;
        this.f52986a.translate(0.0f, r6, 0.0f);
        this.f52986a.rotateX(-r4);
        this.f52986a.translate(0.0f, r6, 0.0f);
        return;
    L9:
        if (r5 == 3) goto L11;
        return;
    L11:
        this.f52986a.rotateX(0.0f);
    }

    public MBRotationView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f52990e = 40;
        this.f52991f = 20;
        this.f52992g = 0;
        this.f52993h = 0;
        this.f52995j = 0;
        this.f52996k = 0.5f;
        this.f52997l = 0.9f;
        this.f52998m = true;
        this.f52999n = false;
        this.f53000o = false;
        this.f53001p = new AnonymousClass1(this);
        a();
    }

    private void a(Canvas r5, int r6, int r7, int r8) {
        r5.save();
        this.f52986a.save();
        this.f52987b.reset();
        float r3 = r6;
        this.f52986a.translate(0.0f, r3, 0.0f);
        this.f52986a.rotateX(this.f52992g);
        this.f52986a.translate(0.0f, r3, 0.0f);
        if (r6 == 0) goto L5;
        if (r6 <= 0) goto L10;
        b(this.f52988c, this.f52990e, r8);
    L12:
        this.f52986a.getMatrix(this.f52987b);
        this.f52986a.restore();
        this.f52987b.preTranslate((-getWidth()) / 2, -r7);
        this.f52987b.postTranslate(getWidth() / 2, r7);
        r5.concat(this.f52987b);
        View r9 = getChildAt(c(r8));
        if (r9 == null) goto L15;
        drawChild(r5, r9, 0);
    L15:
        r5.restore();
        return;
    L10:
        if (r6 >= 0) goto L12;
        b(-this.f52988c, -this.f52990e, r8);
        goto L12
    L5:
        if (this.f53000o == false) goto L7;
        b(this.f52988c, this.f52990e, r8);
        goto L12
    L7:
        b(-this.f52988c, -this.f52990e, r8);
        goto L12
    }

    private void b() {
        if (getChildCount() == 0) goto L10;
        int r3 = this.f52992g - 1;
        this.f52992g = r3;
        this.f52994i = this.f52993h;
        a(r3);
        if (this.f52998m == false) goto L9;
        postDelayed(this.f53001p, 1000 / this.f52991f);
        return;
    L9:
        return;
    }

    public MBRotationView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f52990e = 40;
        this.f52991f = 20;
        this.f52992g = 0;
        this.f52993h = 0;
        this.f52995j = 0;
        this.f52996k = 0.5f;
        this.f52997l = 0.9f;
        this.f52998m = true;
        this.f52999n = false;
        this.f53000o = false;
        this.f53001p = new AnonymousClass1(this);
        a();
    }

    private void b(Canvas r5, int r6, int r7, int r8) {
        r5.save();
        this.f52986a.save();
        this.f52987b.reset();
        float r3 = r6;
        this.f52986a.translate(r3, 0.0f, 0.0f);
        this.f52986a.rotateY(this.f52992g);
        this.f52986a.translate(r3, 0.0f, 0.0f);
        if (r6 == 0) goto L5;
        if (r6 <= 0) goto L10;
        a(this.f52989d, this.f52990e, r8);
    L12:
        this.f52986a.getMatrix(this.f52987b);
        this.f52986a.restore();
        this.f52987b.preTranslate(-r7, (-getHeight()) / 2);
        this.f52987b.postTranslate(r7, getHeight() / 2);
        r5.concat(this.f52987b);
        View r9 = getChildAt(c(r8));
        if (r9 == null) goto L15;
        drawChild(r5, r9, 0);
    L15:
        r5.restore();
        return;
    L10:
        if (r6 >= 0) goto L12;
        a(-this.f52989d, -this.f52990e, r8);
        goto L12
    L5:
        if (this.f53000o == false) goto L7;
        a(this.f52989d, this.f52990e, r8);
        goto L12
    L7:
        a(-this.f52989d, -this.f52990e, r8);
        goto L12
    }

    private void a(int r4) {
        int r3 = this.f52990e;
        int r5 = this.f52994i;
        int r6 = r5 - (r4 / r3);
        this.f52992g = r4 % r3;
        b(r6);
        invalidate();
    }

    private void a(int r4, int r5, int r6) {
        if (r6 != 0) goto L5;
        float r7 = (-r4) / 2;
        this.f52986a.translate(r7, 0.0f, 0.0f);
        float r8 = -r5;
        this.f52986a.rotateY(r8);
        this.f52986a.translate(r7, 0.0f, 0.0f);
        this.f52986a.translate(r7, 0.0f, 0.0f);
        this.f52986a.rotateY(r8);
        this.f52986a.translate(r7, 0.0f, 0.0f);
        return;
    L5:
        if (r6 == 1) goto L14;
        if (r6 != 2) goto L8;
        float r9 = (-r4) / 2;
        this.f52986a.translate(r9, 0.0f, 0.0f);
        this.f52986a.rotateY(-r5);
        this.f52986a.translate(r9, 0.0f, 0.0f);
        return;
    L8:
        if (r6 == 3) goto L10;
        return;
    L10:
        this.f52986a.rotateY(0.0f);
        return;
    L14:
        float r10 = r4 / 2;
        this.f52986a.translate(r10, 0.0f, 0.0f);
        this.f52986a.rotateY(r5);
        this.f52986a.translate(r10, 0.0f, 0.0f);
    }

    private void b(int r3) {
        this.f52993h = r3;
        if (Math.abs(this.f52992g) <= (this.f52990e / 2)) goto L5;
        int r4 = c(2);
    L7:
        if (this.f52995j == r4) goto L10;
        this.f52995j = r4;
        return;
    L10:
        return;
    L5:
        r4 = c(3);
        goto L7
    }
}
