package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.animation.content.KeyPathElementContent;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MiscUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final PointF f23264a = null;

    static {
        f23264a = new PointF();
    }

    public static PointF a(PointF r3, PointF r4) {
        return new PointF(r3.x + r4.x, r3.y + r4.y);
    }

    public static float b(float r3, float r4, float r5) {
        return Math.max(r4, Math.min(r5, r3));
    }

    public static int c(int r3, int r4, int r5) {
        return Math.max(r4, Math.min(r5, r3));
    }

    public static boolean d(float r3, float r4, float r5) {
        if (r3 >= r4) goto L5;
        return false;
    L5:
        if (r3 > r5) goto L10;
        return true;
    L10:
        return false;
    }

    private static int e(int r3, int r4) {
        int r5 = r3 / r4;
        if ((r3 ^ r4) < 0) goto L5;
        boolean r6 = true;
    L6:
        int r7 = r3 % r4;
        if (r6 == true) goto L11;
        if (r7 != 0) goto L10;
        return r5;
    L10:
        return r5 - 1;
    L11:
        return r5;
    L5:
        r6 = false;
        goto L6
    }

    static int f(float r3, float r4) {
        return g((int) r3, (int) r4);
    }

    private static int g(int r3, int r4) {
        return r3 - (r4 * e(r3, r4));
    }

    public static void h(ShapeData r12, Path r13) {
        r13.reset();
        PointF r3 = r12.b();
        r13.moveTo(r3.x, r3.y);
        f23264a.set(r3.x, r3.y);
        int r4 = 0;
    L4:
        if (r4 >= r12.a().size()) goto L12;
        CubicCurveData r5 = (CubicCurveData) r12.a().get(r4);
        PointF r6 = r5.a();
        PointF r7 = r5.b();
        PointF r8 = r5.c();
        PointF r9 = f23264a;
        if (r6.equals(r9) == true) goto L8;
    L10:
        Path r10 = r13;
        r10.cubicTo(r6.x, r6.y, r7.x, r7.y, r8.x, r8.y);
    L11:
        r9.set(r8.x, r8.y);
        r4 = r4 + 1;
        r13 = r10;
        goto L4
    L8:
        if (r7.equals(r8) == false) goto L10;
        r13.lineTo(r8.x, r8.y);
        r10 = r13;
        goto L11
    L12:
        Path r11 = r13;
        if (r12.d() == false) goto L19;
        r11.close();
        return;
    }

    public static float i(float r3, float r4, float r5) {
        return r3 + (r5 * (r4 - r3));
    }

    public static int j(int r3, int r4, float r5) {
        return (int) (r3 + (r5 * (r4 - r3)));
    }

    public static void k(KeyPath r3, int r4, List r5, KeyPath r6, KeyPathElementContent r7) {
        if (r3.c(r7.getName(), r4) == false) goto L6;
        r5.add(r6.a(r7.getName()).i(r7));
        return;
    }
}
