package com.google.android.material.transition.platform;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.transition.PathMotion;
import android.transition.PatternPathMotion;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.PathParser;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.RelativeCornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
class TransitionUtils {

    @AttrRes
    static final int NO_ATTR_RES_ID = 0;
    static final int NO_DURATION = -1;
    private static final int PATH_TYPE_ARC = 1;
    private static final int PATH_TYPE_LINEAR = 0;
    private static final RectF transformAlphaRectF = null;

    interface CornerSizeBinaryOperator {
        @NonNull
        CornerSize apply(@NonNull CornerSize r3, @NonNull CornerSize r4);
    }

    static {
        transformAlphaRectF = new RectF();
    }

    private TransitionUtils() {
    }

    public static /* synthetic */ CornerSize a(RectF r3, CornerSize r4) {
        return RelativeCornerSize.createFromCornerSize(r3, r4);
    }

    static float calculateArea(@NonNull RectF r3) {
        return r3.width() * r3.height();
    }

    static ShapeAppearanceModel convertToRelativeCornerSizes(ShapeAppearanceModel r3, final RectF r4) {
        return r3.withTransformedCornerSizes(new a(r4));
    }

    static Shader createColorShader(@ColorInt int r8) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, 0.0f, r8, r8, Shader.TileMode.CLAMP);
    }

    @NonNull
    static <T> T defaultIfNull(@Nullable T r3, @NonNull T r4) {
        if (r3 == null) goto L4;
        return r3;
    L4:
        return r4;
    }

    static View findAncestorById(View r3, @IdRes int r4) {
        String r5 = r3.getResources().getResourceName(r4);
    L3:
        if (r3 == null) goto L11;
        if (r3.getId() == r4) goto L6;
        Object r6 = r3.getParent();
        if ((r6 instanceof View) == false) goto L11;
        r3 = (View) r6;
        goto L3
    L6:
        return r3;
    L11:
        throw new IllegalArgumentException(r5 + " is not a valid ancestor");
    }

    static View findDescendantOrAncestorById(View r3, @IdRes int r4) {
        View r5 = r3.findViewById(r4);
        if (r5 == null) goto L6;
        return r5;
    L6:
        return findAncestorById(r3, r4);
    }

    static RectF getLocationOnScreen(View r4) {
        int[] r3 = new int[2];
        r4.getLocationOnScreen(r3);
        int r5 = r3[0];
        int r6 = r3[1];
        return new RectF(r5, r6, r4.getWidth() + r5, r4.getHeight() + r6);
    }

    static RectF getRelativeBounds(View r4) {
        return new RectF(r4.getLeft(), r4.getTop(), r4.getRight(), r4.getBottom());
    }

    static Rect getRelativeBoundsRect(View r4) {
        return new Rect(r4.getLeft(), r4.getTop(), r4.getRight(), r4.getBottom());
    }

    private static boolean isShapeAppearanceSignificant(ShapeAppearanceModel r3, RectF r4) {
        if (r3.getTopLeftCornerSize().getCornerSize(r4) == 0.0f) goto L5;
        return true;
    L5:
        if (r3.getTopRightCornerSize().getCornerSize(r4) == 0.0f) goto L7;
        return true;
    L7:
        if (r3.getBottomRightCornerSize().getCornerSize(r4) == 0.0f) goto L9;
        return true;
    L9:
        if (r3.getBottomLeftCornerSize().getCornerSize(r4) != 0.0f) goto L17;
        return false;
    L17:
        return true;
    }

    static float lerp(float r3, float r4, float r5) {
        return r3 + (r5 * (r4 - r3));
    }

    static void maybeAddTransition(TransitionSet r3, @Nullable Transition r4) {
        if (r4 == null) goto L5;
        r3.addTransition(r4);
        return;
    }

    static boolean maybeApplyThemeDuration(Transition r4, Context r5, @AttrRes int r6) {
        if (r6 != 0) goto L4;
        return false;
    L4:
        if (r4.getDuration() != (-1)) goto L11;
        int r7 = MotionUtils.resolveThemeDuration(r5, r6, -1);
        if (r7 == (-1)) goto L12;
        r4.setDuration(r7);
        return true;
    L12:
        return false;
    L11:
        return false;
    }

    static boolean maybeApplyThemeInterpolator(Transition r3, Context r4, @AttrRes int r5, TimeInterpolator r6) {
        if (r5 != 0) goto L4;
        return false;
    L4:
        if (r3.getInterpolator() != null) goto L9;
        r3.setInterpolator(MotionUtils.resolveThemeInterpolator(r4, r5, r6));
        return true;
    L9:
        return false;
    }

    static boolean maybeApplyThemePath(Transition r3, Context r4, @AttrRes int r5) {
        if (r5 == 0) goto L7;
        PathMotion r6 = resolveThemePath(r4, r5);
        if (r6 == null) goto L9;
        r3.setPathMotion(r6);
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    static void maybeRemoveTransition(TransitionSet r3, @Nullable Transition r4) {
        if (r4 == null) goto L5;
        r3.removeTransition(r4);
        return;
    }

    @Nullable
    static PathMotion resolveThemePath(Context r3, @AttrRes int r4) {
        TypedValue r5 = new TypedValue();
        if (r3.getTheme().resolveAttribute(r4, r5, true) == false) goto L20;
        int r6 = r5.type;
        if (r6 != 16) goto L15;
        int r7 = r5.data;
        if (r7 != 0) goto L9;
        return null;
    L9:
        if (r7 != 1) goto L13;
        return new MaterialArcMotion();
    L13:
        throw new IllegalArgumentException("Invalid motion path type: " + r7);
    L15:
        if (r6 != 3) goto L19;
        return new PatternPathMotion(PathParser.createPathFromPathData(String.valueOf(r5.string)));
    L19:
        throw new IllegalArgumentException("Motion path theme attribute must either be an enum value or path data string");
    L20:
        return null;
    }

    private static int saveLayerAlphaCompat(Canvas r3, Rect r4, int r5) {
        RectF r6 = transformAlphaRectF;
        r6.set(r4);
        return r3.saveLayerAlpha(r6, r5);
    }

    static void transform(Canvas r3, Rect r4, float r5, float r6, float r7, int r8, CanvasCompat.CanvasOperation r9) {
        if (r8 > 0) goto L4;
        return;
    L4:
        int r10 = r3.save();
        r3.translate(r5, r6);
        r3.scale(r7, r7);
        if (r8 >= 255) goto L7;
        saveLayerAlphaCompat(r3, r4, r8);
    L7:
        r9.run(r3);
        r3.restoreToCount(r10);
    }

    static ShapeAppearanceModel transformCornerSizes(ShapeAppearanceModel r3, ShapeAppearanceModel r4, RectF r5, CornerSizeBinaryOperator r6) {
        if (isShapeAppearanceSignificant(r3, r5) == false) goto L5;
        ShapeAppearanceModel r7 = r3;
    L7:
        return r7.toBuilder().setTopLeftCornerSize(r6.apply(r3.getTopLeftCornerSize(), r4.getTopLeftCornerSize())).setTopRightCornerSize(r6.apply(r3.getTopRightCornerSize(), r4.getTopRightCornerSize())).setBottomLeftCornerSize(r6.apply(r3.getBottomLeftCornerSize(), r4.getBottomLeftCornerSize())).setBottomRightCornerSize(r6.apply(r3.getBottomRightCornerSize(), r4.getBottomRightCornerSize())).build();
    L5:
        r7 = r4;
        goto L7
    }

    static float lerp(float r6, float r7, @FloatRange(from = 0.0d, to = 1.0d) float r8, @FloatRange(from = 0.0d, to = 1.0d) float r9, @FloatRange(from = 0.0d, to = 1.0d) float r10) {
        return lerp(r6, r7, r8, r9, r10, false);
    }

    static float lerp(float r3, float r4, @FloatRange(from = 0.0d, to = 1.0d) float r5, @FloatRange(from = 0.0d, to = 1.0d) float r6, @FloatRange(from = 0.0d) float r7, boolean r8) {
        if (r8 == false) goto L10;
        if (r7 < 0.0f) goto L8;
        if (r7 <= 1.0f) goto L10;
    L8:
        return lerp(r3, r4, r7);
    L10:
        if (r7 >= r5) goto L13;
        return r3;
    L13:
        if (r7 <= r6) goto L16;
        return r4;
    L16:
        return lerp(r3, r4, (r7 - r5) / (r6 - r5));
    }

    static int lerp(int r3, int r4, @FloatRange(from = 0.0d, to = 1.0d) float r5, @FloatRange(from = 0.0d, to = 1.0d) float r6, @FloatRange(from = 0.0d, to = 1.0d) float r7) {
        if (r7 >= r5) goto L6;
        return r3;
    L6:
        if (r7 <= r6) goto L9;
        return r4;
    L9:
        return (int) lerp(r3, r4, (r7 - r5) / (r6 - r5));
    }

    static ShapeAppearanceModel lerp(ShapeAppearanceModel r7, ShapeAppearanceModel r8, final RectF r9, final RectF r10, @FloatRange(from = 0.0d, to = 1.0d) final float r11, @FloatRange(from = 0.0d, to = 1.0d) final float r12, @FloatRange(from = 0.0d, to = 1.0d) final float r13) {
        if (r13 >= r11) goto L6;
        return r7;
    L6:
        if (r13 <= r12) goto L9;
        return r8;
    L9:
        return transformCornerSizes(r7, r8, r9, new AnonymousClass1(r9, r10, r11, r12, r13));
    }
}
