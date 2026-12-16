package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.google.android.material.math.MathUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class CircularRevealHelper {
    public static final int BITMAP_SHADER = 0;
    public static final int CLIP_PATH = 1;
    private static final boolean DEBUG = false;
    public static final int REVEAL_ANIMATOR = 2;
    public static final int STRATEGY = 0;
    private boolean buildingCircularRevealCache;
    private Paint debugPaint;
    private final Delegate delegate;
    private boolean hasCircularRevealCache;

    @Nullable
    private Drawable overlayDrawable;

    @Nullable
    private CircularRevealWidget.RevealInfo revealInfo;

    @NonNull
    private final Paint revealPaint;

    @NonNull
    private final Path revealPath;

    @NonNull
    private final Paint scrimPaint;

    @NonNull
    private final View view;

    public interface Delegate {
        void actualDraw(Canvas r3);

        boolean actualIsOpaque();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Strategy {
    }

    static {
        STRATEGY = 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CircularRevealHelper(Delegate r3) {
        this.delegate = r3;
        View r4 = (View) r3;
        this.view = r4;
        r4.setWillNotDraw(false);
        this.revealPath = new Path();
        this.revealPaint = new Paint(7);
        Paint r5 = new Paint(1);
        this.scrimPaint = r5;
        r5.setColor(0);
    }

    private void drawDebugCircle(@NonNull Canvas r4, int r5, float r6) {
        this.debugPaint.setColor(r5);
        this.debugPaint.setStrokeWidth(r6);
        CircularRevealWidget.RevealInfo r7 = this.revealInfo;
        r4.drawCircle(r7.centerX, r7.centerY, r7.radius - (r6 / 2.0f), this.debugPaint);
    }

    private void drawDebugMode(@NonNull Canvas r5) {
        this.delegate.actualDraw(r5);
        if (shouldDrawScrim() == false) goto L6;
        CircularRevealWidget.RevealInfo r3 = this.revealInfo;
        r5.drawCircle(r3.centerX, r3.centerY, r3.radius, this.scrimPaint);
    L6:
        if (shouldDrawCircularReveal() == false) goto L8;
        drawDebugCircle(r5, ViewCompat.MEASURED_STATE_MASK, 10.0f);
        drawDebugCircle(r5, SupportMenu.CATEGORY_MASK, 5.0f);
    L8:
        drawOverlayDrawable(r5);
    }

    private void drawOverlayDrawable(@NonNull Canvas r5) {
        if (shouldDrawOverlayDrawable() == false) goto L6;
        Rect r3 = this.overlayDrawable.getBounds();
        float r4 = this.revealInfo.centerX - (r3.width() / 2.0f);
        float r6 = this.revealInfo.centerY - (r3.height() / 2.0f);
        r5.translate(r4, r6);
        this.overlayDrawable.draw(r5);
        r5.translate(-r4, -r6);
        return;
    }

    private float getDistanceToFurthestCorner(@NonNull CircularRevealWidget.RevealInfo r7) {
        return MathUtils.distanceToFurthestCorner(r7.centerX, r7.centerY, 0.0f, 0.0f, this.view.getWidth(), this.view.getHeight());
    }

    private void invalidateRevealInfo() {
        if (STRATEGY != 1) goto L7;
        this.revealPath.rewind();
        CircularRevealWidget.RevealInfo r3 = this.revealInfo;
        if (r3 == null) goto L7;
        this.revealPath.addCircle(r3.centerX, r3.centerY, r3.radius, Path.Direction.CW);
    L7:
        this.view.invalidate();
    }

    private boolean shouldDrawCircularReveal() {
        CircularRevealWidget.RevealInfo r3 = this.revealInfo;
        if (r3 != null) goto L5;
    L8:
        boolean r4 = true;
    L10:
        if (STRATEGY != 0) goto L17;
        if (r4 == false) goto L13;
    L15:
        return false;
    L13:
        if (this.hasCircularRevealCache == false) goto L15;
        return true;
    L17:
        return !r4;
    L5:
        if (r3.isInvalid() == true) goto L8;
        r4 = false;
        goto L10
    }

    private boolean shouldDrawOverlayDrawable() {
        if (this.buildingCircularRevealCache == false) goto L5;
        return false;
    L5:
        if (this.overlayDrawable != null) goto L7;
        return false;
    L7:
        if (this.revealInfo == null) goto L13;
        return true;
    L13:
        return false;
    }

    private boolean shouldDrawScrim() {
        if (this.buildingCircularRevealCache == false) goto L5;
        return false;
    L5:
        if (Color.alpha(this.scrimPaint.getColor()) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    public void buildCircularRevealCache() {
        if (STRATEGY != 0) goto L15;
        this.buildingCircularRevealCache = true;
        this.hasCircularRevealCache = false;
        this.view.buildDrawingCache();
        Bitmap r3 = this.view.getDrawingCache();
        if (r3 == null) goto L7;
    L11:
        if (r3 == null) goto L13;
        Paint r4 = this.revealPaint;
        Shader.TileMode r5 = Shader.TileMode.CLAMP;
        r4.setShader(new BitmapShader(r3, r5, r5));
    L13:
        this.buildingCircularRevealCache = false;
        this.hasCircularRevealCache = true;
        return;
    L7:
        if (this.view.getWidth() == 0) goto L11;
        if (this.view.getHeight() == 0) goto L11;
        r3 = Bitmap.createBitmap(this.view.getWidth(), this.view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas r6 = new Canvas(r3);
        this.view.draw(r6);
        goto L11
    }

    public void destroyCircularRevealCache() {
        if (STRATEGY != 0) goto L6;
        this.hasCircularRevealCache = false;
        this.view.destroyDrawingCache();
        this.revealPaint.setShader(null);
        this.view.invalidate();
        return;
    }

    public void draw(@NonNull Canvas r14) {
        if (shouldDrawCircularReveal() == false) goto L23;
        int r3 = STRATEGY;
        if (r3 != 0) goto L7;
        Canvas r7 = r14;
        CircularRevealWidget.RevealInfo r15 = this.revealInfo;
        r7.drawCircle(r15.centerX, r15.centerY, r15.radius, this.revealPaint);
        if (shouldDrawScrim() == false) goto L26;
        CircularRevealWidget.RevealInfo r16 = this.revealInfo;
        r7.drawCircle(r16.centerX, r16.centerY, r16.radius, this.scrimPaint);
    L26:
        drawOverlayDrawable(r7);
        return;
    L7:
        if (r3 != 1) goto L9;
        r7 = r14;
        int r17 = r7.save();
        r7.clipPath(this.revealPath);
        this.delegate.actualDraw(r7);
        if (shouldDrawScrim() == false) goto L19;
        r7.drawRect(0.0f, 0.0f, this.view.getWidth(), this.view.getHeight(), this.scrimPaint);
    L19:
        r7.restoreToCount(r17);
        goto L26
    L9:
        if (r3 != 2) goto L15;
        this.delegate.actualDraw(r14);
        if (shouldDrawScrim() == false) goto L13;
        r14.drawRect(0.0f, 0.0f, this.view.getWidth(), this.view.getHeight(), this.scrimPaint);
        r7 = r14;
        goto L26
    L13:
        r7 = r14;
        goto L26
    L15:
        throw new IllegalStateException("Unsupported strategy " + r3);
    L23:
        r7 = r14;
        this.delegate.actualDraw(r7);
        if (shouldDrawScrim() == false) goto L26;
        r7.drawRect(0.0f, 0.0f, this.view.getWidth(), this.view.getHeight(), this.scrimPaint);
        goto L26
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.overlayDrawable;
    }

    @ColorInt
    public int getCircularRevealScrimColor() {
        return this.scrimPaint.getColor();
    }

    @Nullable
    public CircularRevealWidget.RevealInfo getRevealInfo() {
        CircularRevealWidget.RevealInfo r3 = this.revealInfo;
        if (r3 != null) goto L6;
        return null;
    L6:
        CircularRevealWidget.RevealInfo r4 = new CircularRevealWidget.RevealInfo(r3);
        if (r4.isInvalid() == false) goto L9;
        r4.radius = getDistanceToFurthestCorner(r4);
    L9:
        return r4;
    }

    public boolean isOpaque() {
        if (this.delegate.actualIsOpaque() == true) goto L5;
        return false;
    L5:
        if (shouldDrawCircularReveal() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public void setCircularRevealOverlayDrawable(@Nullable Drawable r3) {
        this.overlayDrawable = r3;
        this.view.invalidate();
    }

    public void setCircularRevealScrimColor(@ColorInt int r3) {
        this.scrimPaint.setColor(r3);
        this.view.invalidate();
    }

    public void setRevealInfo(@Nullable CircularRevealWidget.RevealInfo r3) {
        if (r3 != null) goto L4;
        this.revealInfo = null;
    L11:
        invalidateRevealInfo();
        return;
    L4:
        CircularRevealWidget.RevealInfo r4 = this.revealInfo;
        if (r4 != null) goto L7;
        this.revealInfo = new CircularRevealWidget.RevealInfo(r3);
    L9:
        if (MathUtils.geq(r3.radius, getDistanceToFurthestCorner(r3), 1.0E-4f) == false) goto L11;
        this.revealInfo.radius = Float.MAX_VALUE;
        goto L11
    L7:
        r4.set(r3);
        goto L9
    }
}
