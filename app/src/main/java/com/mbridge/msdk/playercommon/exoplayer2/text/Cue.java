package com.mbridge.msdk.playercommon.exoplayer2.text;

import android.graphics.Bitmap;
import android.text.Layout;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class Cue {
    public static final int ANCHOR_TYPE_END = 2;
    public static final int ANCHOR_TYPE_MIDDLE = 1;
    public static final int ANCHOR_TYPE_START = 0;
    public static final float DIMEN_UNSET = Float.MIN_VALUE;
    public static final int LINE_TYPE_FRACTION = 0;
    public static final int LINE_TYPE_NUMBER = 1;
    public static final int TEXT_SIZE_TYPE_ABSOLUTE = 2;
    public static final int TEXT_SIZE_TYPE_FRACTIONAL = 0;
    public static final int TEXT_SIZE_TYPE_FRACTIONAL_IGNORE_PADDING = 1;
    public static final int TYPE_UNSET = Integer.MIN_VALUE;
    public final Bitmap bitmap;
    public final float bitmapHeight;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final int positionAnchor;
    public final float size;
    public final CharSequence text;
    public final Layout.Alignment textAlignment;
    public final float textSize;
    public final int textSizeType;
    public final int windowColor;
    public final boolean windowColorSet;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AnchorType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LineType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TextSizeType {
    }

    public Cue(Bitmap r16, float r17, int r18, float r19, int r20, float r21, float r22) {
        this(null, null, r16, r19, 0, r20, r17, r18, Integer.MIN_VALUE, Float.MIN_VALUE, r21, r22, false, ViewCompat.MEASURED_STATE_MASK);
    }

    public Cue(CharSequence r10) {
        this(r10, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public Cue(CharSequence r12, Layout.Alignment r13, float r14, int r15, int r16, float r17, int r18, float r19) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, false, ViewCompat.MEASURED_STATE_MASK);
    }

    public Cue(CharSequence r16, Layout.Alignment r17, float r18, int r19, int r20, float r21, int r22, float r23, int r24, float r25) {
        this(r16, r17, null, r18, r19, r20, r21, r22, r24, r25, r23, Float.MIN_VALUE, false, ViewCompat.MEASURED_STATE_MASK);
    }

    public Cue(CharSequence r16, Layout.Alignment r17, float r18, int r19, int r20, float r21, int r22, float r23, boolean r24, int r25) {
        this(r16, r17, null, r18, r19, r20, r21, r22, Integer.MIN_VALUE, Float.MIN_VALUE, r23, Float.MIN_VALUE, r24, r25);
    }

    private Cue(CharSequence r3, Layout.Alignment r4, Bitmap r5, float r6, int r7, int r8, float r9, int r10, int r11, float r12, float r13, float r14, boolean r15, int r16) {
        this.text = r3;
        this.textAlignment = r4;
        this.bitmap = r5;
        this.line = r6;
        this.lineType = r7;
        this.lineAnchor = r8;
        this.position = r9;
        this.positionAnchor = r10;
        this.size = r13;
        this.bitmapHeight = r14;
        this.windowColorSet = r15;
        this.windowColor = r16;
        this.textSizeType = r11;
        this.textSize = r12;
    }
}
