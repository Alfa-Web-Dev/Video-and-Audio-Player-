package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ThemeEnforcement {
    private static final int[] APPCOMPAT_CHECK_ATTRS = null;
    private static final String APPCOMPAT_THEME_NAME = "Theme.AppCompat";
    private static final int[] MATERIAL_CHECK_ATTRS = null;
    private static final String MATERIAL_THEME_NAME = "Theme.MaterialComponents";

    static {
        APPCOMPAT_CHECK_ATTRS = new int[]{R.attr.colorPrimary};
        MATERIAL_CHECK_ATTRS = new int[]{R.attr.colorPrimaryVariant};
    }

    private ThemeEnforcement() {
    }

    public static void checkAppCompatTheme(@NonNull Context r3) {
        checkTheme(r3, APPCOMPAT_CHECK_ATTRS, APPCOMPAT_THEME_NAME);
    }

    private static void checkCompatibleTheme(@NonNull Context r3, AttributeSet r4, @AttrRes int r5, @StyleRes int r6) {
        TypedArray r7 = r3.obtainStyledAttributes(r4, R.styleable.ThemeEnforcement, r5, r6);
        boolean r8 = r7.getBoolean(R.styleable.ThemeEnforcement_enforceMaterialTheme, false);
        r7.recycle();
        if (r8 == false) goto L11;
        TypedValue r9 = new TypedValue();
        if (r3.getTheme().resolveAttribute(R.attr.isMaterialTheme, r9, true) == true) goto L7;
    L10:
        checkMaterialTheme(r3);
        goto L11
    L7:
        if (r9.type != 18) goto L11;
        if (r9.data == 0) goto L10;
    L11:
        checkAppCompatTheme(r3);
    }

    public static void checkMaterialTheme(@NonNull Context r3) {
        checkTheme(r3, MATERIAL_CHECK_ATTRS, MATERIAL_THEME_NAME);
    }

    private static void checkTextAppearance(@NonNull Context r3, AttributeSet r4, @NonNull @StyleableRes int[] r5, @AttrRes int r6, @StyleRes int r7, @Nullable @StyleableRes int... r8) {
        TypedArray r9 = r3.obtainStyledAttributes(r4, R.styleable.ThemeEnforcement, r6, r7);
        boolean r10 = false;
        if (r9.getBoolean(R.styleable.ThemeEnforcement_enforceTextAppearance, false) == true) goto L6;
        r9.recycle();
        return;
    L6:
        if (r8 == null) goto L12;
        if (r8.length == 0) goto L12;
        boolean r11 = isCustomTextAppearanceValid(r3, r4, r5, r6, r7, r8);
    L15:
        r9.recycle();
        if (r11 == false) goto L19;
        return;
    L19:
        throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    L12:
        if (r9.getResourceId(R.styleable.ThemeEnforcement_android_textAppearance, -1) == (-1)) goto L14;
        r10 = true;
    L14:
        r11 = r10;
        goto L15
    }

    private static void checkTheme(@NonNull Context r3, @NonNull int[] r4, String r5) {
        if (isTheme(r3, r4) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + r5 + " (or a descendant).");
    }

    public static boolean isAppCompatTheme(@NonNull Context r3) {
        return isTheme(r3, APPCOMPAT_CHECK_ATTRS);
    }

    private static boolean isCustomTextAppearanceValid(@NonNull Context r3, AttributeSet r4, @NonNull @StyleableRes int[] r5, @AttrRes int r6, @StyleRes int r7, @NonNull @StyleableRes int... r8) {
        TypedArray r9 = r3.obtainStyledAttributes(r4, r5, r6, r7);
        int r10 = r8.length;
        int r11 = 0;
    L3:
        if (r11 >= r10) goto L9;
        if (r9.getResourceId(r8[r11], -1) == (-1)) goto L6;
        r11 = r11 + 1;
        goto L3
    L6:
        r9.recycle();
        return false;
    L9:
        r9.recycle();
        return true;
    }

    public static boolean isMaterial3Theme(@NonNull Context r3) {
        return MaterialAttributes.resolveBoolean(r3, R.attr.isMaterial3Theme, false);
    }

    public static boolean isMaterialTheme(@NonNull Context r3) {
        return isTheme(r3, MATERIAL_CHECK_ATTRS);
    }

    private static boolean isTheme(@NonNull Context r3, @NonNull int[] r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4);
        int r6 = 0;
    L4:
        if (r6 >= r4.length) goto L10;
        if (r5.hasValue(r6) == false) goto L7;
        r6 = r6 + 1;
        goto L4
    L7:
        r5.recycle();
        return false;
    L10:
        r5.recycle();
        return true;
    }

    @NonNull
    public static TypedArray obtainStyledAttributes(@NonNull Context r3, AttributeSet r4, @NonNull @StyleableRes int[] r5, @AttrRes int r6, @StyleRes int r7, @StyleableRes int... r8) {
        checkCompatibleTheme(r3, r4, r6, r7);
        checkTextAppearance(r3, r4, r5, r6, r7, r8);
        return r3.obtainStyledAttributes(r4, r5, r6, r7);
    }

    public static TintTypedArray obtainTintedStyledAttributes(@NonNull Context r3, AttributeSet r4, @NonNull @StyleableRes int[] r5, @AttrRes int r6, @StyleRes int r7, @StyleableRes int... r8) {
        checkCompatibleTheme(r3, r4, r6, r7);
        checkTextAppearance(r3, r4, r5, r6, r7, r8);
        return TintTypedArray.obtainStyledAttributes(r3, r4, r5, r6, r7);
    }
}
