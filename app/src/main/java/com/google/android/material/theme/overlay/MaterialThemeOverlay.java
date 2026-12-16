package com.google.android.material.theme.overlay;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialThemeOverlay {
    private static final int[] ANDROID_THEME_OVERLAY_ATTRS = null;
    private static final int[] MATERIAL_THEME_OVERLAY_ATTR = null;

    static {
        ANDROID_THEME_OVERLAY_ATTRS = new int[]{R.attr.theme, com.google.android.material.R.attr.theme};
        MATERIAL_THEME_OVERLAY_ATTR = new int[]{com.google.android.material.R.attr.materialThemeOverlay};
    }

    private MaterialThemeOverlay() {
    }

    @StyleRes
    private static int obtainAndroidThemeOverlayId(@NonNull Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, ANDROID_THEME_OVERLAY_ATTRS);
        int r6 = r5.getResourceId(0, 0);
        int r7 = r5.getResourceId(1, 0);
        r5.recycle();
        if (r6 == 0) goto L5;
        return r6;
    L5:
        return r7;
    }

    @StyleRes
    private static int obtainMaterialThemeOverlayId(@NonNull Context r3, @Nullable AttributeSet r4, @AttrRes int r5, @StyleRes int r6) {
        TypedArray r7 = r3.obtainStyledAttributes(r4, MATERIAL_THEME_OVERLAY_ATTR, r5, r6);
        int r8 = r7.getResourceId(0, 0);
        r7.recycle();
        return r8;
    }

    @NonNull
    public static Context wrap(@NonNull Context r3, @Nullable AttributeSet r4, @AttrRes int r5, @StyleRes int r6) {
        int r7 = obtainMaterialThemeOverlayId(r3, r4, r5, r6);
        if ((r3 instanceof ContextThemeWrapper) == true) goto L5;
    L7:
        boolean r8 = false;
    L8:
        if (r7 == 0) goto L15;
        if (r8 == true) goto L15;
        ContextThemeWrapper r9 = new ContextThemeWrapper(r3, r7);
        int r10 = obtainAndroidThemeOverlayId(r3, r4);
        if (r10 == 0) goto L14;
        r9.getTheme().applyStyle(r10, true);
    L14:
        return r9;
    L15:
        return r3;
    L5:
        if (((ContextThemeWrapper) r3).getThemeResId() != r7) goto L7;
        r8 = true;
        goto L8
    }
}
