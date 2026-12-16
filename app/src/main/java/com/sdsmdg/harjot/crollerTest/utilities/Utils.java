package com.sdsmdg.harjot.crollerTest.utilities;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class Utils {
    public static float a(float r3, Context r4) {
        return r3 * (r4.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static float b(float r3, float r4, float r5, float r6) {
        float r7 = r3 - r5;
        float r8 = r4 - r6;
        return (float) Math.sqrt((r7 * r7) + (r8 * r8));
    }
}
