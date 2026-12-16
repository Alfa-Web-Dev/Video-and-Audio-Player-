package com.google.android.material.shape;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.util.ObjectsCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.shadow.ShadowRenderer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialShapeDrawable extends Drawable implements TintAwareDrawable, Shapeable {
    public static final int SHADOW_COMPAT_MODE_ALWAYS = 2;
    public static final int SHADOW_COMPAT_MODE_DEFAULT = 0;
    public static final int SHADOW_COMPAT_MODE_NEVER = 1;
    private static final float SHADOW_OFFSET_MULTIPLIER = 0.25f;
    private static final float SHADOW_RADIUS_MULTIPLIER = 0.75f;
    private static final String TAG = "MaterialShapeDrawable";
    private static final Paint clearPaint = null;
    private final BitSet containsIncompatibleShadowOp;
    private final ShapePath.ShadowCompatOperation[] cornerShadowOperation;
    private MaterialShapeDrawableState drawableState;
    private final ShapePath.ShadowCompatOperation[] edgeShadowOperation;
    private final Paint fillPaint;
    private final RectF insetRectF;
    private final Matrix matrix;
    private final Path path;

    @NonNull
    private final RectF pathBounds;
    private boolean pathDirty;
    private final Path pathInsetByStroke;
    private final ShapeAppearancePathProvider pathProvider;

    @NonNull
    private final ShapeAppearancePathProvider.PathListener pathShadowListener;
    private final RectF rectF;
    private int resolvedTintColor;
    private final Region scratchRegion;
    private boolean shadowBitmapDrawingEnable;
    private final ShadowRenderer shadowRenderer;
    private final Paint strokePaint;
    private ShapeAppearanceModel strokeShapeAppearance;

    @Nullable
    private PorterDuffColorFilter strokeTintFilter;

    @Nullable
    private PorterDuffColorFilter tintFilter;
    private final Region transparentRegion;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CompatibilityShadowMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected static class MaterialShapeDrawableState extends Drawable.ConstantState {
        int alpha;

        @Nullable
        ColorFilter colorFilter;
        float elevation;

        @Nullable
        ElevationOverlayProvider elevationOverlayProvider;

        @Nullable
        ColorStateList fillColor;
        float interpolation;

        @Nullable
        Rect padding;
        Paint.Style paintStyle;
        float parentAbsoluteElevation;
        float scale;
        int shadowCompatMode;
        int shadowCompatOffset;
        int shadowCompatRadius;
        int shadowCompatRotation;

        @NonNull
        ShapeAppearanceModel shapeAppearanceModel;

        @Nullable
        ColorStateList strokeColor;

        @Nullable
        ColorStateList strokeTintList;
        float strokeWidth;

        @Nullable
        ColorStateList tintList;

        @Nullable
        PorterDuff.Mode tintMode;
        float translationZ;
        boolean useTintColorForShadow;

        public MaterialShapeDrawableState(@NonNull ShapeAppearanceModel r3, @Nullable ElevationOverlayProvider r4) {
            this.fillColor = null;
            this.strokeColor = null;
            this.strokeTintList = null;
            this.tintList = null;
            this.tintMode = PorterDuff.Mode.SRC_IN;
            this.padding = null;
            this.scale = 1.0f;
            this.interpolation = 1.0f;
            this.alpha = 255;
            this.parentAbsoluteElevation = 0.0f;
            this.elevation = 0.0f;
            this.translationZ = 0.0f;
            this.shadowCompatMode = 0;
            this.shadowCompatRadius = 0;
            this.shadowCompatOffset = 0;
            this.shadowCompatRotation = 0;
            this.useTintColorForShadow = false;
            this.paintStyle = Paint.Style.FILL_AND_STROKE;
            this.shapeAppearanceModel = r3;
            this.elevationOverlayProvider = r4;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            MaterialShapeDrawable r3 = new MaterialShapeDrawable(this);
            MaterialShapeDrawable.access$302(r3, true);
            return r3;
        }

        public MaterialShapeDrawableState(@NonNull MaterialShapeDrawableState r3) {
            this.fillColor = null;
            this.strokeColor = null;
            this.strokeTintList = null;
            this.tintList = null;
            this.tintMode = PorterDuff.Mode.SRC_IN;
            this.padding = null;
            this.scale = 1.0f;
            this.interpolation = 1.0f;
            this.alpha = 255;
            this.parentAbsoluteElevation = 0.0f;
            this.elevation = 0.0f;
            this.translationZ = 0.0f;
            this.shadowCompatMode = 0;
            this.shadowCompatRadius = 0;
            this.shadowCompatOffset = 0;
            this.shadowCompatRotation = 0;
            this.useTintColorForShadow = false;
            this.paintStyle = Paint.Style.FILL_AND_STROKE;
            this.shapeAppearanceModel = r3.shapeAppearanceModel;
            this.elevationOverlayProvider = r3.elevationOverlayProvider;
            this.strokeWidth = r3.strokeWidth;
            this.colorFilter = r3.colorFilter;
            this.fillColor = r3.fillColor;
            this.strokeColor = r3.strokeColor;
            this.tintMode = r3.tintMode;
            this.tintList = r3.tintList;
            this.alpha = r3.alpha;
            this.scale = r3.scale;
            this.shadowCompatOffset = r3.shadowCompatOffset;
            this.shadowCompatMode = r3.shadowCompatMode;
            this.useTintColorForShadow = r3.useTintColorForShadow;
            this.interpolation = r3.interpolation;
            this.parentAbsoluteElevation = r3.parentAbsoluteElevation;
            this.elevation = r3.elevation;
            this.translationZ = r3.translationZ;
            this.shadowCompatRadius = r3.shadowCompatRadius;
            this.shadowCompatRotation = r3.shadowCompatRotation;
            this.strokeTintList = r3.strokeTintList;
            this.paintStyle = r3.paintStyle;
            if (r3.padding == null) goto L6;
            this.padding = new Rect(r3.padding);
            return;
        }
    }

    static {
        Paint r3 = new Paint(1);
        clearPaint = r3;
        r3.setColor(-1);
        r3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public MaterialShapeDrawable() {
        this(new ShapeAppearanceModel());
    }

    static /* synthetic */ BitSet access$000(MaterialShapeDrawable r3) {
        return r3.containsIncompatibleShadowOp;
    }

    static /* synthetic */ ShapePath.ShadowCompatOperation[] access$100(MaterialShapeDrawable r3) {
        return r3.cornerShadowOperation;
    }

    static /* synthetic */ ShapePath.ShadowCompatOperation[] access$200(MaterialShapeDrawable r3) {
        return r3.edgeShadowOperation;
    }

    static /* synthetic */ boolean access$302(MaterialShapeDrawable r3, boolean r4) {
        r3.pathDirty = r4;
        return r4;
    }

    @Nullable
    private PorterDuffColorFilter calculatePaintColorTintFilter(@NonNull Paint r3, boolean r4) {
        if (r4 == false) goto L7;
        int r5 = r3.getColor();
        int r6 = compositeElevationOverlayIfNeeded(r5);
        this.resolvedTintColor = r6;
        if (r6 != r5) goto L6;
        return null;
    L6:
        return new PorterDuffColorFilter(r6, PorterDuff.Mode.SRC_IN);
    L7:
        return null;
    }

    private void calculatePath(@NonNull RectF r5, @NonNull Path r6) {
        calculatePathForSize(r5, r6);
        if (this.drawableState.scale == 1.0f) goto L5;
        this.matrix.reset();
        Matrix r3 = this.matrix;
        float r4 = this.drawableState.scale;
        r3.setScale(r4, r4, r5.width() / 2.0f, r5.height() / 2.0f);
        r6.transform(this.matrix);
    L5:
        r6.computeBounds(this.pathBounds, true);
    }

    private void calculateStrokePath() {
        final float r3 = -getStrokeInsetLength();
        ShapeAppearanceModel r4 = getShapeAppearanceModel().withTransformedCornerSizes(new AnonymousClass2(this, r3));
        this.strokeShapeAppearance = r4;
        this.pathProvider.calculatePath(r4, this.drawableState.interpolation, getBoundsInsetByStroke(), this.pathInsetByStroke);
    }

    @NonNull
    private PorterDuffColorFilter calculateTintColorTintFilter(@NonNull ColorStateList r3, @NonNull PorterDuff.Mode r4, boolean r5) {
        int r6 = r3.getColorForState(getState(), 0);
        if (r5 == false) goto L5;
        r6 = compositeElevationOverlayIfNeeded(r6);
    L5:
        this.resolvedTintColor = r6;
        return new PorterDuffColorFilter(r6, r4);
    }

    @NonNull
    private PorterDuffColorFilter calculateTintFilter(@Nullable ColorStateList r3, @Nullable PorterDuff.Mode r4, @NonNull Paint r5, boolean r6) {
        if (r3 == null) goto L8;
        if (r4 == null) goto L8;
        return calculateTintColorTintFilter(r3, r4, r6);
    L8:
        return calculatePaintColorTintFilter(r5, r6);
    }

    @NonNull
    public static MaterialShapeDrawable createWithElevationOverlay(Context r3) {
        return createWithElevationOverlay(r3, 0.0f);
    }

    private void drawCompatShadow(@NonNull Canvas r5) {
        if (this.containsIncompatibleShadowOp.cardinality() <= 0) goto L6;
        Log.w(TAG, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
    L6:
        if (this.drawableState.shadowCompatOffset == 0) goto L8;
        r5.drawPath(this.path, this.shadowRenderer.getShadowPaint());
    L8:
        int r3 = 0;
    L10:
        if (r3 >= 4) goto L13;
        this.cornerShadowOperation[r3].draw(this.shadowRenderer, this.drawableState.shadowCompatRadius, r5);
        this.edgeShadowOperation[r3].draw(this.shadowRenderer, this.drawableState.shadowCompatRadius, r5);
        r3 = r3 + 1;
        goto L10
    L13:
        if (this.shadowBitmapDrawingEnable == false) goto L17;
        int r4 = getShadowOffsetX();
        int r6 = getShadowOffsetY();
        r5.translate(-r4, -r6);
        r5.drawPath(this.path, clearPaint);
        r5.translate(r4, r6);
        return;
    }

    private void drawFillShape(@NonNull Canvas r7) {
        drawShape(r7, this.fillPaint, this.path, this.drawableState.shapeAppearanceModel, getBoundsAsRectF());
    }

    @NonNull
    private RectF getBoundsInsetByStroke() {
        this.insetRectF.set(getBoundsAsRectF());
        float r3 = getStrokeInsetLength();
        this.insetRectF.inset(r3, r3);
        return this.insetRectF;
    }

    private float getStrokeInsetLength() {
        if (hasStroke() == true) goto L5;
        return 0.0f;
    L5:
        return this.strokePaint.getStrokeWidth() / 2.0f;
    }

    private boolean hasCompatShadow() {
        MaterialShapeDrawableState r3 = this.drawableState;
        int r4 = r3.shadowCompatMode;
        if (r4 != 1) goto L5;
        return false;
    L5:
        if (r3.shadowCompatRadius > 0) goto L7;
        return false;
    L7:
        if (r4 != 2) goto L9;
    L10:
        return true;
    L9:
        if (requiresCompatShadow() == true) goto L10;
        return false;
    }

    private boolean hasFill() {
        Paint.Style r3 = this.drawableState.paintStyle;
        if (r3 != Paint.Style.FILL_AND_STROKE) goto L5;
        return true;
    L5:
        if (r3 == Paint.Style.FILL) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean hasStroke() {
        Paint.Style r3 = this.drawableState.paintStyle;
        if (r3 == Paint.Style.FILL_AND_STROKE) goto L7;
        if (r3 == Paint.Style.STROKE) goto L7;
        return false;
    L7:
        if (this.strokePaint.getStrokeWidth() <= 0.0f) goto L12;
        return true;
    L12:
        return false;
    }

    private void invalidateSelfIgnoreShape() {
        super.invalidateSelf();
    }

    private void maybeDrawCompatShadow(@NonNull Canvas r7) {
        if (hasCompatShadow() == true) goto L5;
        return;
    L5:
        r7.save();
        prepareCanvasForShadow(r7);
        if (this.shadowBitmapDrawingEnable == true) goto L9;
        drawCompatShadow(r7);
        r7.restore();
        return;
    L9:
        int r3 = (int) (this.pathBounds.width() - getBounds().width());
        int r4 = (int) (this.pathBounds.height() - getBounds().height());
        if (r3 < 0) goto L15;
        if (r4 < 0) goto L15;
        Bitmap r5 = Bitmap.createBitmap((((int) this.pathBounds.width()) + (this.drawableState.shadowCompatRadius * 2)) + r3, (((int) this.pathBounds.height()) + (this.drawableState.shadowCompatRadius * 2)) + r4, Bitmap.Config.ARGB_8888);
        Canvas r6 = new Canvas(r5);
        float r8 = (getBounds().left - this.drawableState.shadowCompatRadius) - r3;
        float r9 = (getBounds().top - this.drawableState.shadowCompatRadius) - r4;
        r6.translate(-r8, -r9);
        drawCompatShadow(r6);
        r7.drawBitmap(r5, r8, r9, null);
        r5.recycle();
        r7.restore();
        return;
    L15:
        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
    }

    private static int modulateAlpha(int r3, int r4) {
        return (r3 * (r4 + (r4 >>> 7))) >>> 8;
    }

    private void prepareCanvasForShadow(@NonNull Canvas r3) {
        r3.translate(getShadowOffsetX(), getShadowOffsetY());
    }

    private boolean updateColorsForState(int[] r5) {
        if (this.drawableState.fillColor == null) goto L7;
        int r3 = this.fillPaint.getColor();
        int r4 = this.drawableState.fillColor.getColorForState(r5, r3);
        if (r3 == r4) goto L7;
        this.fillPaint.setColor(r4);
        boolean r6 = true;
    L9:
        if (this.drawableState.strokeColor == null) goto L14;
        int r7 = this.strokePaint.getColor();
        int r8 = this.drawableState.strokeColor.getColorForState(r5, r7);
        if (r7 == r8) goto L14;
        this.strokePaint.setColor(r8);
        return true;
    L14:
        return r6;
    L7:
        r6 = false;
        goto L9
    }

    private boolean updateTintFilter() {
        PorterDuffColorFilter r3 = this.tintFilter;
        PorterDuffColorFilter r4 = this.strokeTintFilter;
        MaterialShapeDrawableState r5 = this.drawableState;
        this.tintFilter = calculateTintFilter(r5.tintList, r5.tintMode, this.fillPaint, true);
        MaterialShapeDrawableState r6 = this.drawableState;
        this.strokeTintFilter = calculateTintFilter(r6.strokeTintList, r6.tintMode, this.strokePaint, false);
        MaterialShapeDrawableState r7 = this.drawableState;
        if (r7.useTintColorForShadow == false) goto L6;
        this.shadowRenderer.setShadowColor(r7.tintList.getColorForState(getState(), 0));
    L6:
        if (ObjectsCompat.equals(r3, this.tintFilter) == true) goto L8;
    L11:
        return true;
    L8:
        if (ObjectsCompat.equals(r4, this.strokeTintFilter) == false) goto L11;
        return false;
    }

    private void updateZ() {
        float r3 = getZ();
        this.drawableState.shadowCompatRadius = (int) Math.ceil(0.75f * r3);
        this.drawableState.shadowCompatOffset = (int) Math.ceil(r3 * SHADOW_OFFSET_MULTIPLIER);
        updateTintFilter();
        invalidateSelfIgnoreShape();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected final void calculatePathForSize(@NonNull RectF r7, @NonNull Path r8) {
        ShapeAppearancePathProvider r3 = this.pathProvider;
        MaterialShapeDrawableState r4 = this.drawableState;
        r3.calculatePath(r4.shapeAppearanceModel, r4.interpolation, r7, this.pathShadowListener, r8);
    }

    @ColorInt
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected int compositeElevationOverlayIfNeeded(@ColorInt int r3) {
        float r4 = getZ() + getParentAbsoluteElevation();
        ElevationOverlayProvider r5 = this.drawableState.elevationOverlayProvider;
        if (r5 != null) goto L5;
        return r3;
    L5:
        return r5.compositeOverlayIfNeeded(r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r5) {
        this.fillPaint.setColorFilter(this.tintFilter);
        int r3 = this.fillPaint.getAlpha();
        this.fillPaint.setAlpha(modulateAlpha(r3, this.drawableState.alpha));
        this.strokePaint.setColorFilter(this.strokeTintFilter);
        this.strokePaint.setStrokeWidth(this.drawableState.strokeWidth);
        int r4 = this.strokePaint.getAlpha();
        this.strokePaint.setAlpha(modulateAlpha(r4, this.drawableState.alpha));
        if (this.pathDirty == false) goto L5;
        calculateStrokePath();
        calculatePath(getBoundsAsRectF(), this.path);
        this.pathDirty = false;
    L5:
        maybeDrawCompatShadow(r5);
        if (hasFill() == false) goto L9;
        drawFillShape(r5);
    L9:
        if (hasStroke() == false) goto L11;
        drawStrokeShape(r5);
    L11:
        this.fillPaint.setAlpha(r3);
        this.strokePaint.setAlpha(r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected void drawShape(@NonNull Canvas r8, @NonNull Paint r9, @NonNull Path r10, @NonNull RectF r11) {
        drawShape(r8, r9, r10, this.drawableState.shapeAppearanceModel, r11);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected void drawStrokeShape(@NonNull Canvas r7) {
        drawShape(r7, this.strokePaint, this.pathInsetByStroke, this.strokeShapeAppearance, getBoundsInsetByStroke());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.drawableState.alpha;
    }

    public float getBottomLeftCornerResolvedSize() {
        return this.drawableState.shapeAppearanceModel.getBottomLeftCornerSize().getCornerSize(getBoundsAsRectF());
    }

    public float getBottomRightCornerResolvedSize() {
        return this.drawableState.shapeAppearanceModel.getBottomRightCornerSize().getCornerSize(getBoundsAsRectF());
    }

    @NonNull
    protected RectF getBoundsAsRectF() {
        this.rectF.set(getBounds());
        return this.rectF;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.drawableState;
    }

    public float getElevation() {
        return this.drawableState.elevation;
    }

    @Nullable
    public ColorStateList getFillColor() {
        return this.drawableState.fillColor;
    }

    public float getInterpolation() {
        return this.drawableState.interpolation;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline r3) {
        if (this.drawableState.shadowCompatMode != 2) goto L6;
        return;
    L6:
        if (isRoundRect() == false) goto L9;
        float r4 = getTopLeftCornerResolvedSize() * this.drawableState.interpolation;
        r3.setRoundRect(getBounds(), r4);
        return;
    L9:
        calculatePath(getBoundsAsRectF(), this.path);
        DrawableUtils.setOutlineToPath(r3, this.path);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect r3) {
        Rect r4 = this.drawableState.padding;
        if (r4 == null) goto L7;
        r3.set(r4);
        return true;
    L7:
        return super.getPadding(r3);
    }

    public Paint.Style getPaintStyle() {
        return this.drawableState.paintStyle;
    }

    public float getParentAbsoluteElevation() {
        return this.drawableState.parentAbsoluteElevation;
    }

    @Deprecated
    public void getPathForSize(int r3, int r4, @NonNull Path r5) {
        calculatePathForSize(new RectF(0.0f, 0.0f, r3, r4), r5);
    }

    @ColorInt
    public int getResolvedTintColor() {
        return this.resolvedTintColor;
    }

    public float getScale() {
        return this.drawableState.scale;
    }

    public int getShadowCompatRotation() {
        return this.drawableState.shadowCompatRotation;
    }

    public int getShadowCompatibilityMode() {
        return this.drawableState.shadowCompatMode;
    }

    @Deprecated
    public int getShadowElevation() {
        return (int) getElevation();
    }

    public int getShadowOffsetX() {
        MaterialShapeDrawableState r3 = this.drawableState;
        return (int) (((double) r3.shadowCompatOffset) * Math.sin(Math.toRadians(r3.shadowCompatRotation)));
    }

    public int getShadowOffsetY() {
        MaterialShapeDrawableState r3 = this.drawableState;
        return (int) (((double) r3.shadowCompatOffset) * Math.cos(Math.toRadians(r3.shadowCompatRotation)));
    }

    public int getShadowRadius() {
        return this.drawableState.shadowCompatRadius;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getShadowVerticalOffset() {
        return this.drawableState.shadowCompatOffset;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.drawableState.shapeAppearanceModel;
    }

    @Nullable
    @Deprecated
    public ShapePathModel getShapedViewModel() {
        ShapeAppearanceModel r3 = getShapeAppearanceModel();
        if ((r3 instanceof ShapePathModel) == true) goto L5;
        return null;
    L5:
        return (ShapePathModel) r3;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.drawableState.strokeColor;
    }

    @Nullable
    public ColorStateList getStrokeTintList() {
        return this.drawableState.strokeTintList;
    }

    public float getStrokeWidth() {
        return this.drawableState.strokeWidth;
    }

    @Nullable
    public ColorStateList getTintList() {
        return this.drawableState.tintList;
    }

    public float getTopLeftCornerResolvedSize() {
        return this.drawableState.shapeAppearanceModel.getTopLeftCornerSize().getCornerSize(getBoundsAsRectF());
    }

    public float getTopRightCornerResolvedSize() {
        return this.drawableState.shapeAppearanceModel.getTopRightCornerSize().getCornerSize(getBoundsAsRectF());
    }

    public float getTranslationZ() {
        return this.drawableState.translationZ;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect r3 = getBounds();
        this.transparentRegion.set(r3);
        calculatePath(getBoundsAsRectF(), this.path);
        this.scratchRegion.setPath(this.path, this.transparentRegion);
        this.transparentRegion.op(this.scratchRegion, Region.Op.DIFFERENCE);
        return this.transparentRegion;
    }

    public float getZ() {
        return getElevation() + getTranslationZ();
    }

    public void initializeElevationOverlay(Context r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        r4.elevationOverlayProvider = new ElevationOverlayProvider(r3);
        updateZ();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.pathDirty = true;
        super.invalidateSelf();
    }

    public boolean isElevationOverlayEnabled() {
        ElevationOverlayProvider r3 = this.drawableState.elevationOverlayProvider;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isThemeElevationOverlayEnabled() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isElevationOverlayInitialized() {
        if (this.drawableState.elevationOverlayProvider == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isPointInTransparentRegion(int r3, int r4) {
        return getTransparentRegion().contains(r3, r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isRoundRect() {
        return this.drawableState.shapeAppearanceModel.isRoundRect(getBoundsAsRectF());
    }

    @Deprecated
    public boolean isShadowEnabled() {
        int r3 = this.drawableState.shadowCompatMode;
        if (r3 != 0) goto L5;
        return true;
    L5:
        if (r3 == 2) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful() == true) goto L23;
        ColorStateList r3 = this.drawableState.tintList;
        if (r3 != null) goto L7;
    L8:
        ColorStateList r4 = this.drawableState.strokeTintList;
        if (r4 != null) goto L11;
    L12:
        ColorStateList r5 = this.drawableState.strokeColor;
        if (r5 != null) goto L15;
    L16:
        ColorStateList r6 = this.drawableState.fillColor;
        if (r6 != null) goto L19;
        return false;
    L19:
        if (r6.isStateful() == true) goto L29;
        return false;
    L29:
        return true;
    L15:
        if (r5.isStateful() == false) goto L16;
        return true;
    L11:
        if (r4.isStateful() == false) goto L12;
        return true;
    L7:
        if (r3.isStateful() == false) goto L8;
        return true;
    L23:
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.drawableState = new MaterialShapeDrawableState(this.drawableState);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        this.pathDirty = true;
        super.onBoundsChange(r3);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    protected boolean onStateChange(int[] r3) {
        boolean r4 = updateColorsForState(r3);
        boolean r5 = updateTintFilter();
        if (r4 == true) goto L7;
        if (r5 == true) goto L7;
        boolean r6 = false;
    L8:
        if (r6 == false) goto L10;
        invalidateSelf();
    L10:
        return r6;
    L7:
        r6 = true;
        goto L8
    }

    public boolean requiresCompatShadow() {
        int r3 = Build.VERSION.SDK_INT;
        if (isRoundRect() == false) goto L5;
        return false;
    L5:
        if (this.path.isConvex() == false) goto L7;
        return false;
    L7:
        if (r3 >= 29) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.alpha == r3) goto L6;
        r4.alpha = r3;
        invalidateSelfIgnoreShape();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter r3) {
        this.drawableState.colorFilter = r3;
        invalidateSelfIgnoreShape();
    }

    public void setCornerSize(float r3) {
        setShapeAppearanceModel(this.drawableState.shapeAppearanceModel.withCornerSize(r3));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setEdgeIntersectionCheckEnable(boolean r3) {
        this.pathProvider.setEdgeIntersectionCheckEnable(r3);
    }

    public void setElevation(float r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.elevation == r3) goto L6;
        r4.elevation = r3;
        updateZ();
        return;
    }

    public void setFillColor(@Nullable ColorStateList r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.fillColor == r3) goto L6;
        r4.fillColor = r3;
        onStateChange(getState());
        return;
    }

    public void setInterpolation(float r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.interpolation == r3) goto L6;
        r4.interpolation = r3;
        this.pathDirty = true;
        invalidateSelf();
        return;
    }

    public void setPadding(int r3, int r4, int r5, int r6) {
        MaterialShapeDrawableState r7 = this.drawableState;
        if (r7.padding != null) goto L5;
        r7.padding = new Rect();
    L5:
        this.drawableState.padding.set(r3, r4, r5, r6);
        invalidateSelf();
    }

    public void setPaintStyle(Paint.Style r3) {
        this.drawableState.paintStyle = r3;
        invalidateSelfIgnoreShape();
    }

    public void setParentAbsoluteElevation(float r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.parentAbsoluteElevation == r3) goto L6;
        r4.parentAbsoluteElevation = r3;
        updateZ();
        return;
    }

    public void setScale(float r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.scale == r3) goto L6;
        r4.scale = r3;
        invalidateSelf();
        return;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setShadowBitmapDrawingEnable(boolean r3) {
        this.shadowBitmapDrawingEnable = r3;
    }

    public void setShadowColor(int r3) {
        this.shadowRenderer.setShadowColor(r3);
        this.drawableState.useTintColorForShadow = false;
        invalidateSelfIgnoreShape();
    }

    public void setShadowCompatRotation(int r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.shadowCompatRotation == r3) goto L6;
        r4.shadowCompatRotation = r3;
        invalidateSelfIgnoreShape();
        return;
    }

    public void setShadowCompatibilityMode(int r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.shadowCompatMode == r3) goto L6;
        r4.shadowCompatMode = r3;
        invalidateSelfIgnoreShape();
        return;
    }

    @Deprecated
    public void setShadowElevation(int r3) {
        setElevation(r3);
    }

    @Deprecated
    public void setShadowEnabled(boolean r3) {
        setShadowCompatibilityMode(!r3 ? 1 : 0);
    }

    @Deprecated
    public void setShadowRadius(int r3) {
        this.drawableState.shadowCompatRadius = r3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setShadowVerticalOffset(int r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.shadowCompatOffset == r3) goto L6;
        r4.shadowCompatOffset = r3;
        invalidateSelfIgnoreShape();
        return;
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel r3) {
        this.drawableState.shapeAppearanceModel = r3;
        invalidateSelf();
    }

    @Deprecated
    public void setShapedViewModel(@NonNull ShapePathModel r3) {
        setShapeAppearanceModel(r3);
    }

    public void setStroke(float r3, @ColorInt int r4) {
        setStrokeWidth(r3);
        setStrokeColor(ColorStateList.valueOf(r4));
    }

    public void setStrokeColor(@Nullable ColorStateList r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.strokeColor == r3) goto L6;
        r4.strokeColor = r3;
        onStateChange(getState());
        return;
    }

    public void setStrokeTint(ColorStateList r3) {
        this.drawableState.strokeTintList = r3;
        updateTintFilter();
        invalidateSelfIgnoreShape();
    }

    public void setStrokeWidth(float r3) {
        this.drawableState.strokeWidth = r3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(@ColorInt int r3) {
        setTintList(ColorStateList.valueOf(r3));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(@Nullable ColorStateList r3) {
        this.drawableState.tintList = r3;
        updateTintFilter();
        invalidateSelfIgnoreShape();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@Nullable PorterDuff.Mode r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.tintMode == r3) goto L6;
        r4.tintMode = r3;
        updateTintFilter();
        invalidateSelfIgnoreShape();
        return;
    }

    public void setTranslationZ(float r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.translationZ == r3) goto L6;
        r4.translationZ = r3;
        updateZ();
        return;
    }

    public void setUseTintColorForShadow(boolean r3) {
        MaterialShapeDrawableState r4 = this.drawableState;
        if (r4.useTintColorForShadow == r3) goto L6;
        r4.useTintColorForShadow = r3;
        invalidateSelf();
        return;
    }

    public void setZ(float r3) {
        setTranslationZ(r3 - getElevation());
    }

    public MaterialShapeDrawable(@NonNull Context r3, @Nullable AttributeSet r4, @AttrRes int r5, @StyleRes int r6) {
        this(ShapeAppearanceModel.builder(r3, r4, r5, r6).build());
    }

    @NonNull
    public static MaterialShapeDrawable createWithElevationOverlay(@NonNull Context r3, float r4) {
        return createWithElevationOverlay(r3, r4, null);
    }

    private void drawShape(@NonNull Canvas r3, @NonNull Paint r4, @NonNull Path r5, @NonNull ShapeAppearanceModel r6, @NonNull RectF r7) {
        if (r6.isRoundRect(r7) == false) goto L6;
        float r8 = r6.getTopRightCornerSize().getCornerSize(r7) * this.drawableState.interpolation;
        r3.drawRoundRect(r7, r8, r8, r4);
        return;
    L6:
        r3.drawPath(r5, r4);
    }

    public void setCornerSize(@NonNull CornerSize r3) {
        setShapeAppearanceModel(this.drawableState.shapeAppearanceModel.withCornerSize(r3));
    }

    @Deprecated
    public MaterialShapeDrawable(@NonNull ShapePathModel r3) {
        this(r3);
    }

    @NonNull
    public static MaterialShapeDrawable createWithElevationOverlay(@NonNull Context r3, float r4, @Nullable ColorStateList r5) {
        if (r5 != null) goto L4;
        r5 = ColorStateList.valueOf(MaterialColors.getColor(r3, R.attr.colorSurface, MaterialShapeDrawable.class.getSimpleName()));
    L4:
        MaterialShapeDrawable r6 = new MaterialShapeDrawable();
        r6.initializeElevationOverlay(r3);
        r6.setFillColor(r5);
        r6.setElevation(r4);
        return r6;
    }

    public void setStroke(float r3, @Nullable ColorStateList r4) {
        setStrokeWidth(r3);
        setStrokeColor(r4);
    }

    public MaterialShapeDrawable(@NonNull ShapeAppearanceModel r3) {
        this(new MaterialShapeDrawableState(r3, null));
    }

    public void setStrokeTint(@ColorInt int r3) {
        setStrokeTint(ColorStateList.valueOf(r3));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected MaterialShapeDrawable(@NonNull MaterialShapeDrawableState r6) {
        this.cornerShadowOperation = new ShapePath.ShadowCompatOperation[4];
        this.edgeShadowOperation = new ShapePath.ShadowCompatOperation[4];
        this.containsIncompatibleShadowOp = new BitSet(8);
        this.matrix = new Matrix();
        this.path = new Path();
        this.pathInsetByStroke = new Path();
        this.rectF = new RectF();
        this.insetRectF = new RectF();
        this.transparentRegion = new Region();
        this.scratchRegion = new Region();
        Paint r3 = new Paint(1);
        this.fillPaint = r3;
        Paint r4 = new Paint(1);
        this.strokePaint = r4;
        this.shadowRenderer = new ShadowRenderer();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L5;
        ShapeAppearancePathProvider r5 = ShapeAppearancePathProvider.getInstance();
    L6:
        this.pathProvider = r5;
        this.pathBounds = new RectF();
        this.shadowBitmapDrawingEnable = true;
        this.drawableState = r6;
        r4.setStyle(Paint.Style.STROKE);
        r3.setStyle(Paint.Style.FILL);
        updateTintFilter();
        updateColorsForState(getState());
        this.pathShadowListener = new AnonymousClass1(this);
        return;
    L5:
        r5 = new ShapeAppearancePathProvider();
        goto L6
    }
}
