package me.zhanghai.android.materialprogressbar.internal;

import android.content.Context;
import android.content.res.TypedArray;

/* JADX INFO: loaded from: classes7.dex */
public class ThemeUtils {
    private ThemeUtils() {
    }

    public static int getColorFromAttrRes(int r3, int r4, Context r5) {
        TypedArray r6 = r5.obtainStyledAttributes(new int[]{r3});
        int r7 = r6.getColor(0, r4);     // Catch: Throwable -> L6
        r6.recycle();
        return r7;
    L6:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    public static float getFloatFromAttrRes(int r3, float r4, Context r5) {
        TypedArray r6 = r5.obtainStyledAttributes(new int[]{r3});
        float r7 = r6.getFloat(0, r4);     // Catch: Throwable -> L6
        r6.recycle();
        return r7;
    L6:
        th = move-exception;
        r6.recycle();
        throw th;
    }
}
