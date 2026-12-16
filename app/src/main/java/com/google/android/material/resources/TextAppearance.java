package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.annotation.FontRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class TextAppearance {
    private static final String TAG = "TextAppearance";
    private static final int TYPEFACE_MONOSPACE = 3;
    private static final int TYPEFACE_SANS = 1;
    private static final int TYPEFACE_SERIF = 2;
    private Typeface font;

    @Nullable
    public final String fontFamily;

    @FontRes
    private final int fontFamilyResourceId;
    private boolean fontResolved;
    public final boolean hasLetterSpacing;
    public final float letterSpacing;

    @Nullable
    public final ColorStateList shadowColor;
    public final float shadowDx;
    public final float shadowDy;
    public final float shadowRadius;
    public final boolean textAllCaps;

    @Nullable
    private ColorStateList textColor;

    @Nullable
    public final ColorStateList textColorHint;

    @Nullable
    public final ColorStateList textColorLink;
    private float textSize;
    public final int textStyle;
    public final int typeface;

    public TextAppearance(@NonNull Context r6, @StyleRes int r7) {
        this.fontResolved = false;
        TypedArray r3 = r6.obtainStyledAttributes(r7, R.styleable.TextAppearance);
        setTextSize(r3.getDimension(R.styleable.TextAppearance_android_textSize, 0.0f));
        setTextColor(MaterialResources.getColorStateList(r6, r3, R.styleable.TextAppearance_android_textColor));
        this.textColorHint = MaterialResources.getColorStateList(r6, r3, R.styleable.TextAppearance_android_textColorHint);
        this.textColorLink = MaterialResources.getColorStateList(r6, r3, R.styleable.TextAppearance_android_textColorLink);
        this.textStyle = r3.getInt(R.styleable.TextAppearance_android_textStyle, 0);
        this.typeface = r3.getInt(R.styleable.TextAppearance_android_typeface, 1);
        int r4 = MaterialResources.getIndexWithValue(r3, R.styleable.TextAppearance_fontFamily, R.styleable.TextAppearance_android_fontFamily);
        this.fontFamilyResourceId = r3.getResourceId(r4, 0);
        this.fontFamily = r3.getString(r4);
        this.textAllCaps = r3.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
        this.shadowColor = MaterialResources.getColorStateList(r6, r3, R.styleable.TextAppearance_android_shadowColor);
        this.shadowDx = r3.getFloat(R.styleable.TextAppearance_android_shadowDx, 0.0f);
        this.shadowDy = r3.getFloat(R.styleable.TextAppearance_android_shadowDy, 0.0f);
        this.shadowRadius = r3.getFloat(R.styleable.TextAppearance_android_shadowRadius, 0.0f);
        r3.recycle();
        TypedArray r8 = r6.obtainStyledAttributes(r7, R.styleable.MaterialTextAppearance);
        this.hasLetterSpacing = r8.hasValue(R.styleable.MaterialTextAppearance_android_letterSpacing);
        this.letterSpacing = r8.getFloat(R.styleable.MaterialTextAppearance_android_letterSpacing, 0.0f);
        r8.recycle();
    }

    static /* synthetic */ Typeface access$000(TextAppearance r3) {
        return r3.font;
    }

    static /* synthetic */ Typeface access$002(TextAppearance r3, Typeface r4) {
        r3.font = r4;
        return r4;
    }

    static /* synthetic */ boolean access$102(TextAppearance r3, boolean r4) {
        r3.fontResolved = r4;
        return r4;
    }

    private void createFallbackFont() {
        if (this.font != null) goto L8;
        String r3 = this.fontFamily;
        if (r3 == null) goto L8;
        this.font = Typeface.create(r3, this.textStyle);
    L8:
        if (this.font != null) goto L21;
        int r4 = this.typeface;
        if (r4 != 1) goto L12;
        this.font = Typeface.SANS_SERIF;
    L19:
        this.font = Typeface.create(this.font, this.textStyle);
        return;
    L12:
        if (r4 != 2) goto L14;
        this.font = Typeface.SERIF;
        goto L19
    L14:
        if (r4 == 3) goto L16;
        this.font = Typeface.DEFAULT;
        goto L19
    L16:
        this.font = Typeface.MONOSPACE;
        goto L19
    }

    private boolean shouldLoadFontSynchronously(Context r3) {
        if (TextAppearanceConfig.shouldLoadFontSynchronously() == false) goto L5;
        return true;
    L5:
        int r4 = this.fontFamilyResourceId;
        if (r4 == 0) goto L8;
        Typeface r5 = ResourcesCompat.getCachedFont(r3, r4);
    L9:
        if (r5 == null) goto L11;
        return true;
    L11:
        return false;
    L8:
        r5 = null;
        goto L9
    }

    public Typeface getFallbackFont() {
        createFallbackFont();
        return this.font;
    }

    @NonNull
    @VisibleForTesting
    public Typeface getFont(@NonNull Context r3) {
        if (this.fontResolved == false) goto L7;
        return this.font;
    L7:
        if (r3.isRestricted() == false) goto L17;
    L14:
        createFallbackFont();
        this.fontResolved = true;
        return this.font;
    L17:
        Typeface r4 = ResourcesCompat.getFont(r3, this.fontFamilyResourceId);     // Catch: Exception -> L12 Throwable -> L16
        this.font = r4;     // Catch: Exception -> L12 Throwable -> L16
        if (r4 == null) goto L14;
        this.font = Typeface.create(r4, this.textStyle);     // Catch: Exception -> L12 Throwable -> L16
    L12:
        e = move-exception;
        Log.d(TAG, "Error loading font " + this.fontFamily, e);
        goto L14
    }

    public void getFontAsync(@NonNull Context r5, @NonNull final TextAppearanceFontCallback r6) {
        if (shouldLoadFontSynchronously(r5) == false) goto L5;
        getFont(r5);
    L6:
        int r3 = this.fontFamilyResourceId;
        if (r3 != 0) goto L10;
        this.fontResolved = true;
    L10:
        if (this.fontResolved == false) goto L19;
        r6.onFontRetrieved(this.font, true);
        return;
    L19:
        ResourcesCompat.getFont(r5, r3, new AnonymousClass1(this, r6), null);     // Catch: Exception -> L15 Resources.NotFoundException -> L17
        return;
    L17:
        this.fontResolved = true;
        r6.onFontRetrievalFailed(1);
        return;
    L15:
        e = move-exception;
        Log.d(TAG, "Error loading font " + this.fontFamily, e);
        this.fontResolved = true;
        r6.onFontRetrievalFailed(-3);
        return;
    L5:
        createFallbackFont();
        goto L6
    }

    @Nullable
    public ColorStateList getTextColor() {
        return this.textColor;
    }

    public float getTextSize() {
        return this.textSize;
    }

    public void setTextColor(@Nullable ColorStateList r3) {
        this.textColor = r3;
    }

    public void setTextSize(float r3) {
        this.textSize = r3;
    }

    public void updateDrawState(@NonNull Context r5, @NonNull TextPaint r6, @NonNull TextAppearanceFontCallback r7) {
        updateMeasureState(r5, r6, r7);
        ColorStateList r8 = this.textColor;
        if (r8 == null) goto L5;
        int r9 = r8.getColorForState(r6.drawableState, r8.getDefaultColor());
    L6:
        r6.setColor(r9);
        float r10 = this.shadowRadius;
        float r11 = this.shadowDx;
        float r3 = this.shadowDy;
        ColorStateList r4 = this.shadowColor;
        if (r4 == null) goto L9;
        int r12 = r4.getColorForState(r6.drawableState, r4.getDefaultColor());
    L10:
        r6.setShadowLayer(r10, r11, r3, r12);
        return;
    L9:
        r12 = 0;
        goto L10
    L5:
        r9 = ViewCompat.MEASURED_STATE_MASK;
        goto L6
    }

    public void updateMeasureState(@NonNull Context r3, @NonNull TextPaint r4, @NonNull TextAppearanceFontCallback r5) {
        if (shouldLoadFontSynchronously(r3) == false) goto L6;
        updateTextPaintMeasureState(r3, r4, getFont(r3));
        return;
    L6:
        getFontAsync(r3, r4, r5);
    }

    public void updateTextPaintMeasureState(@NonNull Context r3, @NonNull TextPaint r4, @NonNull Typeface r5) {
        Typeface r6 = TypefaceUtils.maybeCopyWithFontWeightAdjustment(r3, r5);
        if (r6 == null) goto L5;
        r5 = r6;
    L5:
        r4.setTypeface(r5);
        int r7 = this.textStyle & (~r5.getStyle());
        if ((r7 & 1) == 0) goto L8;
        boolean r8 = true;
    L9:
        r4.setFakeBoldText(r8);
        if ((r7 & 2) == 0) goto L12;
        float r9 = -0.25f;
    L13:
        r4.setTextSkewX(r9);
        r4.setTextSize(this.textSize);
        if (this.hasLetterSpacing == false) goto L17;
        r4.setLetterSpacing(this.letterSpacing);
        return;
    L17:
        return;
    L12:
        r9 = 0.0f;
        goto L13
    L8:
        r8 = false;
        goto L9
    }

    public void getFontAsync(@NonNull final Context r3, @NonNull final TextPaint r4, @NonNull final TextAppearanceFontCallback r5) {
        updateTextPaintMeasureState(r3, r4, getFallbackFont());
        getFontAsync(r3, new AnonymousClass2(this, r3, r4, r5));
    }
}
