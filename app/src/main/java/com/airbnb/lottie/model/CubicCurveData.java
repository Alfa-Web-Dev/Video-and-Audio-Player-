package com.airbnb.lottie.model;

import android.graphics.PointF;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class CubicCurveData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f22790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f22791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointF f22792c;

    public CubicCurveData() {
        this.f22790a = new PointF();
        this.f22791b = new PointF();
        this.f22792c = new PointF();
    }

    public PointF a() {
        return this.f22790a;
    }

    public PointF b() {
        return this.f22791b;
    }

    public PointF c() {
        return this.f22792c;
    }

    public void d(float r3, float r4) {
        this.f22790a.set(r3, r4);
    }

    public void e(float r3, float r4) {
        this.f22791b.set(r3, r4);
    }

    public void f(float r3, float r4) {
        this.f22792c.set(r3, r4);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", new Object[]{Float.valueOf(this.f22792c.x), Float.valueOf(this.f22792c.y), Float.valueOf(this.f22790a.x), Float.valueOf(this.f22790a.y), Float.valueOf(this.f22791b.x), Float.valueOf(this.f22791b.y)});
    }

    public CubicCurveData(PointF r3, PointF r4, PointF r5) {
        this.f22790a = r3;
        this.f22791b = r4;
        this.f22792c = r5;
    }
}
