package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Xfermode f53027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f53034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f53035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f53036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f53037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float[] f53038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RectF f53039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RectF f53040n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f53041o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f53042p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f53043q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f53044r;

    public MBridgeImageView(Context r3) {
        this(r3, null);
    }

    private void a(Canvas r7) {
        a(r7, this.f53035i, this.f53036j, this.f53040n, this.f53037k);
    }

    private void b() {
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (this.f53037k != null) goto L5;
        return;
    L5:
        if (this.f53038l == null) goto L31;
        int r3 = 0;
    L7:
        int r4 = 2;
        if (r3 >= 2) goto L12;
        float[] r5 = this.f53037k;     // Catch: Exception -> L10
        float r6 = this.f53031e;     // Catch: Exception -> L10
        r5[r3] = r6;     // Catch: Exception -> L10
        this.f53038l[r3] = r6 - (this.f53035i / 2.0f);     // Catch: Exception -> L10
        r3 = r3 + 1;     // Catch: Exception -> L10
    L12:
        int r7 = 4;
        if (r4 >= 4) goto L15;
        float[] r8 = this.f53037k;     // Catch: Exception -> L10
        float r9 = this.f53032f;     // Catch: Exception -> L10
        r8[r4] = r9;     // Catch: Exception -> L10
        this.f53038l[r4] = r9 - (this.f53035i / 2.0f);     // Catch: Exception -> L10
        r4 = r4 + 1;     // Catch: Exception -> L10
    L15:
        int r10 = 6;
        if (r7 >= 6) goto L19;
        float[] r11 = this.f53037k;     // Catch: Exception -> L10
        float r12 = this.f53033g;     // Catch: Exception -> L10
        r11[r7] = r12;     // Catch: Exception -> L10
        this.f53038l[r7] = r12 - (this.f53035i / 2.0f);     // Catch: Exception -> L10
        r7 = r7 + 1;     // Catch: Exception -> L10
    L19:
        if (r10 >= 8) goto L32;
        float[] r13 = this.f53037k;     // Catch: Exception -> L10
        float r14 = this.f53034h;     // Catch: Exception -> L10
        r13[r10] = r14;     // Catch: Exception -> L10
        this.f53038l[r10] = r14 - (this.f53035i / 2.0f);     // Catch: Exception -> L10
        r10 = r10 + 1;
        goto L19
    L32:
        return;
    }

    private void c() {
        RectF r3 = this.f53040n;
        if (r3 == null) goto L6;
        float r4 = this.f53035i / 2.0f;
        r3.set(r4, r4, this.f53028b - r4, this.f53029c - r4);
        return;
    }

    private void d() {
        RectF r3 = this.f53039m;
        if (r3 == null) goto L6;
        r3.set(0.0f, 0.0f, this.f53028b, this.f53029c);
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r7) {
        if (r7 == null) goto L24;
        r7.saveLayer(this.f53039m, null, 31);     // Catch: Exception -> L7
        int r3 = this.f53028b;     // Catch: Exception -> L7
        int r4 = this.f53035i * 2;     // Catch: Exception -> L7
        float r5 = (r3 - r4) * 1.0f;     // Catch: Exception -> L7
        float r6 = r3;
        int r8 = this.f53029c;     // Catch: Exception -> L7
        float r9 = r8;
        r7.scale(r5 / r6, ((r8 - r4) * 1.0f) / r9, r6 / 2.0f, r9 / 2.0f);     // Catch: Exception -> L7
        super.onDraw(r7);     // Catch: Exception -> L7
        Paint r10 = this.f53044r;     // Catch: Exception -> L7
        if (r10 == null) goto L9;
        r10.reset();     // Catch: Exception -> L7
        this.f53044r.setAntiAlias(true);     // Catch: Exception -> L7
        this.f53044r.setStyle(Paint.Style.FILL);     // Catch: Exception -> L7
        this.f53044r.setXfermode(this.f53027a);     // Catch: Exception -> L7
    L9:
        Path r11 = this.f53043q;     // Catch: Exception -> L7
        if (r11 == null) goto L12;
        r11.reset();     // Catch: Exception -> L7
        this.f53043q.addRoundRect(this.f53039m, this.f53038l, Path.Direction.CCW);     // Catch: Exception -> L7
    L12:
        r7.drawPath(this.f53043q, this.f53044r);     // Catch: Exception -> L7
        Paint r12 = this.f53044r;     // Catch: Exception -> L7
        if (r12 == null) goto L15;
        r12.setXfermode(null);     // Catch: Exception -> L7
    L15:
        r7.restore();     // Catch: Exception -> L7
        if (this.f53041o == false) goto L23;
        a(r7);     // Catch: Exception -> L7
        return;
    L23:
        return;
    L7:
        e = move-exception;
        q0.a("MBridgeImageView", e.getMessage());
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.f53028b = r3;
        this.f53029c = r4;
        if (this.f53042p == false) goto L5;
        b();
    L6:
        c();
        d();
        return;
    L5:
        a();
        goto L6
    }

    public void setBorder(int r3, int r4, int r5) {
        this.f53041o = true;
        this.f53035i = r4;
        this.f53036j = r5;
        this.f53030d = r3;
    }

    public void setCornerRadius(int r3) {
        this.f53030d = r3;
    }

    public void setCustomBorder(int r3, int r4, int r5, int r6, int r7, int r8) {
        this.f53041o = true;
        this.f53042p = true;
        this.f53035i = r7;
        this.f53036j = r8;
        this.f53031e = r3;
        this.f53033g = r5;
        this.f53032f = r4;
        this.f53034h = r6;
    }

    public MBridgeImageView(Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    private void a(Canvas r3, int r4, int r5, RectF r6, float[] r7) {
        a(r4, r5);     // Catch: Exception -> L5
        Path r8 = this.f53043q;     // Catch: Exception -> L5
        if (r8 == null) goto L7;
        r8.addRoundRect(r6, r7, Path.Direction.CCW);     // Catch: Exception -> L5
    L7:
        if (r3 == null) goto L14;
        r3.drawPath(this.f53043q, this.f53044r);     // Catch: Exception -> L5
        return;
    L14:
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public MBridgeImageView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f53043q = new Path();
        this.f53044r = new Paint();
        this.f53037k = new float[8];
        this.f53038l = new float[8];
        this.f53040n = new RectF();
        this.f53039m = new RectF();
        this.f53027a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    private void a(int r3, int r4) {
        Path r5 = this.f53043q;
        if (r5 == null) goto L5;
        r5.reset();
    L5:
        Paint r6 = this.f53044r;
        if (r6 == null) goto L9;
        r6.setStrokeWidth(r3);
        this.f53044r.setColor(r4);
        this.f53044r.setStyle(Paint.Style.STROKE);
        return;
    }

    private void a() {
        if (this.f53037k != null) goto L5;
        return;
    L5:
        if (this.f53038l == null) goto L18;
        int r3 = 0;
    L14:
        float[] r4 = this.f53037k;     // Catch: Exception -> L11
        if (r3 >= r4.length) goto L19;
        float r5 = this.f53030d;     // Catch: Exception -> L11
        r4[r3] = r5;     // Catch: Exception -> L11
        this.f53038l[r3] = r5 - (this.f53035i / 2.0f);     // Catch: Exception -> L11
        r3 = r3 + 1;
        goto L14
    L19:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
