package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1799gF {
    public static String[] A00;

    static {
        A00 = new String[]{"KQh8NaibOqVcWKDbydjGYd", "pO3TcBX", "yyXp7ZOIH", "DZ7VtnADTSXfFGhHMPjaCk657n7zA", "xwMtnxCHl4E9iU9LC7Dzph2elvPb8g8P", "qq45VOMOcMkvrnZFQ72633b93fgE8dY", "69NcQjKwISO2lhHIFA6eV4FOhp8e0rsq", "yTFhdQKldcOmOalqoUoP5M9cNy8jmXl"};
    }

    public static int A00(DisplayMetrics r3) {
        int r4 = r3.widthPixels;
        if (r4 <= 1700) goto L5;
        r4 = 1700;
    L5:
        int width = r4 / 448;
        return width;
    }

    public static void A01(@Nullable Context r3, final View r4, long r5, final View r6) {
        if (r6 == null) goto L4;
        r6.setVisibility(0);
    L4:
        r4.setVisibility(8);
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1809gP(r6, r4), r5);
    }

    public static /* synthetic */ void A02(View r4, View r5) {
        if (r4 == null) goto L6;
        String[] r3 = A00;
        String r6 = r3[2];
        String r7 = r3[3];
        if (r6.length() == r7.length()) goto L9;
        A00[6] = "6gobsTNeM9N9MMs5Xbh6Ea6HZN8gZCgH";
        r4.setVisibility(8);
        goto L6
    L9:
        throw new RuntimeException();
    L6:
        r5.setVisibility(0);
    }
}
