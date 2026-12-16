package com.mbridge.msdk.video.dynview.util.drawable;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.mbridge.msdk.foundation.tools.v0;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static void a(View r3, int r4, int r5, String r6, String r7) {
        if (r3 == null) goto L5;
        GradientDrawable r8 = new GradientDrawable();
        r8.setColor(Color.parseColor(r7));
        r8.setCornerRadius(v0.a(r3.getContext(), r5));
        r8.setStroke(v0.a(r3.getContext(), r4), Color.parseColor(r6));
        r3.setBackground(r8);
        return;
    }

    public static void a(View r3, float r4, float r5, String r6, String[] r7, GradientDrawable.Orientation r8) {
        if (r3 == null) goto L11;
        if (r7 == null) goto L12;
        int[] r9 = new int[r7.length];
        int r10 = 0;
    L6:
        if (r10 >= r7.length) goto L8;
        r9[r10] = Color.parseColor(r7[r10]);
        r10 = r10 + 1;
        goto L6
    L8:
        GradientDrawable r11 = new GradientDrawable(r8, r9);
        r11.setCornerRadius(v0.a(r3.getContext(), r5));
        r11.setStroke(v0.a(r3.getContext(), r4), Color.parseColor(r6));
        r3.setBackground(r11);
        return;
    L12:
        return;
    }
}
