package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class TintTypedArray {
    private final Context mContext;
    private TypedValue mTypedValue;
    private final TypedArray mWrapped;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static int getChangingConfigurations(TypedArray r3) {
            return r3.getChangingConfigurations();
        }

        @DoNotInline
        static int getType(TypedArray r3, int r4) {
            return r3.getType(r4);
        }
    }

    private TintTypedArray(Context r3, TypedArray r4) {
        this.mContext = r3;
        this.mWrapped = r4;
    }

    public static TintTypedArray obtainStyledAttributes(Context r3, AttributeSet r4, int[] r5) {
        return new TintTypedArray(r3, r3.obtainStyledAttributes(r4, r5));
    }

    public boolean getBoolean(int r3, boolean r4) {
        return this.mWrapped.getBoolean(r3, r4);
    }

    @RequiresApi(21)
    public int getChangingConfigurations() {
        return Api21Impl.getChangingConfigurations(this.mWrapped);
    }

    public int getColor(int r3, int r4) {
        return this.mWrapped.getColor(r3, r4);
    }

    public ColorStateList getColorStateList(int r3) {
        if (this.mWrapped.hasValue(r3) == false) goto L10;
        int r4 = this.mWrapped.getResourceId(r3, 0);
        if (r4 == 0) goto L10;
        ColorStateList r5 = AppCompatResources.getColorStateList(this.mContext, r4);
        if (r5 == null) goto L10;
        return r5;
    L10:
        return this.mWrapped.getColorStateList(r3);
    }

    public float getDimension(int r3, float r4) {
        return this.mWrapped.getDimension(r3, r4);
    }

    public int getDimensionPixelOffset(int r3, int r4) {
        return this.mWrapped.getDimensionPixelOffset(r3, r4);
    }

    public int getDimensionPixelSize(int r3, int r4) {
        return this.mWrapped.getDimensionPixelSize(r3, r4);
    }

    public Drawable getDrawable(int r3) {
        if (this.mWrapped.hasValue(r3) == false) goto L9;
        int r4 = this.mWrapped.getResourceId(r3, 0);
        if (r4 == 0) goto L9;
        return AppCompatResources.getDrawable(this.mContext, r4);
    L9:
        return this.mWrapped.getDrawable(r3);
    }

    public Drawable getDrawableIfKnown(int r4) {
        if (this.mWrapped.hasValue(r4) == false) goto L8;
        int r5 = this.mWrapped.getResourceId(r4, 0);
        if (r5 != 0) goto L7;
        return null;
    L7:
        return AppCompatDrawableManager.get().getDrawable(this.mContext, r5, true);
    L8:
        return null;
    }

    public float getFloat(int r3, float r4) {
        return this.mWrapped.getFloat(r3, r4);
    }

    @Nullable
    public Typeface getFont(@StyleableRes int r3, int r4, @Nullable ResourcesCompat.FontCallback r5) {
        int r6 = this.mWrapped.getResourceId(r3, 0);
        if (r6 != 0) goto L7;
        return null;
    L7:
        if (this.mTypedValue != null) goto L10;
        this.mTypedValue = new TypedValue();
    L10:
        return ResourcesCompat.getFont(this.mContext, r6, this.mTypedValue, r4, r5);
    }

    public float getFraction(int r3, int r4, int r5, float r6) {
        return this.mWrapped.getFraction(r3, r4, r5, r6);
    }

    public int getIndex(int r3) {
        return this.mWrapped.getIndex(r3);
    }

    public int getIndexCount() {
        return this.mWrapped.getIndexCount();
    }

    public int getInt(int r3, int r4) {
        return this.mWrapped.getInt(r3, r4);
    }

    public int getInteger(int r3, int r4) {
        return this.mWrapped.getInteger(r3, r4);
    }

    public int getLayoutDimension(int r3, String r4) {
        return this.mWrapped.getLayoutDimension(r3, r4);
    }

    public String getNonResourceString(int r3) {
        return this.mWrapped.getNonResourceString(r3);
    }

    public String getPositionDescription() {
        return this.mWrapped.getPositionDescription();
    }

    public int getResourceId(int r3, int r4) {
        return this.mWrapped.getResourceId(r3, r4);
    }

    public Resources getResources() {
        return this.mWrapped.getResources();
    }

    public String getString(int r3) {
        return this.mWrapped.getString(r3);
    }

    public CharSequence getText(int r3) {
        return this.mWrapped.getText(r3);
    }

    public CharSequence[] getTextArray(int r3) {
        return this.mWrapped.getTextArray(r3);
    }

    public int getType(int r3) {
        return Api21Impl.getType(this.mWrapped, r3);
    }

    public boolean getValue(int r3, TypedValue r4) {
        return this.mWrapped.getValue(r3, r4);
    }

    public TypedArray getWrappedTypeArray() {
        return this.mWrapped;
    }

    public boolean hasValue(int r3) {
        return this.mWrapped.hasValue(r3);
    }

    public int length() {
        return this.mWrapped.length();
    }

    public TypedValue peekValue(int r3) {
        return this.mWrapped.peekValue(r3);
    }

    public void recycle() {
        this.mWrapped.recycle();
    }

    public static TintTypedArray obtainStyledAttributes(Context r3, AttributeSet r4, int[] r5, int r6, int r7) {
        return new TintTypedArray(r3, r3.obtainStyledAttributes(r4, r5, r6, r7));
    }

    public int getLayoutDimension(int r3, int r4) {
        return this.mWrapped.getLayoutDimension(r3, r4);
    }

    public static TintTypedArray obtainStyledAttributes(Context r3, int r4, int[] r5) {
        return new TintTypedArray(r3, r3.obtainStyledAttributes(r4, r5));
    }
}
