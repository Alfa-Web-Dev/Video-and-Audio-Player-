package com.google.android.material.resources;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.math.MathUtils;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class TypefaceUtils {
    private TypefaceUtils() {
    }

    @Nullable
    public static Typeface maybeCopyWithFontWeightAdjustment(@NonNull Context r3, @NonNull Typeface r4) {
        return maybeCopyWithFontWeightAdjustment(r3.getResources().getConfiguration(), r4);
    }

    @Nullable
    public static Typeface maybeCopyWithFontWeightAdjustment(@NonNull Configuration r3, @NonNull Typeface r4) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        return null;
    L5:
        if (a.a(r3) != Integer.MAX_VALUE) goto L7;
        return null;
    L7:
        if (a.a(r3) == 0) goto L14;
        if (r4 != null) goto L10;
        return null;
    L10:
        return com.bytedance.adsdk.ugeno.nih.wc.b.a(r4, MathUtils.clamp(b.a(r4) + a.a(r3), 1, 1000), r4.isItalic());
    L14:
        return null;
    }
}
