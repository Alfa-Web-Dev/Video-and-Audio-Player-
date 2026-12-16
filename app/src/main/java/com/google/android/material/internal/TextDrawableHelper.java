package com.google.android.material.internal;

import android.content.Context;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class TextDrawableHelper {

    @Nullable
    private WeakReference<TextDrawableDelegate> delegate;
    private final TextAppearanceFontCallback fontCallback;

    @Nullable
    private TextAppearance textAppearance;
    private float textHeight;
    private final TextPaint textPaint;
    private boolean textSizeDirty;
    private float textWidth;

    public interface TextDrawableDelegate {
        @NonNull
        int[] getState();

        boolean onStateChange(int[] r3);

        void onTextSizeChange();
    }

    public TextDrawableHelper(@Nullable TextDrawableDelegate r3) {
        this.textPaint = new TextPaint(1);
        this.fontCallback = new AnonymousClass1(this);
        this.textSizeDirty = true;
        this.delegate = new WeakReference(null);
        setDelegate(r3);
    }

    static /* synthetic */ boolean access$002(TextDrawableHelper r3, boolean r4) {
        r3.textSizeDirty = r4;
        return r4;
    }

    static /* synthetic */ WeakReference access$100(TextDrawableHelper r3) {
        return r3.delegate;
    }

    private float calculateTextHeight(@Nullable String r3) {
        if (r3 != null) goto L6;
        return 0.0f;
    L6:
        return Math.abs(this.textPaint.getFontMetrics().ascent);
    }

    private float calculateTextWidth(@Nullable CharSequence r4) {
        if (r4 != null) goto L6;
        return 0.0f;
    L6:
        return this.textPaint.measureText(r4, 0, r4.length());
    }

    private void refreshTextDimens(String r3) {
        this.textWidth = calculateTextWidth(r3);
        this.textHeight = calculateTextHeight(r3);
        this.textSizeDirty = false;
    }

    @Nullable
    public TextAppearance getTextAppearance() {
        return this.textAppearance;
    }

    public float getTextHeight(@Nullable String r3) {
        if (this.textSizeDirty == false) goto L5;
        refreshTextDimens(r3);
        return this.textHeight;
    L5:
        return this.textHeight;
    }

    @NonNull
    public TextPaint getTextPaint() {
        return this.textPaint;
    }

    public float getTextWidth(String r3) {
        if (this.textSizeDirty == false) goto L5;
        refreshTextDimens(r3);
        return this.textWidth;
    L5:
        return this.textWidth;
    }

    public boolean isTextWidthDirty() {
        return this.textSizeDirty;
    }

    public void setDelegate(@Nullable TextDrawableDelegate r3) {
        this.delegate = new WeakReference(r3);
    }

    public void setTextAppearance(@Nullable TextAppearance r3, Context r4) {
        if (this.textAppearance == r3) goto L14;
        this.textAppearance = r3;
        if (r3 == null) goto L10;
        r3.updateMeasureState(r4, this.textPaint, this.fontCallback);
        TextDrawableDelegate r5 = this.delegate.get();
        if (r5 == null) goto L9;
        TextPaint r6 = this.textPaint;
        r6.drawableState = r5.getState();
    L9:
        r3.updateDrawState(r4, this.textPaint, this.fontCallback);
        this.textSizeDirty = true;
    L10:
        TextDrawableDelegate r7 = this.delegate.get();
        if (r7 == null) goto L15;
        r7.onTextSizeChange();
        r7.onStateChange(r7.getState());
        return;
    L15:
        return;
    }

    public void setTextSizeDirty(boolean r3) {
        this.textSizeDirty = r3;
    }

    public void setTextWidthDirty(boolean r3) {
        this.textSizeDirty = r3;
    }

    public void updateTextPaintDrawState(Context r4) {
        this.textAppearance.updateDrawState(r4, this.textPaint, this.fontCallback);
    }
}
