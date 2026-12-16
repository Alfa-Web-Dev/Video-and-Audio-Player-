package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class ProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f54282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f54283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f54284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f54285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f54286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f54287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f54288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f54289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f54290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f54291j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54292k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f54293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f54294m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f54295n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f54296o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f54297p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Rect f54298q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f54299r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f54300s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f54301t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f54302u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f54303v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f54304w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f54305x;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ProgressBar f54306a;

        a(ProgressBar r3) {
            this.f54306a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f54306a.invalidate();
        }
    }

    public ProgressBar(Context r3) {
        super(r3);
        this.f54282a = new a(this);
        this.f54288g = 25;
        this.f54289h = new Handler(Looper.getMainLooper());
        this.f54292k = false;
        this.f54295n = 0.95f;
        this.f54296o = false;
        this.f54298q = new Rect();
        a(r3);
    }

    private void a(Context r3) {
        setWillNotDraw(false);
    }

    private float getVelocity() {
        if (this.f54301t == true) goto L23;
        if (this.f54305x < 2000) goto L7;
    L21:
        return 0.05f;
    L7:
        if (this.f54303v != 1) goto L13;
        if (this.f54293l == false) goto L11;
        return 1.0f;
    L11:
        return 0.4f;
    L13:
        if (this.f54302u != 1) goto L19;
        if (this.f54293l == false) goto L17;
        return 0.4f;
    L17:
        return 0.2f;
    L19:
        if (this.f54293l == false) goto L21;
        return 0.2f;
    L23:
        if (this.f54293l == false) goto L25;
        return 1.0f;
    L25:
        return 0.4f;
    }

    @Override // android.view.View
    public void draw(Canvas r7) {
        if (this.f54292k == true) goto L5;
        this.f54292k = true;
    L5:
        long r3 = System.currentTimeMillis();
        if (this.f54296o == false) goto L8;
        long r4 = 0;
    L9:
        this.f54285d = Math.abs(r4 / 1000.0f);
        this.f54294m = r3;
        this.f54305x += r4;
        float r5 = getVelocity();
        this.f54284c = r5;
        float r6 = this.f54283b + (r5 * this.f54285d);
        this.f54283b = r6;
        if (this.f54301t == true) goto L14;
        float r8 = this.f54295n;
        if (r6 <= r8) goto L14;
        this.f54283b = r8;
    L14:
        this.f54298q.right = (int) (this.f54283b * this.f54300s);
        this.f54289h.removeCallbacksAndMessages(null);
        this.f54289h.postDelayed(this.f54282a, this.f54288g);
        super.draw(r7);
        a(r7, this.f54285d);
        return;
    L8:
        r4 = r3 - this.f54294m;
        goto L9
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean r3) {
        return null;
    }

    public float getProgress() {
        return this.f54283b;
    }

    public void initResource(boolean r6) {
        if (r6 == false) goto L4;
    L12:
        Drawable r7 = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_highlight", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        this.f54290i = r7;
        if (r7 == null) goto L15;
        r7.setBounds(0, 0, r7.getIntrinsicWidth(), this.f54290i.getIntrinsicHeight());
    L15:
        Drawable r8 = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_head", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        this.f54297p = r8;
        if (r8 == null) goto L18;
        r8.setBounds(0, 0, r8.getIntrinsicWidth(), this.f54297p.getIntrinsicHeight());
    L18:
        this.f54299r = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_tail", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        this.f54286e = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_end_animation", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        return;
    L4:
        if (this.f54290i == null) goto L6;
        return;
    L6:
        if (this.f54297p == null) goto L8;
        return;
    L8:
        if (this.f54299r == null) goto L10;
        return;
    L10:
        if (this.f54286e == null) goto L12;
    }

    @Override // android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.f54300s = getMeasuredWidth();
    }

    public void onThemeChange() {
        if (this.f54292k == false) goto L6;
        initResource(true);
        return;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r6) {
        super.onWindowFocusChanged(r6);
        Drawable r7 = this.f54290i;
        if (r7 == null) goto L5;
        r7.setBounds(0, 0, (int) (((double) r7.getIntrinsicWidth()) * 1.5d), getHeight());
    L5:
        Drawable r8 = this.f54297p;
        if (r8 == null) goto L9;
        r8.setBounds(0, 0, getWidth(), getHeight());
        return;
    }

    public void setPaused(boolean r3) {
        this.f54296o = r3;
        if (r3 == true) goto L6;
        this.f54294m = System.currentTimeMillis();
        return;
    }

    public void setProgress(float r3, boolean r4) {
        if (r4 == true) goto L4;
        return;
    L4:
        if (r3 < 1.0f) goto L8;
        startEndAnimation();
        return;
    }

    public void setProgressBarListener(c r3) {
    }

    public void setProgressState(int r5) {
        if (r5 != 5) goto L5;
        this.f54302u = 1;
        this.f54303v = 0;
        this.f54304w = 0;
        this.f54305x = 0;
        return;
    L5:
        if (r5 != 6) goto L7;
        this.f54303v = 1;
        if (this.f54304w != 1) goto L20;
        startEndAnimation();
    L20:
        this.f54305x = 0;
        return;
    L7:
        if (r5 != 7) goto L9;
        startEndAnimation();
        return;
    L9:
        if (r5 != 8) goto L25;
        this.f54304w = 1;
        if (this.f54303v != 1) goto L24;
        startEndAnimation();
        return;
    L24:
        return;
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
    }

    public void setVisible(boolean r3) {
        if (r3 == false) goto L18;
        this.f54293l = true;
        this.f54294m = System.currentTimeMillis();
        this.f54285d = 0.0f;
        this.f54305x = 0;
        this.f54301t = false;
        this.f54287f = 0.0f;
        this.f54283b = 0.0f;
        this.f54300s = getMeasuredWidth();
        this.f54296o = false;
        this.f54302u = 0;
        this.f54303v = 0;
        this.f54304w = 0;
        Drawable r4 = this.f54290i;
        if (r4 == null) goto L6;
        this.f54291j = -r4.getIntrinsicWidth();
    L7:
        Drawable r5 = this.f54299r;
        if (r5 == null) goto L10;
        r5.setAlpha(255);
    L10:
        Drawable r6 = this.f54286e;
        if (r6 == null) goto L13;
        r6.setAlpha(255);
    L13:
        Drawable r7 = this.f54297p;
        if (r7 == null) goto L16;
        r7.setAlpha(255);
    L16:
        setVisibility(0);
        invalidate();
        return;
    L6:
        this.f54291j = 0;
        goto L7
    L18:
        setVisibility(4);
    }

    public void startEndAnimation() {
        if (this.f54301t == true) goto L6;
        this.f54301t = true;
        this.f54287f = 0.0f;
        return;
    }

    private void a(Canvas r7, float r8) {
        if (this.f54301t == false) goto L21;
        float r3 = this.f54287f;
        float r4 = this.f54300s * 0.5f;
        int r5 = (int) ((1.0f - (r3 / r4)) * 255.0f);
        if (r5 >= 0) goto L8;
        r5 = 0;
    L8:
        if (r3 <= r4) goto L10;
        setVisible(false);
    L10:
        Drawable r6 = this.f54299r;
        if (r6 == null) goto L13;
        r6.setAlpha(r5);
    L13:
        Drawable r9 = this.f54286e;
        if (r9 == null) goto L16;
        r9.setAlpha(r5);
    L16:
        Drawable r10 = this.f54297p;
        if (r10 == null) goto L19;
        r10.setAlpha(r5);
    L19:
        r7.save();
        r7.translate(this.f54287f, 0.0f);
    L21:
        if (this.f54299r == null) goto L26;
        if (this.f54297p == null) goto L26;
        int r11 = (int) (this.f54298q.width() - (this.f54297p.getIntrinsicWidth() * 0.05f));
        Drawable r12 = this.f54299r;
        r12.setBounds(0, 0, r11, r12.getIntrinsicHeight());
        this.f54299r.draw(r7);
    L26:
        if (this.f54301t == false) goto L33;
        Drawable r13 = this.f54286e;
        if (r13 == null) goto L33;
        if (this.f54297p == null) goto L33;
        int r14 = r13.getIntrinsicWidth();
        Drawable r15 = this.f54286e;
        r15.setBounds(0, 0, r14, r15.getIntrinsicHeight());
        r7.save();
        r7.translate(-r14, 0.0f);
        this.f54286e.draw(r7);
        r7.restore();
    L33:
        if (this.f54297p == null) goto L36;
        r7.save();
        r7.translate(this.f54298q.width() - getWidth(), 0.0f);
        this.f54297p.draw(r7);
        r7.restore();
    L36:
        if (this.f54301t == true) goto L46;
        if (Math.abs(this.f54283b - this.f54295n) >= 1.0E-5f) goto L46;
        Drawable r16 = this.f54290i;
        if (r16 == null) goto L46;
        int r17 = (int) (this.f54291j + ((r8 * 0.2f) * this.f54300s));
        this.f54291j = r17;
        if ((r17 + r16.getIntrinsicWidth()) < this.f54298q.width()) goto L44;
        this.f54291j = -this.f54290i.getIntrinsicWidth();
    L44:
        r7.save();
        r7.translate(this.f54291j, 0.0f);
        this.f54290i.draw(r7);
        r7.restore();
    L46:
        if (this.f54301t == false) goto L49;
        r7.restore();
        return;
    }

    public ProgressBar(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f54282a = new a(this);
        this.f54288g = 25;
        this.f54289h = new Handler(Looper.getMainLooper());
        this.f54292k = false;
        this.f54295n = 0.95f;
        this.f54296o = false;
        this.f54298q = new Rect();
        a(r3);
    }
}
