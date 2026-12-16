package com.mbridge.msdk.dycreator.baseview;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class GradientOrientationUtils {
    public GradientOrientationUtils() {
    }

    public static GradientDrawable.Orientation getOrientation(String r4) {
        GradientDrawable.Orientation r3 = GradientDrawable.Orientation.TOP_BOTTOM;     // Catch: Exception -> L27
        if (TextUtils.equals(r4, r3.name()) == true) goto L26;
        GradientDrawable.Orientation r5 = GradientDrawable.Orientation.BL_TR;     // Catch: Exception -> L27
        if (TextUtils.equals(r4, r5.name()) == false) goto L8;
        return r5;
    L8:
        GradientDrawable.Orientation r6 = GradientDrawable.Orientation.BOTTOM_TOP;     // Catch: Exception -> L27
        if (TextUtils.equals(r4, r6.name()) == false) goto L11;
        return r6;
    L11:
        GradientDrawable.Orientation r7 = GradientDrawable.Orientation.BR_TL;     // Catch: Exception -> L27
        if (TextUtils.equals(r4, r7.name()) == true) goto L25;
        GradientDrawable.Orientation r8 = GradientDrawable.Orientation.LEFT_RIGHT;     // Catch: Exception -> L27
        if (TextUtils.equals(r4, r8.name()) == false) goto L17;
        return r8;
    L17:
        GradientDrawable.Orientation r9 = GradientDrawable.Orientation.RIGHT_LEFT;     // Catch: Exception -> L27
        if (TextUtils.equals(r4, r9.name()) == false) goto L20;
        return r9;
    L20:
        GradientDrawable.Orientation r10 = GradientDrawable.Orientation.TL_BR;     // Catch: Exception -> L27
        if (TextUtils.equals(r4, r10.name()) == false) goto L23;
        return r10;
    L23:
        if (TextUtils.equals(r4, r7.name()) == false) goto L26;
    L25:
        return r7;
    L26:
        return r3;
    L28:
        return GradientDrawable.Orientation.TOP_BOTTOM;
    }
}
