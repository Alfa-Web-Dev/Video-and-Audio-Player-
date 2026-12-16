package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ShapeData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f22955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22956c;

    public ShapeData(PointF r3, boolean r4, List r5) {
        this.f22955b = r3;
        this.f22956c = r4;
        this.f22954a = new ArrayList(r5);
    }

    public List a() {
        return this.f22954a;
    }

    public PointF b() {
        return this.f22955b;
    }

    public void c(ShapeData r11, ShapeData r12, float r13) {
        if (this.f22955b != null) goto L6;
        this.f22955b = new PointF();
    L6:
        if (r11.d() == false) goto L8;
    L11:
        boolean r3 = true;
    L12:
        this.f22956c = r3;
        if (r11.a().size() == r12.a().size()) goto L15;
        Logger.c("Curves must have the same number of control points. Shape 1: " + r11.a().size() + "\tShape 2: " + r12.a().size());
    L15:
        int r4 = Math.min(r11.a().size(), r12.a().size());
        if (this.f22954a.size() >= r4) goto L21;
        int r5 = this.f22954a.size();
    L18:
        if (r5 >= r4) goto L25;
        this.f22954a.add(new CubicCurveData());
        r5 = r5 + 1;
    L25:
        PointF r6 = r11.b();
        PointF r7 = r12.b();
        f(MiscUtils.i(r6.x, r7.x, r13), MiscUtils.i(r6.y, r7.y, r13));
        int r8 = this.f22954a.size() - 1;
    L26:
        if (r8 < 0) goto L28;
        CubicCurveData r9 = (CubicCurveData) r11.a().get(r8);
        CubicCurveData r10 = (CubicCurveData) r12.a().get(r8);
        PointF r14 = r9.a();
        PointF r15 = r9.b();
        PointF r16 = r9.c();
        PointF r17 = r10.a();
        PointF r18 = r10.b();
        PointF r19 = r10.c();
        ((CubicCurveData) this.f22954a.get(r8)).d(MiscUtils.i(r14.x, r17.x, r13), MiscUtils.i(r14.y, r17.y, r13));
        ((CubicCurveData) this.f22954a.get(r8)).e(MiscUtils.i(r15.x, r18.x, r13), MiscUtils.i(r15.y, r18.y, r13));
        ((CubicCurveData) this.f22954a.get(r8)).f(MiscUtils.i(r16.x, r19.x, r13), MiscUtils.i(r16.y, r19.y, r13));
        r8 = r8 - 1;
        goto L26
    L28:
        return;
    L21:
        if (this.f22954a.size() <= r4) goto L25;
        int r20 = this.f22954a.size() - 1;
    L23:
        if (r20 < r4) goto L25;
        List r21 = this.f22954a;
        r21.remove(r21.size() - 1);
        r20 = r20 - 1;
        goto L23
    L8:
        if (r12.d() == true) goto L11;
        r3 = false;
        goto L12
    }

    public boolean d() {
        return this.f22956c;
    }

    public void e(boolean r3) {
        this.f22956c = r3;
    }

    public void f(float r3, float r4) {
        if (this.f22955b != null) goto L5;
        this.f22955b = new PointF();
    L5:
        this.f22955b.set(r3, r4);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f22954a.size() + "closed=" + this.f22956c + '}';
    }

    public ShapeData() {
        this.f22954a = new ArrayList();
    }
}
