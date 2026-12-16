package com.google.android.material.shadow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ShadowRenderer {
    private static final int COLOR_ALPHA_END = 0;
    private static final int COLOR_ALPHA_MIDDLE = 20;
    private static final int COLOR_ALPHA_START = 68;
    private static final int[] cornerColors = null;
    private static final float[] cornerPositions = null;
    private static final int[] edgeColors = null;
    private static final float[] edgePositions = null;

    @NonNull
    private final Paint cornerShadowPaint;

    @NonNull
    private final Paint edgeShadowPaint;
    private final Path scratch;
    private int shadowEndColor;
    private int shadowMiddleColor;

    @NonNull
    private final Paint shadowPaint;
    private int shadowStartColor;
    private final Paint transparentPaint;

    static {
        edgeColors = new int[3];
        edgePositions = new float[]{0.0f, 0.5f, 1.0f};
        cornerColors = new int[4];
        cornerPositions = new float[]{0.0f, 0.0f, 0.5f, 1.0f};
    }

    public ShadowRenderer() {
        this(ViewCompat.MEASURED_STATE_MASK);
    }

    public void drawCornerShadow(@NonNull Canvas r21, @Nullable Matrix r22, @NonNull RectF r23, int r24, float r25, float r26) {
        if (r26 >= 0.0f) goto L5;
        boolean r6 = true;
    L6:
        Path r9 = this.scratch;
        if (r6 == false) goto L9;
        int[] r12 = cornerColors;
        r12[0] = 0;
        r12[1] = this.shadowEndColor;
        r12[2] = this.shadowMiddleColor;
        r12[3] = this.shadowStartColor;
        float r13 = r25;
    L10:
        float r16 = r23.width() / 2.0f;
        if (r16 > 0.0f) goto L13;
        return;
    L13:
        float r3 = 1.0f - (r24 / r16);
        float[] r18 = cornerPositions;
        r18[1] = r3;
        r18[2] = ((1.0f - r3) / 2.0f) + r3;
        this.cornerShadowPaint.setShader(new RadialGradient(r23.centerX(), r23.centerY(), r16, cornerColors, r18, Shader.TileMode.CLAMP));
        r21.save();
        r21.concat(r22);
        r21.scale(1.0f, r23.height() / r23.width());
        if (r6 == true) goto L16;
        r21.clipPath(r9, Region.Op.DIFFERENCE);
        r21.drawPath(r9, this.transparentPaint);
    L16:
        r21.drawArc(r23, r13, r26, true, this.cornerShadowPaint);
        r21.restore();
        return;
    L9:
        r9.rewind();
        r9.moveTo(r23.centerX(), r23.centerY());
        r13 = r25;
        r9.arcTo(r23, r13, r26);
        r9.close();
        float r14 = -r24;
        r23.inset(r14, r14);
        int[] r15 = cornerColors;
        r15[0] = 0;
        r15[1] = this.shadowStartColor;
        r15[2] = this.shadowMiddleColor;
        r15[3] = this.shadowEndColor;
        goto L10
    L5:
        r6 = false;
        goto L6
    }

    public void drawEdgeShadow(@NonNull Canvas r10, @Nullable Matrix r11, @NonNull RectF r12, int r13) {
        r12.bottom += r13;
        r12.offset(0.0f, -r13);
        int[] r6 = edgeColors;
        r6[0] = this.shadowEndColor;
        r6[1] = this.shadowMiddleColor;
        r6[2] = this.shadowStartColor;
        Paint r14 = this.edgeShadowPaint;
        float r3 = r12.left;
        r14.setShader(new LinearGradient(r3, r12.top, r3, r12.bottom, r6, edgePositions, Shader.TileMode.CLAMP));
        r10.save();
        r10.concat(r11);
        r10.drawRect(r12, this.edgeShadowPaint);
        r10.restore();
    }

    public void drawInnerCornerShadow(@NonNull Canvas r8, @Nullable Matrix r9, @NonNull RectF r10, int r11, float r12, float r13, @NonNull float[] r14) {
        if (r13 <= 0.0f) goto L5;
        r12 = r12 + r13;
        r13 = -r13;
    L5:
        float r5 = r12;
        float r6 = r13;
        drawCornerShadow(r8, r9, r10, r11, r5, r6);
        Path r15 = this.scratch;
        r15.rewind();
        r15.moveTo(r14[0], r14[1]);
        r15.arcTo(r10, r5, r6);
        r15.close();
        r8.save();
        r8.concat(r9);
        r8.scale(1.0f, r10.height() / r10.width());
        r8.drawPath(r15, this.transparentPaint);
        r8.drawPath(r15, this.shadowPaint);
        r8.restore();
    }

    @NonNull
    public Paint getShadowPaint() {
        return this.shadowPaint;
    }

    public void setShadowColor(int r3) {
        this.shadowStartColor = ColorUtils.setAlphaComponent(r3, 68);
        this.shadowMiddleColor = ColorUtils.setAlphaComponent(r3, 20);
        this.shadowEndColor = ColorUtils.setAlphaComponent(r3, 0);
        this.shadowPaint.setColor(this.shadowStartColor);
    }

    public ShadowRenderer(int r3) {
        this.scratch = new Path();
        Paint r4 = new Paint();
        this.transparentPaint = r4;
        this.shadowPaint = new Paint();
        setShadowColor(r3);
        r4.setColor(0);
        Paint r5 = new Paint(4);
        this.cornerShadowPaint = r5;
        r5.setStyle(Paint.Style.FILL);
        this.edgeShadowPaint = new Paint(r5);
    }
}
