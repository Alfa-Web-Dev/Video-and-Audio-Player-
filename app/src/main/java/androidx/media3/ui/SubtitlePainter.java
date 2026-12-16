package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
final class SubtitlePainter {
    private static final float INNER_PADDING_RATIO = 0.125f;
    private static final String TAG = "SubtitlePainter";
    private int backgroundColor;
    private final Paint bitmapPaint;
    private Rect bitmapRect;
    private float bottomPaddingFraction;

    @Nullable
    private Bitmap cueBitmap;
    private float cueBitmapHeight;
    private float cueLine;
    private int cueLineAnchor;
    private int cueLineType;
    private float cuePosition;
    private int cuePositionAnchor;
    private float cueSize;

    @Nullable
    private CharSequence cueText;

    @Nullable
    private Layout.Alignment cueTextAlignment;
    private float cueTextSizePx;
    private float defaultTextSizePx;
    private int edgeColor;
    private StaticLayout edgeLayout;
    private int edgeType;
    private int foregroundColor;
    private final float outlineWidth;
    private int parentBottom;
    private int parentLeft;
    private int parentRight;
    private int parentTop;
    private final float shadowOffset;
    private final float shadowRadius;
    private final float spacingAdd;
    private final float spacingMult;
    private StaticLayout textLayout;
    private int textLeft;
    private int textPaddingX;
    private final TextPaint textPaint;
    private int textTop;
    private int windowColor;
    private final Paint windowPaint;

