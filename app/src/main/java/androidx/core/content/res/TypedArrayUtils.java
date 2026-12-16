package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class TypedArrayUtils {
    private static final String NAMESPACE = "http://schemas.android.com/apk/res/android";

    private TypedArrayUtils() {
    }

    public static int getAttr(@NonNull Context r3, int r4, int r5) {
        TypedValue r6 = new TypedValue();
        r3.getTheme().resolveAttribute(r4, r6, true);
        if (r6.resourceId == 0) goto L5;
        return r4;
    L5:
        return r5;
    }

    public static boolean getBoolean(@NonNull TypedArray r3, @StyleableRes int r4, @StyleableRes int r5, boolean r6) {
        return r3.getBoolean(r4, r3.getBoolean(r5, r6));
    }

    @Nullable
    public static Drawable getDrawable(@NonNull TypedArray r3, @StyleableRes int r4, @StyleableRes int r5) {
        Drawable r6 = r3.getDrawable(r4);
        if (r6 == null) goto L5;
        return r6;
    L5:
        return r3.getDrawable(r5);
    }

    public static int getInt(@NonNull TypedArray r3, @StyleableRes int r4, @StyleableRes int r5, int r6) {
        return r3.getInt(r4, r3.getInt(r5, r6));
    }

    public static boolean getNamedBoolean(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @NonNull String r5, @StyleableRes int r6, boolean r7) {
        if (hasAttribute(r4, r5) == true) goto L6;
        return r7;
    L6:
        return r3.getBoolean(r6, r7);
    }

    @ColorInt
    public static int getNamedColor(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @NonNull String r5, @StyleableRes int r6, @ColorInt int r7) {
        if (hasAttribute(r4, r5) == true) goto L6;
        return r7;
    L6:
        return r3.getColor(r6, r7);
    }

    @Nullable
    public static ColorStateList getNamedColorStateList(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @Nullable Resources.Theme r5, @NonNull String r6, @StyleableRes int r7) {
        if (hasAttribute(r4, r6) == false) goto L16;
        TypedValue r8 = new TypedValue();
        r3.getValue(r7, r8);
        int r9 = r8.type;
        if (r9 == 2) goto L15;
        if (r9 < 28) goto L13;
        if (r9 > 31) goto L13;
        return getNamedColorStateListFromInt(r8);
    L13:
        return ColorStateListInflaterCompat.inflate(r3.getResources(), r3.getResourceId(r7, 0), r5);
    L15:
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + r7 + ": " + r8);
    L16:
        return null;
    }

    @NonNull
    private static ColorStateList getNamedColorStateListFromInt(@NonNull TypedValue r3) {
        return ColorStateList.valueOf(r3.data);
    }

    public static ComplexColorCompat getNamedComplexColor(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @Nullable Resources.Theme r5, @NonNull String r6, @StyleableRes int r7, @ColorInt int r8) {
        if (hasAttribute(r4, r6) == false) goto L14;
        TypedValue r9 = new TypedValue();
        r3.getValue(r7, r9);
        int r10 = r9.type;
        if (r10 >= 28) goto L7;
    L10:
        ComplexColorCompat r11 = ComplexColorCompat.inflate(r3.getResources(), r3.getResourceId(r7, 0), r5);
        if (r11 == null) goto L14;
        return r11;
    L7:
        if (r10 > 31) goto L10;
        return ComplexColorCompat.from(r9.data);
    L14:
        return ComplexColorCompat.from(r8);
    }

    public static float getNamedFloat(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @NonNull String r5, @StyleableRes int r6, float r7) {
        if (hasAttribute(r4, r5) == true) goto L6;
        return r7;
    L6:
        return r3.getFloat(r6, r7);
    }

    public static int getNamedInt(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @NonNull String r5, @StyleableRes int r6, int r7) {
        if (hasAttribute(r4, r5) == true) goto L6;
        return r7;
    L6:
        return r3.getInt(r6, r7);
    }

    @AnyRes
    public static int getNamedResourceId(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @NonNull String r5, @StyleableRes int r6, @AnyRes int r7) {
        if (hasAttribute(r4, r5) == true) goto L6;
        return r7;
    L6:
        return r3.getResourceId(r6, r7);
    }

    @Nullable
    public static String getNamedString(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @NonNull String r5, @StyleableRes int r6) {
        if (hasAttribute(r4, r5) == true) goto L7;
        return null;
    L7:
        return r3.getString(r6);
    }

    @AnyRes
    public static int getResourceId(@NonNull TypedArray r3, @StyleableRes int r4, @StyleableRes int r5, @AnyRes int r6) {
        return r3.getResourceId(r4, r3.getResourceId(r5, r6));
    }

    @Nullable
    public static String getString(@NonNull TypedArray r3, @StyleableRes int r4, @StyleableRes int r5) {
        String r6 = r3.getString(r4);
        if (r6 == null) goto L5;
        return r6;
    L5:
        return r3.getString(r5);
    }

    @Nullable
    public static CharSequence getText(@NonNull TypedArray r3, @StyleableRes int r4, @StyleableRes int r5) {
        CharSequence r6 = r3.getText(r4);
        if (r6 == null) goto L5;
        return r6;
    L5:
        return r3.getText(r5);
    }

    @Nullable
    public static CharSequence[] getTextArray(@NonNull TypedArray r3, @StyleableRes int r4, @StyleableRes int r5) {
        CharSequence[] r6 = r3.getTextArray(r4);
        if (r6 == null) goto L5;
        return r6;
    L5:
        return r3.getTextArray(r5);
    }

    public static boolean hasAttribute(@NonNull XmlPullParser r3, @NonNull String r4) {
        if (r3.getAttributeValue(NAMESPACE, r4) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    public static TypedArray obtainAttributes(@NonNull Resources r3, @Nullable Resources.Theme r4, @NonNull AttributeSet r5, @NonNull int[] r6) {
        if (r4 != null) goto L6;
        return r3.obtainAttributes(r5, r6);
    L6:
        return r4.obtainStyledAttributes(r5, r6, 0, 0);
    }

    @Nullable
    public static TypedValue peekNamedValue(@NonNull TypedArray r3, @NonNull XmlPullParser r4, @NonNull String r5, int r6) {
        if (hasAttribute(r4, r5) == true) goto L7;
        return null;
    L7:
        return r3.peekValue(r6);
    }
}
