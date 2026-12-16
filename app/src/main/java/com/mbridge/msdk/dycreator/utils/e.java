package com.mbridge.msdk.dycreator.utils;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    public static int a(Context r3, float r4) {
        return (int) ((r4 * a(r3).density) + 0.5f);
    }

    public static int b(Context r3, int r4) {
        return (int) TypedValue.applyDimension(2, r4, r3.getResources().getDisplayMetrics());
    }

    public static int c(Context r3, float r4) {
        return (int) TypedValue.applyDimension(5, r4, r3.getResources().getDisplayMetrics());
    }

    public static int d(Context r3, float r4) {
        return (int) TypedValue.applyDimension(3, r4, r3.getResources().getDisplayMetrics());
    }

    public static int e(Context r3, float r4) {
        return (int) ((r4 / a(r3).density) + 0.5f);
    }

    public static DisplayMetrics a(Context r3) {
        Display r4 = ((WindowManager) r3.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r5 = new DisplayMetrics();
        r4.getMetrics(r5);
        return r5;
    }

    public static int b(Context r3, float r4) {
        return (int) TypedValue.applyDimension(4, r4, r3.getResources().getDisplayMetrics());
    }

    public static int a(Context r3, int r4) {
        return (int) TypedValue.applyDimension(1, r4, r3.getResources().getDisplayMetrics());
    }
}