    public SubtitlePainter(Context r4) {
        TypedArray r3 = r4.obtainStyledAttributes(null, new int[]{android.R.attr.lineSpacingExtra, android.R.attr.lineSpacingMultiplier}, 0, 0);
        this.spacingAdd = r3.getDimensionPixelSize(0, 0);
        this.spacingMult = r3.getFloat(1, 1.0f);
        r3.recycle();
        float r5 = Math.round((r4.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.outlineWidth = r5;
        this.shadowRadius = r5;
        this.shadowOffset = r5;
        TextPaint r6 = new TextPaint();
        this.textPaint = r6;
        r6.setAntiAlias(true);
        r6.setSubpixelText(true);
        Paint r7 = new Paint();
        this.windowPaint = r7;
        r7.setAntiAlias(true);
        r7.setStyle(Paint.Style.FILL);
        Paint r8 = new Paint();
        this.bitmapPaint = r8;
        r8.setAntiAlias(true);
        r8.setFilterBitmap(true);
    }

    private static boolean areCharSequencesEqual(@Nullable CharSequence r3, @Nullable CharSequence r4) {
        if (r3 == r4) goto L9;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals(r4) == true) goto L12;
        return false;
    L12:
        return true;
    L9:
        return true;
    }

    @RequiresNonNull
    private void drawBitmapLayout(Canvas r5) {
        r5.drawBitmap(this.cueBitmap, null, this.bitmapRect, this.bitmapPaint);
    }

    private void drawLayout(Canvas r3, boolean r4) {
        if (r4 == false) goto L5;
        drawTextLayout(r3);
        return;
    L5:
        Assertions.checkNotNull(this.bitmapRect);
        Assertions.checkNotNull(this.cueBitmap);
        drawBitmapLayout(r3);
    }

    private void drawTextLayout(Canvas r11) {
        StaticLayout r3 = this.textLayout;
        StaticLayout r4 = this.edgeLayout;
        if (r3 == null) goto L32;
        if (r4 == null) goto L33;
        int r5 = r11.save();
        r11.translate(this.textLeft, this.textTop);
        if (Color.alpha(this.windowColor) <= 0) goto L9;
        this.windowPaint.setColor(this.windowColor);
        Canvas r6 = r11;
        r6.drawRect(-this.textPaddingX, 0.0f, r3.getWidth() + this.textPaddingX, r3.getHeight(), this.windowPaint);
    L10:
        int r12 = this.edgeType;
        boolean r7 = true;
        if (r12 != 1) goto L14;
        this.textPaint.setStrokeJoin(Paint.Join.ROUND);
        this.textPaint.setStrokeWidth(this.outlineWidth);
        this.textPaint.setColor(this.edgeColor);
        this.textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        r4.draw(r6);
    L30:
        this.textPaint.setColor(this.foregroundColor);
        this.textPaint.setStyle(Paint.Style.FILL);
        r3.draw(r6);
        this.textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        r6.restoreToCount(r5);
        return;
    L14:
        if (r12 != 2) goto L17;
        TextPaint r13 = this.textPaint;
        float r8 = this.shadowRadius;
        float r9 = this.shadowOffset;
        r13.setShadowLayer(r8, r9, r9, this.edgeColor);
        goto L30
    L17:
        if (r12 != 3) goto L19;
    L20:
        if (r12 == 3) goto L23;
        r7 = false;
    L23:
        int r14 = -1;
        if (r7 == false) goto L26;
        int r10 = -1;
    L27:
        if (r7 == false) goto L29;
        r14 = this.edgeColor;
    L29:
        float r15 = this.shadowRadius / 2.0f;
        this.textPaint.setColor(this.foregroundColor);
        this.textPaint.setStyle(Paint.Style.FILL);
        float r16 = -r15;
        this.textPaint.setShadowLayer(this.shadowRadius, r16, r16, r10);
        r4.draw(r6);
        this.textPaint.setShadowLayer(this.shadowRadius, r15, r15, r14);
        goto L30
    L26:
        r10 = this.edgeColor;
        goto L27
    L19:
        if (r12 != 4) goto L30;
    L9:
        r6 = r11;
        goto L10
    L33:
        return;
    }

    @RequiresNonNull
    private void setupBitmapLayout() {
        Bitmap r3 = this.cueBitmap;
        int r4 = this.parentRight;
        int r5 = this.parentLeft;
        int r6 = this.parentBottom;
        int r7 = this.parentTop;
        float r8 = r4 - r5;
        float r9 = r5 + (this.cuePosition * r8);
        float r10 = r6 - r7;
        float r11 = r7 + (this.cueLine * r10);
        int r12 = Math.round(r8 * this.cueSize);
        float r13 = this.cueBitmapHeight;
        if (r13 == (-3.4028235E38f)) goto L5;
        int r14 = Math.round(r10 * r13);
    L6:
        int r15 = this.cuePositionAnchor;
        if (r15 != 2) goto L10;
        float r16 = r12;
    L9:
        r9 = r9 - r16;
    L12:
        int r17 = Math.round(r9);
        int r18 = this.cueLineAnchor;
        if (r18 != 2) goto L16;
        float r19 = r14;
    L15:
        r11 = r11 - r19;
    L18:
        int r20 = Math.round(r11);
        this.bitmapRect = new Rect(r17, r20, r12 + r17, r14 + r20);
        return;
    L16:
        if (r18 != 1) goto L18;
        r19 = r14 / 2;
        goto L15
    L10:
        if (r15 != 1) goto L12;
        r16 = r12 / 2;
        goto L9
    L5:
        r14 = Math.round(r12 * (r3.getHeight() / r3.getWidth()));
        goto L6
    }

    @RequiresNonNull
    private void setupTextLayout() {
        CharSequence r3 = this.cueText;
        if ((r3 instanceof SpannableStringBuilder) == false) goto L6;
        SpannableStringBuilder r4 = (SpannableStringBuilder) r3;
    L5:
        SpannableStringBuilder r5 = r4;
        int r6 = this.parentRight - this.parentLeft;
        int r7 = this.parentBottom - this.parentTop;
        this.textPaint.setTextSize(this.defaultTextSizePx);
        int r11 = (int) ((this.defaultTextSizePx * INNER_PADDING_RATIO) + 0.5f);
        int r12 = r11 * 2;
        int r8 = r6 - r12;
        float r9 = this.cueSize;
        float r13 = -3.4028235E38f;
        if (r9 == (-3.4028235E38f)) goto L10;
        r8 = (int) (r8 * r9);
    L10:
        int r10 = r8;
        String r14 = TAG;
        if (r10 > 0) goto L15;
        Log.w(TAG, "Skipped drawing subtitle cue (insufficient space)");
        return;
    L15:
        if (this.cueTextSizePx <= 0.0f) goto L17;
        r5.setSpan(new AbsoluteSizeSpan((int) this.cueTextSizePx), 0, r5.length(), 16711680);
    L17:
        SpannableStringBuilder r15 = new SpannableStringBuilder(r5);
        if (this.edgeType != 1) goto L22;
        ForegroundColorSpan[] r16 = (ForegroundColorSpan[]) r15.getSpans(0, r15.length(), ForegroundColorSpan.class);
        int r17 = r16.length;
        int r18 = 0;
    L20:
        if (r18 >= r17) goto L22;
        r15.removeSpan(r16[r18]);
        r18 = r18 + 1;
        r13 = r13;
    L22:
        float r19 = r13;
        if (Color.alpha(this.backgroundColor) <= 0) goto L30;
        int r20 = this.edgeType;
        if (r20 == 0) goto L29;
        if (r20 == 2) goto L29;
        r15.setSpan(new BackgroundColorSpan(this.backgroundColor), 0, r15.length(), 16711680);
    L29:
        r5.setSpan(new BackgroundColorSpan(this.backgroundColor), 0, r5.length(), 16711680);
    L30:
        Layout.Alignment r21 = this.cueTextAlignment;
        if (r21 != null) goto L33;
        r21 = Layout.Alignment.ALIGN_CENTER;
    L33:
        Layout.Alignment r22 = r21;
        StaticLayout r23 = new StaticLayout(r5, this.textPaint, r10, r22, this.spacingMult, this.spacingAdd, true);
        this.textLayout = r23;
        int r24 = r23.getHeight();
        int r25 = this.textLayout.getLineCount();
        int r26 = 0;
        int r27 = 0;
    L34:
        if (r27 >= r25) goto L36;
        r26 = Math.max((int) Math.ceil(this.textLayout.getLineWidth(r27)), r26);
        r27 = r27 + 1;
        r14 = r14;
        goto L34
    L36:
        String r28 = r14;
        if (this.cueSize == r19) goto L40;
        if (r26 >= r10) goto L40;
    L41:
        int r29 = r10 + r12;
        float r30 = this.cuePosition;
        if (r30 == r19) goto L51;
        int r31 = Math.round(r6 * r30);
        int r32 = this.parentLeft;
        int r33 = r31 + r32;
        int r34 = this.cuePositionAnchor;
        if (r34 != 1) goto L46;
        r33 = ((r33 * 2) - r29) / 2;
    L50:
        int r35 = Math.max(r33, r32);
        int r36 = Math.min(r29 + r35, this.parentRight);
    L52:
        int r37 = r36 - r35;
        if (r37 > 0) goto L56;
        Log.w(r28, "Skipped drawing subtitle cue (invalid horizontal positioning)");
        return;
    L56:
        float r38 = this.cueLine;
        if (r38 != r19) goto L59;
        int r39 = (this.parentBottom - r24) - ((int) (r7 * this.bottomPaddingFraction));
    L77:
        this.textLayout = new StaticLayout(r5, this.textPaint, r37, r22, this.spacingMult, this.spacingAdd, true);
        this.edgeLayout = new StaticLayout(r15, this.textPaint, r37, r22, this.spacingMult, this.spacingAdd, true);
        this.textLeft = r35;
        this.textTop = r39;
        this.textPaddingX = r11;
        return;
    L59:
        if (this.cueLineType != 0) goto L65;
        r39 = Math.round(r7 * r38) + this.parentTop;
        int r40 = this.cueLineAnchor;
        if (r40 == 2) goto L69;
        if (r40 != 1) goto L70;
        r39 = ((r39 * 2) - r24) / 2;
    L70:
        int r41 = r39 + r24;
        int r42 = this.parentBottom;
        if (r41 <= r42) goto L73;
        r39 = r42 - r24;
        goto L77
    L73:
        int r43 = this.parentTop;
        if (r39 >= r43) goto L77;
        r39 = r43;
    L69:
        r39 = r39 - r24;
        goto L70
    L65:
        int r44 = this.textLayout.getLineBottom(0) - this.textLayout.getLineTop(0);
        float r45 = this.cueLine;
        if (r45 < 0.0f) goto L68;
        r39 = Math.round(r45 * r44) + this.parentTop;
        goto L70
    L68:
        r39 = Math.round((r45 + 1.0f) * r44) + this.parentBottom;
        goto L69
    L46:
        if (r34 != 2) goto L50;
        r33 = r33 - r29;
        goto L50
    L51:
        r35 = ((r6 - r29) / 2) + this.parentLeft;
        r36 = r35 + r29;
    L40:
        r10 = r26;
        goto L41
    L6:
        r4 = new SpannableStringBuilder(this.cueText);
        goto L5
    }

    public void draw(Cue r5, CaptionStyleCompat r6, float r7, float r8, float r9, Canvas r10, int r11, int r12, int r13, int r14) {
        if (r5.bitmap != null) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == true) goto L8;
        int r4 = ViewCompat.MEASURED_STATE_MASK;
    L16:
        if (areCharSequencesEqual(this.cueText, r5.text) == true) goto L18;
    L63:
        this.cueText = r5.text;
        this.cueTextAlignment = r5.textAlignment;
        this.cueBitmap = r5.bitmap;
        this.cueLine = r5.line;
        this.cueLineType = r5.lineType;
        this.cueLineAnchor = r5.lineAnchor;
        this.cuePosition = r5.position;
        this.cuePositionAnchor = r5.positionAnchor;
        this.cueSize = r5.size;
        this.cueBitmapHeight = r5.bitmapHeight;
        this.foregroundColor = r6.foregroundColor;
        this.backgroundColor = r6.backgroundColor;
        this.windowColor = r4;
        this.edgeType = r6.edgeType;
        this.edgeColor = r6.edgeColor;
        this.textPaint.setTypeface(r6.typeface);
        this.defaultTextSizePx = r7;
        this.cueTextSizePx = r8;
        this.bottomPaddingFraction = r9;
        this.parentLeft = r11;
        this.parentTop = r12;
        this.parentRight = r13;
        this.parentBottom = r14;
        if (r3 == false) goto L66;
        Assertions.checkNotNull(this.cueText);
        setupTextLayout();
    L67:
        drawLayout(r10, r3);
        return;
    L66:
        Assertions.checkNotNull(this.cueBitmap);
        setupBitmapLayout();
        goto L67
    L18:
        if (Objects.equals(this.cueTextAlignment, r5.textAlignment) == false) goto L63;
        if (this.cueBitmap != r5.bitmap) goto L63;
        if (this.cueLine != r5.line) goto L63;
        if (this.cueLineType != r5.lineType) goto L63;
        if (Integer.valueOf(this.cueLineAnchor).equals(Integer.valueOf(r5.lineAnchor)) == false) goto L63;
        if (this.cuePosition != r5.position) goto L63;
        if (Integer.valueOf(this.cuePositionAnchor).equals(Integer.valueOf(r5.positionAnchor)) == false) goto L63;
        if (this.cueSize != r5.size) goto L63;
        if (this.cueBitmapHeight != r5.bitmapHeight) goto L63;
        if (this.foregroundColor != r6.foregroundColor) goto L63;
        if (this.backgroundColor != r6.backgroundColor) goto L63;
        if (this.windowColor != r4) goto L63;
        if (this.edgeType != r6.edgeType) goto L63;
        if (this.edgeColor != r6.edgeColor) goto L63;
        if (Objects.equals(this.textPaint.getTypeface(), r6.typeface) == false) goto L63;
        if (this.defaultTextSizePx != r7) goto L63;
        if (this.cueTextSizePx != r8) goto L63;
        if (this.bottomPaddingFraction != r9) goto L63;
        if (this.parentLeft != r11) goto L63;
        if (this.parentTop != r12) goto L63;
        if (this.parentRight != r13) goto L63;
        if (this.parentBottom != r14) goto L63;
        drawLayout(r10, r3);
        return;
    L8:
        if (TextUtils.isEmpty(r5.text) == false) goto L11;
        return;
    L11:
        if (r5.windowColorSet == false) goto L13;
        r4 = r5.windowColor;
        goto L16
    L13:
        r4 = r6.windowColor;
        goto L16
    L5:
        r3 = false;
        goto L6
    }
}
