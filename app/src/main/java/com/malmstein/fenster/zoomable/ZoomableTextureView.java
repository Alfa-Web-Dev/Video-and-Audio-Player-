package com.malmstein.fenster.zoomable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.View;
import com.malmstein.fenster.R;

/* JADX INFO: loaded from: classes5.dex */
public class ZoomableTextureView extends TextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f51342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f51343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f51344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f51345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected MeasureHelper f51346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Matrix f51348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ScaleGestureDetector f51349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f51350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PointF f51351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PointF f51352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f51353l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f51354m;

    private class ZoomOnTouchListeners implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ZoomableTextureView f51355a;

        private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ZoomOnTouchListeners f51356a;

            /* synthetic */ ScaleListener(ZoomOnTouchListeners r3, a r4) {
                this(r3);
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector r3) {
                float r4 = r3.getScaleFactor();
                ZoomableTextureView r5 = this.f51356a.f51355a;
                ZoomableTextureView.p(r5, ZoomableTextureView.k(r5) * r4);
                if (ZoomableTextureView.k(this.f51356a.f51355a) <= ZoomableTextureView.g(this.f51356a.f51355a)) goto L6;
                ZoomableTextureView r6 = this.f51356a.f51355a;
                ZoomableTextureView.p(r6, ZoomableTextureView.g(r6));
            L8:
                float r7 = Math.max(0.1f, Math.min(ZoomableTextureView.k(this.f51356a.f51355a), 4.0f));
                this.f51356a.f51355a.setScaleX(r7);
                this.f51356a.f51355a.setScaleY(r7);
                return true;
            L6:
                if (ZoomableTextureView.k(this.f51356a.f51355a) >= ZoomableTextureView.h(this.f51356a.f51355a)) goto L8;
                ZoomableTextureView r8 = this.f51356a.f51355a;
                ZoomableTextureView.p(r8, ZoomableTextureView.h(r8));
                goto L8
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector r3) {
                ZoomableTextureView.o(this.f51356a.f51355a, 2);
                return true;
            }

            private ScaleListener(ZoomOnTouchListeners r3) {
                this.f51356a = r3;
            }
        }

        public ZoomOnTouchListeners(ZoomableTextureView r5) {
            this.f51355a = r5;
            ZoomableTextureView.m(r5, new float[9]);
            ZoomableTextureView.n(r5, new ScaleGestureDetector(ZoomableTextureView.b(r5), new ScaleListener(this, null)));
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r8, MotionEvent r9) {
            ZoomableTextureView.e(this.f51355a).onTouchEvent(r9);
            ZoomableTextureView.f(this.f51355a).getValues(ZoomableTextureView.d(this.f51355a));
            float r10 = ZoomableTextureView.d(this.f51355a)[2];
            float r3 = ZoomableTextureView.d(this.f51355a)[5];
            PointF r4 = new PointF(r9.getX(), r9.getY());
            int r5 = r9.getActionMasked();
            if (r5 != 0) goto L5;
            ZoomableTextureView.c(this.f51355a).set(r9.getX(), r9.getY());
            ZoomableTextureView.l(this.f51355a).set(ZoomableTextureView.c(this.f51355a));
            ZoomableTextureView.o(this.f51355a, 1);
        L34:
            return true;
        L5:
            if (r5 == 1) goto L32;
            if (r5 == 2) goto L14;
            if (r5 != 5) goto L9;
            ZoomableTextureView.c(this.f51355a).set(r9.getX(), r9.getY());
            ZoomableTextureView.l(this.f51355a).set(ZoomableTextureView.c(this.f51355a));
            ZoomableTextureView.o(this.f51355a, 2);
            goto L34
        L9:
            if (r5 != 6) goto L34;
            ZoomableTextureView.o(this.f51355a, 0);
            goto L34
        L14:
            if (ZoomableTextureView.i(this.f51355a) != 2) goto L16;
        L19:
            float r11 = r4.x - ZoomableTextureView.c(this.f51355a).x;
            float r6 = r3 + (r4.y - ZoomableTextureView.c(this.f51355a).y);
            if (r6 <= 0.0f) goto L23;
        L25:
            float r12 = r10 + r11;
            if (r12 <= 0.0f) goto L29;
        L31:
            ZoomableTextureView.c(this.f51355a).set(r4.x, r4.y);
            goto L34
        L29:
            if (r12 >= (-ZoomableTextureView.j(this.f51355a))) goto L31;
            ZoomableTextureView.j(this.f51355a);
            goto L31
        L23:
            if (r6 >= (-ZoomableTextureView.a(this.f51355a))) goto L25;
            ZoomableTextureView.a(this.f51355a);
            goto L25
        L16:
            if (ZoomableTextureView.i(this.f51355a) != 1) goto L34;
            if (ZoomableTextureView.k(this.f51355a) <= ZoomableTextureView.h(this.f51355a)) goto L34;
        L32:
            ZoomableTextureView.o(this.f51355a, 0);
            goto L34
        }
    }

    public ZoomableTextureView(Context r3) {
        super(r3);
        this.f51343b = 0.3f;
        this.f51344c = 3.98f;
        this.f51345d = 1.0f;
        this.f51347f = 0;
        this.f51348g = new Matrix();
        this.f51351j = new PointF();
        this.f51352k = new PointF();
        this.f51342a = r3;
        q(null);
    }

    static /* bridge */ /* synthetic */ float a(ZoomableTextureView r3) {
        return r3.f51354m;
    }

    static /* bridge */ /* synthetic */ Context b(ZoomableTextureView r3) {
        return r3.f51342a;
    }

    static /* bridge */ /* synthetic */ PointF c(ZoomableTextureView r3) {
        return r3.f51351j;
    }

    static /* bridge */ /* synthetic */ float[] d(ZoomableTextureView r3) {
        return r3.f51350i;
    }

    static /* bridge */ /* synthetic */ ScaleGestureDetector e(ZoomableTextureView r3) {
        return r3.f51349h;
    }

    static /* bridge */ /* synthetic */ Matrix f(ZoomableTextureView r3) {
        return r3.f51348g;
    }

    static /* bridge */ /* synthetic */ float g(ZoomableTextureView r3) {
        return r3.f51344c;
    }

    static /* bridge */ /* synthetic */ float h(ZoomableTextureView r3) {
        return r3.f51343b;
    }

    static /* bridge */ /* synthetic */ int i(ZoomableTextureView r3) {
        return r3.f51347f;
    }

    static /* bridge */ /* synthetic */ float j(ZoomableTextureView r3) {
        return r3.f51353l;
    }

    static /* bridge */ /* synthetic */ float k(ZoomableTextureView r3) {
        return r3.f51345d;
    }

    static /* bridge */ /* synthetic */ PointF l(ZoomableTextureView r3) {
        return r3.f51352k;
    }

    static /* bridge */ /* synthetic */ void m(ZoomableTextureView r3, float[] r4) {
        r3.f51350i = r4;
    }

    static /* bridge */ /* synthetic */ void n(ZoomableTextureView r3, ScaleGestureDetector r4) {
        r3.f51349h = r4;
    }

    static /* bridge */ /* synthetic */ void o(ZoomableTextureView r3, int r4) {
        r3.f51347f = r4;
    }

    static /* bridge */ /* synthetic */ void p(ZoomableTextureView r3, float r4) {
        r3.f51345d = r4;
    }

    private void q(AttributeSet r4) {
        this.f51346e = new MeasureHelper(this);
        TypedArray r5 = this.f51342a.getTheme().obtainStyledAttributes(r4, R.styleable.ZoomableTextureView, 0, 0);
        this.f51343b = r5.getFloat(R.styleable.ZoomableTextureView_minScale, this.f51343b);     // Catch: Throwable -> L6
        this.f51344c = r5.getFloat(R.styleable.ZoomableTextureView_maxScale, this.f51344c);     // Catch: Throwable -> L6
        r5.recycle();
        setOnTouchListener(new ZoomOnTouchListeners(this));
        return;
    L6:
        th = move-exception;
        r5.recycle();
        throw th;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof Bundle) == false) goto L5;
        Bundle r4 = (Bundle) r3;
        this.f51343b = r4.getInt("minScale");
        this.f51343b = r4.getInt("maxScale");
        r3 = r4.getParcelable("superState");
    L5:
        super.onRestoreInstanceState(r3);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle r3 = new Bundle();
        r3.putParcelable("superState", super.onSaveInstanceState());
        r3.putFloat("minScale", this.f51343b);
        r3.putFloat("maxScale", this.f51344c);
        return r3;
    }

    public void setAspectRatio(int r3) {
        MeasureHelper r4 = this.f51346e;
        if (r4 == null) goto L5;
        r4.d(r3);
    L5:
        requestLayout();
    }

    public void setMaxScale(float r3) {
        if (r3 < 1.0f) goto L9;
        if (r3 < this.f51343b) goto L9;
        this.f51343b = r3;
        return;
    L9:
        throw new RuntimeException("maxScale can't be lower than 1 or minScale(" + this.f51343b + ")");
    }

    public void setMinScale(float r3) {
        if (r3 < 1.0f) goto L9;
        if (r3 > this.f51344c) goto L9;
        this.f51343b = r3;
        return;
    L9:
        throw new RuntimeException("minScale can't be lower than 1 or larger than maxScale(" + this.f51344c + ")");
    }
}
