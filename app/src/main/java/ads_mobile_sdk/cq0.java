package ads_mobile_sdk;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class cq0 {
    public static int a(Context r3, int r4) {
        Intrinsics.h(r3, "<this>");
        return (int) Math.ceil(TypedValue.applyDimension(1, r4, c(r3)));
    }

    public static Rect b(Context r7, Rect r8) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, "rect");
        int r3 = r8.left;
        Intrinsics.h(r7, "<this>");
        int r4 = MathKt.d(r3 / c(r7).density);
        int r5 = r8.top;
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r7, "<this>");
        DisplayMetrics r6 = r7.getResources().getDisplayMetrics();
        Intrinsics.g(r6, "getDisplayMetrics(...)");
        int r9 = MathKt.d(r5 / r6.density);
        int r10 = r8.right;
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r7, "<this>");
        DisplayMetrics r11 = r7.getResources().getDisplayMetrics();
        Intrinsics.g(r11, "getDisplayMetrics(...)");
        int r12 = MathKt.d(r10 / r11.density);
        int r13 = r8.bottom;
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r7, "<this>");
        DisplayMetrics r14 = r7.getResources().getDisplayMetrics();
        Intrinsics.g(r14, "getDisplayMetrics(...)");
        return new Rect(r4, r9, r12, MathKt.d(r13 / r14.density));
    }

    public static DisplayMetrics c(Context r3) {
        Intrinsics.h(r3, "<this>");
        DisplayMetrics r4 = r3.getResources().getDisplayMetrics();
        Intrinsics.g(r4, "getDisplayMetrics(...)");
        return r4;
    }

    public static Pair d(Activity r6) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        Window r3 = r6.getWindow();
        if (r3 == null) goto L5;
        View r4 = r3.findViewById(R.id.content);
    L6:
        if (r4 == null) goto L8;
        Pair r5 = new Pair(Integer.valueOf(r4.getTop()), Integer.valueOf(r4.getBottom()));
    L9:
        int r7 = ((Number) r5.d()).intValue();
        int r8 = ((Number) r5.g()).intValue();
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        DisplayMetrics r9 = r6.getResources().getDisplayMetrics();
        Intrinsics.g(r9, "getDisplayMetrics(...)");
        Integer r10 = Integer.valueOf(MathKt.d(r7 / r9.density));
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        DisplayMetrics r11 = r6.getResources().getDisplayMetrics();
        Intrinsics.g(r11, "getDisplayMetrics(...)");
        return new Pair(r10, Integer.valueOf(MathKt.d(r8 / r11.density)));
    L8:
        r5 = new Pair(0, 0);
        goto L9
    L5:
        r4 = null;
        goto L6
    }

    public static int e(Context r3, int r4) {
        Intrinsics.h(r3, "<this>");
        return MathKt.d(r4 / c(r3).density);
    }

    public static Pair f(Activity r6) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        Window r3 = r6.getWindow();
        if (r3 == null) goto L5;
        View r4 = r3.findViewById(R.id.content);
    L6:
        if (r4 == null) goto L8;
        Pair r5 = new Pair(Integer.valueOf(r4.getWidth()), Integer.valueOf(r4.getHeight()));
    L9:
        int r7 = ((Number) r5.d()).intValue();
        int r8 = ((Number) r5.g()).intValue();
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        DisplayMetrics r9 = r6.getResources().getDisplayMetrics();
        Intrinsics.g(r9, "getDisplayMetrics(...)");
        Integer r10 = Integer.valueOf(MathKt.d(r7 / r9.density));
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r6, "<this>");
        DisplayMetrics r11 = r6.getResources().getDisplayMetrics();
        Intrinsics.g(r11, "getDisplayMetrics(...)");
        return new Pair(r10, Integer.valueOf(MathKt.d(r8 / r11.density)));
    L8:
        r5 = new Pair(0, 0);
        goto L9
    L5:
        r4 = null;
        goto L6
    }
}
