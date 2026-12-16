package com.airbnb.lottie.utils;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class DropShadow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f23236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f23237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f23238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f23240e;

    public DropShadow(float r3, float r4, float r5, int r6) {
        this.f23236a = r3;
        this.f23237b = r4;
        this.f23238c = r5;
        this.f23239d = r6;
        this.f23240e = null;
    }

    public void a(Paint r5) {
        if (Color.alpha(this.f23239d) <= 0) goto L6;
        r5.setShadowLayer(Math.max(this.f23236a, Float.MIN_VALUE), this.f23237b, this.f23238c, this.f23239d);
        return;
    L6:
        r5.clearShadowLayer();
    }

    public void b(OffscreenLayer.ComposeOp r3) {
        if (Color.alpha(this.f23239d) <= 0) goto L6;
        r3.f23294d = this;
        return;
    L6:
        r3.f23294d = null;
    }

    public void c(int r4, Paint r5) {
        int r6 = Utils.l(Color.alpha(this.f23239d), MiscUtils.c(r4, 0, 255));
        if (r6 <= 0) goto L6;
        int r7 = Color.argb(r6, Color.red(this.f23239d), Color.green(this.f23239d), Color.blue(this.f23239d));
        r5.setShadowLayer(Math.max(this.f23236a, Float.MIN_VALUE), this.f23237b, this.f23238c, r7);
        return;
    L6:
        r5.clearShadowLayer();
    }

    public void d(int r3, OffscreenLayer.ComposeOp r4) {
        DropShadow r5 = new DropShadow(this);
        r4.f23294d = r5;
        r5.i(r3);
    }

    public int e() {
        return this.f23239d;
    }

    public float f() {
        return this.f23237b;
    }

    public float g() {
        return this.f23238c;
    }

    public float h() {
        return this.f23236a;
    }

    public void i(int r4) {
        this.f23239d = Color.argb(Math.round((Color.alpha(this.f23239d) * MiscUtils.c(r4, 0, 255)) / 255.0f), Color.red(this.f23239d), Color.green(this.f23239d), Color.blue(this.f23239d));
    }

    public boolean j(DropShadow r3) {
        if (this.f23236a == r3.f23236a) goto L5;
        return false;
    L5:
        if (this.f23237b == r3.f23237b) goto L7;
        return false;
    L7:
        if (this.f23238c == r3.f23238c) goto L9;
        return false;
    L9:
        if (this.f23239d != r3.f23239d) goto L16;
        return true;
    L16:
        return false;
    }

    public void k(Matrix r5) {
        if (this.f23240e != null) goto L5;
        this.f23240e = new float[2];
    L5:
        float[] r3 = this.f23240e;
        r3[0] = this.f23237b;
        r3[1] = this.f23238c;
        r5.mapVectors(r3);
        float[] r4 = this.f23240e;
        this.f23237b = r4[0];
        this.f23238c = r4[1];
        this.f23236a = r5.mapRadius(this.f23236a);
    }

    public DropShadow(DropShadow r3) {
        this.f23236a = 0.0f;
        this.f23237b = 0.0f;
        this.f23238c = 0.0f;
        this.f23239d = 0;
        this.f23236a = r3.f23236a;
        this.f23237b = r3.f23237b;
        this.f23238c = r3.f23238c;
        this.f23239d = r3.f23239d;
        this.f23240e = null;
    }
}
