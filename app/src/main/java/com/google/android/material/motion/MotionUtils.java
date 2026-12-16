package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.core.graphics.PathParser;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes4.dex */
public class MotionUtils {
    private static final String EASING_TYPE_CUBIC_BEZIER = "cubic-bezier";
    private static final String EASING_TYPE_FORMAT_END = ")";
    private static final String EASING_TYPE_FORMAT_START = "(";
    private static final String EASING_TYPE_PATH = "path";

    private MotionUtils() {
    }

    private static float getLegacyControlPoint(String[] r3, int r4) {
        float r5 = Float.parseFloat(r3[r4]);
        if (r5 < 0.0f) goto L8;
        if (r5 > 1.0f) goto L8;
        return r5;
    L8:
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + r5);
    }

    private static String getLegacyEasingContent(String r3, String r4) {
        return r3.substring(r4.length() + 1, r3.length() - 1);
    }

    private static TimeInterpolator getLegacyThemeInterpolator(String r4) {
        if (isLegacyEasingType(r4, EASING_TYPE_CUBIC_BEZIER) == false) goto L11;
        String[] r5 = getLegacyEasingContent(r4, EASING_TYPE_CUBIC_BEZIER).split(",");
        if (r5.length != 4) goto L9;
        return PathInterpolatorCompat.create(getLegacyControlPoint(r5, 0), getLegacyControlPoint(r5, 1), getLegacyControlPoint(r5, 2), getLegacyControlPoint(r5, 3));
    L9:
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + r5.length);
    L11:
        if (isLegacyEasingType(r4, "path") == false) goto L15;
        return PathInterpolatorCompat.create(PathParser.createPathFromPathData(getLegacyEasingContent(r4, "path")));
    L15:
        throw new IllegalArgumentException("Invalid motion easing type: " + r4);
    }

    private static boolean isLegacyEasingAttribute(String r3) {
        if (isLegacyEasingType(r3, EASING_TYPE_CUBIC_BEZIER) == false) goto L5;
        return true;
    L5:
        if (isLegacyEasingType(r3, "path") == true) goto L11;
        return false;
    L11:
        return true;
    }

    private static boolean isLegacyEasingType(String r3, String r4) {
        if (r3.startsWith(r4 + EASING_TYPE_FORMAT_START) == true) goto L5;
        return false;
    L5:
        if (r3.endsWith(EASING_TYPE_FORMAT_END) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static int resolveThemeDuration(@NonNull Context r3, @AttrRes int r4, int r5) {
        return MaterialAttributes.resolveInteger(r3, r4, r5);
    }

    @NonNull
    public static TimeInterpolator resolveThemeInterpolator(@NonNull Context r3, @AttrRes int r4, @NonNull TimeInterpolator r5) {
        TypedValue r6 = new TypedValue();
        if (r3.getTheme().resolveAttribute(r4, r6, true) == true) goto L6;
        return r5;
    L6:
        if (r6.type != 3) goto L14;
        String r7 = String.valueOf(r6.string);
        if (isLegacyEasingAttribute(r7) == false) goto L12;
        return getLegacyThemeInterpolator(r7);
    L12:
        return AnimationUtils.loadInterpolator(r3, r6.resourceId);
    L14:
        throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
    }
}
