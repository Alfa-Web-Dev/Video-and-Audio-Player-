package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
final class StaticLayoutBuilderCompat {
    static final int DEFAULT_HYPHENATION_FREQUENCY = 0;
    static final float DEFAULT_LINE_SPACING_ADD = 0.0f;
    static final float DEFAULT_LINE_SPACING_MULTIPLIER = 1.0f;
    private static final String TEXT_DIRS_CLASS = "android.text.TextDirectionHeuristics";
    private static final String TEXT_DIR_CLASS = "android.text.TextDirectionHeuristic";
    private static final String TEXT_DIR_CLASS_LTR = "LTR";
    private static final String TEXT_DIR_CLASS_RTL = "RTL";

    @Nullable
    private static Constructor<StaticLayout> constructor;
    private static boolean initialized;

    @Nullable
    private static Object textDirection;
    private Layout.Alignment alignment;

    @Nullable
    private TextUtils.TruncateAt ellipsize;
    private int end;
    private int hyphenationFrequency;
    private boolean includePad;
    private boolean isRtl;
    private float lineSpacingAdd;
    private float lineSpacingMultiplier;
    private int maxLines;
    private final TextPaint paint;
    private CharSequence source;
    private int start;

    @Nullable
    private StaticLayoutBuilderConfigurer staticLayoutBuilderConfigurer;
    private final int width;

    static class StaticLayoutBuilderCompatException extends Exception {
        StaticLayoutBuilderCompatException(Throwable r3) {
            super("Error thrown initializing StaticLayout " + r3.getMessage(), r3);
        }
    }

    static {
        DEFAULT_HYPHENATION_FREQUENCY = 1;
    }

    private StaticLayoutBuilderCompat(CharSequence r3, TextPaint r4, int r5) {
        this.source = r3;
        this.paint = r4;
        this.width = r5;
        this.start = 0;
        this.end = r3.length();
        this.alignment = Layout.Alignment.ALIGN_NORMAL;
        this.maxLines = Integer.MAX_VALUE;
        this.lineSpacingAdd = 0.0f;
        this.lineSpacingMultiplier = 1.0f;
        this.hyphenationFrequency = DEFAULT_HYPHENATION_FREQUENCY;
        this.includePad = true;
        this.ellipsize = null;
    }

    private void createConstructorWithReflection() throws StaticLayoutBuilderCompatException {
        if (initialized == false) goto L15;
        return;
    L15:
    L8:
        e = move-exception;
        throw new StaticLayoutBuilderCompatException(e);
    L6:
        if (this.isRtl == false) goto L10;
        TextDirectionHeuristic r3 = TextDirectionHeuristics.RTL;     // Catch: Exception -> L8
    L11:
        textDirection = r3;     // Catch: Exception -> L8
        Class r4 = Integer.TYPE;     // Catch: Exception -> L8
        Class r8 = Float.TYPE;     // Catch: Exception -> L8
        Constructor<StaticLayout> r5 = StaticLayout.class.getDeclaredConstructor(new Class[]{CharSequence.class, r4, r4, TextPaint.class, r4, Layout.Alignment.class, TextDirectionHeuristic.class, r8, r8, Boolean.TYPE, TextUtils.TruncateAt.class, r4, r4});     // Catch: Exception -> L8
        constructor = r5;     // Catch: Exception -> L8
        r5.setAccessible(true);     // Catch: Exception -> L8
        initialized = true;     // Catch: Exception -> L8
        return;
    L10:
        r3 = TextDirectionHeuristics.LTR;     // Catch: Exception -> L8
        goto L11
    }

    @NonNull
    public static StaticLayoutBuilderCompat obtain(@NonNull CharSequence r3, @NonNull TextPaint r4, @IntRange(from = 0) int r5) {
        return new StaticLayoutBuilderCompat(r3, r4, r5);
    }

    public StaticLayout build() throws StaticLayoutBuilderCompatException {
        if (this.source != null) goto L5;
        this.source = "";
    L5:
        int r3 = Math.max(0, this.width);
        CharSequence r4 = this.source;
        if (this.maxLines != 1) goto L8;
        r4 = TextUtils.ellipsize(r4, this.paint, r3, this.ellipsize);
    L8:
        int r5 = Math.min(r4.length(), this.end);
        this.end = r5;
        if (this.isRtl == true) goto L11;
    L13:
        StaticLayout.Builder r6 = StaticLayout.Builder.obtain(r4, this.start, r5, this.paint, r3);
        r6.setAlignment(this.alignment);
        r6.setIncludePad(this.includePad);
        if (this.isRtl == false) goto L16;
        TextDirectionHeuristic r7 = TextDirectionHeuristics.RTL;
    L17:
        r6.setTextDirection(r7);
        TextUtils.TruncateAt r8 = this.ellipsize;
        if (r8 == null) goto L20;
        r6.setEllipsize(r8);
    L20:
        r6.setMaxLines(this.maxLines);
        float r9 = this.lineSpacingAdd;
        if (r9 == 0.0f) goto L23;
    L24:
        r6.setLineSpacing(r9, this.lineSpacingMultiplier);
    L26:
        if (this.maxLines <= 1) goto L28;
        r6.setHyphenationFrequency(this.hyphenationFrequency);
    L28:
        StaticLayoutBuilderConfigurer r10 = this.staticLayoutBuilderConfigurer;
        if (r10 == null) goto L32;
        r10.configure(r6);
    L32:
        return r6.build();
    L23:
        if (this.lineSpacingMultiplier == 1.0f) goto L26;
    L16:
        r7 = TextDirectionHeuristics.LTR;
        goto L17
    L11:
        if (this.maxLines != 1) goto L13;
        this.alignment = Layout.Alignment.ALIGN_OPPOSITE;
        goto L13
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setAlignment(@NonNull Layout.Alignment r3) {
        this.alignment = r3;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setEllipsize(@Nullable TextUtils.TruncateAt r3) {
        this.ellipsize = r3;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setEnd(@IntRange(from = 0) int r3) {
        this.end = r3;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setHyphenationFrequency(int r3) {
        this.hyphenationFrequency = r3;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setIncludePad(boolean r3) {
        this.includePad = r3;
        return this;
    }

    public StaticLayoutBuilderCompat setIsRtl(boolean r3) {
        this.isRtl = r3;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setLineSpacing(float r3, float r4) {
        this.lineSpacingAdd = r3;
        this.lineSpacingMultiplier = r4;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setMaxLines(@IntRange(from = 0) int r3) {
        this.maxLines = r3;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setStart(@IntRange(from = 0) int r3) {
        this.start = r3;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StaticLayoutBuilderCompat setStaticLayoutBuilderConfigurer(@Nullable StaticLayoutBuilderConfigurer r3) {
        this.staticLayoutBuilderConfigurer = r3;
        return this;
    }
}
