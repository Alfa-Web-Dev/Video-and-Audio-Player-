package com.google.android.material.resources;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class MaterialAttributes {
    public MaterialAttributes() {
    }

    @Nullable
    public static TypedValue resolve(@NonNull Context r3, @AttrRes int r4) {
        TypedValue r5 = new TypedValue();
        if (r3.getTheme().resolveAttribute(r4, r5, true) == false) goto L5;
        return r5;
    L5:
        return null;
    }

    public static boolean resolveBoolean(@NonNull Context r3, @AttrRes int r4, boolean r5) {
        TypedValue r6 = resolve(r3, r4);
        if (r6 != null) goto L5;
    L12:
        return r5;
    L5:
        if (r6.type != 18) goto L12;
        if (r6.data == 0) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean resolveBooleanOrThrow(@NonNull Context r3, @AttrRes int r4, @NonNull String r5) {
        if (resolveOrThrow(r3, r4, r5) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Px
    public static int resolveDimension(@NonNull Context r3, @AttrRes int r4, @DimenRes int r5) {
        TypedValue r6 = resolve(r3, r4);
        if (r6 != null) goto L5;
    L10:
        float r7 = r3.getResources().getDimension(r5);
    L9:
        return (int) r7;
    L5:
        if (r6.type != 5) goto L10;
        r7 = r6.getDimension(r3.getResources().getDisplayMetrics());
        goto L9
    }

    public static int resolveInteger(@NonNull Context r3, @AttrRes int r4, int r5) {
        TypedValue r6 = resolve(r3, r4);
        if (r6 != null) goto L5;
    L8:
        return r5;
    L5:
        if (r6.type != 16) goto L8;
        return r6.data;
    }

    @Px
    public static int resolveMinimumAccessibleTouchTarget(@NonNull Context r3) {
        return resolveDimension(r3, R.attr.minTouchTargetSize, R.dimen.mtrl_min_touch_target_size);
    }

    public static int resolveOrThrow(@NonNull Context r3, @AttrRes int r4, @NonNull String r5) {
        return resolveTypedValueOrThrow(r3, r4, r5).data;
    }

    @NonNull
    public static TypedValue resolveTypedValueOrThrow(@NonNull View r3, @AttrRes int r4) {
        return resolveTypedValueOrThrow(r3.getContext(), r4, r3.getClass().getCanonicalName());
    }

    public static int resolveOrThrow(@NonNull View r3, @AttrRes int r4) {
        return resolveTypedValueOrThrow(r3, r4).data;
    }

    @NonNull
    public static TypedValue resolveTypedValueOrThrow(@NonNull Context r3, @AttrRes int r4, @NonNull String r5) {
        TypedValue r6 = resolve(r3, r4);
        if (r6 == null) goto L6;
        return r6;
    L6:
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{r5, r3.getResources().getResourceName(r4)}));
    }
}
