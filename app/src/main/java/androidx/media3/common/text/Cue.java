package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes2.dex */
public final class Cue {
    public static final int ANCHOR_TYPE_END = 2;
    public static final int ANCHOR_TYPE_MIDDLE = 1;
    public static final int ANCHOR_TYPE_START = 0;
    public static final float DIMEN_UNSET = -3.4028235E38f;

    @Deprecated
    public static final Cue EMPTY = null;
    private static final String FIELD_BITMAP_BYTES = null;
    private static final String FIELD_BITMAP_HEIGHT = null;
    private static final String FIELD_BITMAP_PARCELABLE = null;
    private static final String FIELD_CUSTOM_SPANS = null;
    private static final String FIELD_LINE = null;
    private static final String FIELD_LINE_ANCHOR = null;
    private static final String FIELD_LINE_TYPE = null;
    private static final String FIELD_MULTI_ROW_ALIGNMENT = null;
    private static final String FIELD_POSITION = null;
    private static final String FIELD_POSITION_ANCHOR = null;
    private static final String FIELD_SHEAR_DEGREES = null;
    private static final String FIELD_SIZE = null;
    private static final String FIELD_TEXT = null;
    private static final String FIELD_TEXT_ALIGNMENT = null;
    private static final String FIELD_TEXT_SIZE = null;
    private static final String FIELD_TEXT_SIZE_TYPE = null;
    private static final String FIELD_VERTICAL_TYPE = null;
    private static final String FIELD_WINDOW_COLOR = null;
    private static final String FIELD_WINDOW_COLOR_SET = null;
    private static final String FIELD_Z_INDEX = null;
    public static final int LINE_TYPE_FRACTION = 0;
    public static final int LINE_TYPE_NUMBER = 1;
    public static final int TEXT_SIZE_TYPE_ABSOLUTE = 2;
    public static final int TEXT_SIZE_TYPE_FRACTIONAL = 0;
    public static final int TEXT_SIZE_TYPE_FRACTIONAL_IGNORE_PADDING = 1;
    public static final int TYPE_UNSET = Integer.MIN_VALUE;
    public static final int VERTICAL_TYPE_LR = 2;
    public static final int VERTICAL_TYPE_RL = 1;

    @Nullable
    public final Bitmap bitmap;
    public final float bitmapHeight;
    public final float line;
    public final int lineAnchor;
    public final int lineType;

    @Nullable
    public final Layout.Alignment multiRowAlignment;
    public final float position;
    public final int positionAnchor;
    public final float shearDegrees;
    public final float size;

    @Nullable
    public final CharSequence text;

    @Nullable
    public final Layout.Alignment textAlignment;
    public final float textSize;
    public final int textSizeType;
    public final int verticalType;
    public final int windowColor;
    public final boolean windowColorSet;

    @UnstableApi
    public final int zIndex;

    /* JADX INFO: renamed from: androidx.media3.common.text.Cue$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AnchorType {
    }

    @UnstableApi
    public static final class Builder {

        @Nullable
        private Bitmap bitmap;
        private float bitmapHeight;
        private float line;
        private int lineAnchor;
        private int lineType;

        @Nullable
        private Layout.Alignment multiRowAlignment;
        private float position;
        private int positionAnchor;
        private float shearDegrees;
        private float size;

        @Nullable
        private CharSequence text;

        @Nullable
        private Layout.Alignment textAlignment;
        private float textSize;
        private int textSizeType;
        private int verticalType;

        @ColorInt
        private int windowColor;
        private boolean windowColorSet;
        private int zIndex;

        /* synthetic */ Builder(Cue r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Cue build() {
            return new Cue(this.text, this.textAlignment, this.multiRowAlignment, this.bitmap, this.line, this.lineType, this.lineAnchor, this.position, this.positionAnchor, this.textSizeType, this.textSize, this.size, this.bitmapHeight, this.windowColorSet, this.windowColor, this.verticalType, this.shearDegrees, this.zIndex, null);
        }

        @CanIgnoreReturnValue
        public Builder clearWindowColor() {
            this.windowColorSet = false;
            return this;
        }

        @Nullable
        @Pure
        public Bitmap getBitmap() {
            return this.bitmap;
        }

        @Pure
        public float getBitmapHeight() {
            return this.bitmapHeight;
        }

        @Pure
        public float getLine() {
            return this.line;
        }

        @Pure
        public int getLineAnchor() {
            return this.lineAnchor;
        }

        @Pure
        public int getLineType() {
            return this.lineType;
        }

        @Pure
        public float getPosition() {
            return this.position;
        }

        @Pure
        public int getPositionAnchor() {
            return this.positionAnchor;
        }

        @Pure
        public float getSize() {
            return this.size;
        }

        @Nullable
        @Pure
        public CharSequence getText() {
            return this.text;
        }

        @Nullable
        @Pure
        public Layout.Alignment getTextAlignment() {
            return this.textAlignment;
        }

        @Pure
        public float getTextSize() {
            return this.textSize;
        }

        @Pure
        public int getTextSizeType() {
            return this.textSizeType;
        }

        @Pure
        public int getVerticalType() {
            return this.verticalType;
        }

        @ColorInt
        @Pure
        public int getWindowColor() {
            return this.windowColor;
        }

        @Pure
        public int getZIndex() {
            return this.zIndex;
        }

        public boolean isWindowColorSet() {
            return this.windowColorSet;
        }

        @CanIgnoreReturnValue
        public Builder setBitmap(Bitmap r3) {
            this.bitmap = r3;
            this.text = null;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setBitmapHeight(float r3) {
            this.bitmapHeight = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setLine(float r3, int r4) {
            this.line = r3;
            this.lineType = r4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setLineAnchor(int r3) {
            this.lineAnchor = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMultiRowAlignment(@Nullable Layout.Alignment r3) {
            this.multiRowAlignment = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPosition(float r3) {
            this.position = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPositionAnchor(int r3) {
            this.positionAnchor = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setShearDegrees(float r3) {
            this.shearDegrees = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setSize(float r3) {
            this.size = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setText(CharSequence r3) {
            this.text = r3;
            this.bitmap = null;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTextAlignment(@Nullable Layout.Alignment r3) {
            this.textAlignment = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTextSize(float r3, int r4) {
            this.textSize = r3;
            this.textSizeType = r4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setVerticalType(int r3) {
            this.verticalType = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setWindowColor(@ColorInt int r3) {
            this.windowColor = r3;
            this.windowColorSet = true;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setZIndex(int r3) {
            this.zIndex = r3;
            return this;
        }

        public Builder() {
            this.text = null;
            this.bitmap = null;
            this.textAlignment = null;
            this.multiRowAlignment = null;
            this.line = -3.4028235E38f;
            this.lineType = Integer.MIN_VALUE;
            this.lineAnchor = Integer.MIN_VALUE;
            this.position = -3.4028235E38f;
            this.positionAnchor = Integer.MIN_VALUE;
            this.textSizeType = Integer.MIN_VALUE;
            this.textSize = -3.4028235E38f;
            this.size = -3.4028235E38f;
            this.bitmapHeight = -3.4028235E38f;
            this.windowColorSet = false;
            this.windowColor = ViewCompat.MEASURED_STATE_MASK;
            this.verticalType = Integer.MIN_VALUE;
        }

        private Builder(Cue r3) {
            this.text = r3.text;
            this.bitmap = r3.bitmap;
            this.textAlignment = r3.textAlignment;
            this.multiRowAlignment = r3.multiRowAlignment;
            this.line = r3.line;
            this.lineType = r3.lineType;
            this.lineAnchor = r3.lineAnchor;
            this.position = r3.position;
            this.positionAnchor = r3.positionAnchor;
            this.textSizeType = r3.textSizeType;
            this.textSize = r3.textSize;
            this.size = r3.size;
            this.bitmapHeight = r3.bitmapHeight;
            this.windowColorSet = r3.windowColorSet;
            this.windowColor = r3.windowColor;
            this.verticalType = r3.verticalType;
            this.shearDegrees = r3.shearDegrees;
            this.zIndex = r3.zIndex;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LineType {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TextSizeType {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface VerticalType {
    }

    static {
        EMPTY = new Builder().setText("").build();
        FIELD_TEXT = Util.intToStringMaxRadix(0);
        FIELD_CUSTOM_SPANS = Util.intToStringMaxRadix(17);
        FIELD_TEXT_ALIGNMENT = Util.intToStringMaxRadix(1);
        FIELD_MULTI_ROW_ALIGNMENT = Util.intToStringMaxRadix(2);
        FIELD_BITMAP_PARCELABLE = Util.intToStringMaxRadix(3);
        FIELD_BITMAP_BYTES = Util.intToStringMaxRadix(18);
        FIELD_LINE = Util.intToStringMaxRadix(4);
        FIELD_LINE_TYPE = Util.intToStringMaxRadix(5);
        FIELD_LINE_ANCHOR = Util.intToStringMaxRadix(6);
        FIELD_POSITION = Util.intToStringMaxRadix(7);
        FIELD_POSITION_ANCHOR = Util.intToStringMaxRadix(8);
        FIELD_TEXT_SIZE_TYPE = Util.intToStringMaxRadix(9);
        FIELD_TEXT_SIZE = Util.intToStringMaxRadix(10);
        FIELD_SIZE = Util.intToStringMaxRadix(11);
        FIELD_BITMAP_HEIGHT = Util.intToStringMaxRadix(12);
        FIELD_WINDOW_COLOR = Util.intToStringMaxRadix(13);
        FIELD_WINDOW_COLOR_SET = Util.intToStringMaxRadix(14);
        FIELD_VERTICAL_TYPE = Util.intToStringMaxRadix(15);
        FIELD_SHEAR_DEGREES = Util.intToStringMaxRadix(16);
        FIELD_Z_INDEX = Util.intToStringMaxRadix(19);
    }

    /* synthetic */ Cue(CharSequence r3, Layout.Alignment r4, Layout.Alignment r5, Bitmap r6, float r7, int r8, int r9, float r10, int r11, int r12, float r13, float r14, float r15, boolean r16, int r17, int r18, float r19, int r110, AnonymousClass1 r111) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r110);
    }

    @UnstableApi
    public static Cue fromBundle(Bundle r5) {
        Builder r3 = new Builder();
        CharSequence r4 = r5.getCharSequence(FIELD_TEXT);
        if (r4 == null) goto L11;
        r3.setText(r4);
        ArrayList r6 = r5.getParcelableArrayList(FIELD_CUSTOM_SPANS);
        if (r6 == null) goto L11;
        SpannableString r7 = SpannableString.valueOf(r4);
        Iterator r8 = r6.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        CustomSpanBundler.unbundleAndApplyCustomSpan((Bundle) r8.next(), r7);
        goto L8
    L10:
        r3.setText(r7);
    L11:
        Layout.Alignment r9 = (Layout.Alignment) r5.getSerializable(FIELD_TEXT_ALIGNMENT);
        if (r9 == null) goto L14;
        r3.setTextAlignment(r9);
    L14:
        Layout.Alignment r10 = (Layout.Alignment) r5.getSerializable(FIELD_MULTI_ROW_ALIGNMENT);
        if (r10 == null) goto L17;
        r3.setMultiRowAlignment(r10);
    L17:
        Bitmap r11 = (Bitmap) r5.getParcelable(FIELD_BITMAP_PARCELABLE);
        if (r11 == null) goto L20;
        r3.setBitmap(r11);
    L23:
        String r12 = FIELD_LINE;
        if (r5.containsKey(r12) == false) goto L28;
        String r13 = FIELD_LINE_TYPE;
        if (r5.containsKey(r13) == false) goto L28;
        r3.setLine(r5.getFloat(r12), r5.getInt(r13));
    L28:
        String r14 = FIELD_LINE_ANCHOR;
        if (r5.containsKey(r14) == false) goto L31;
        r3.setLineAnchor(r5.getInt(r14));
    L31:
        String r15 = FIELD_POSITION;
        if (r5.containsKey(r15) == false) goto L34;
        r3.setPosition(r5.getFloat(r15));
    L34:
        String r16 = FIELD_POSITION_ANCHOR;
        if (r5.containsKey(r16) == false) goto L37;
        r3.setPositionAnchor(r5.getInt(r16));
    L37:
        String r17 = FIELD_TEXT_SIZE;
        if (r5.containsKey(r17) == false) goto L42;
        String r18 = FIELD_TEXT_SIZE_TYPE;
        if (r5.containsKey(r18) == false) goto L42;
        r3.setTextSize(r5.getFloat(r17), r5.getInt(r18));
    L42:
        String r19 = FIELD_SIZE;
        if (r5.containsKey(r19) == false) goto L45;
        r3.setSize(r5.getFloat(r19));
    L45:
        String r20 = FIELD_BITMAP_HEIGHT;
        if (r5.containsKey(r20) == false) goto L48;
        r3.setBitmapHeight(r5.getFloat(r20));
    L48:
        String r21 = FIELD_WINDOW_COLOR;
        if (r5.containsKey(r21) == false) goto L52;
        r3.setWindowColor(r5.getInt(r21));
    L52:
        if (r5.getBoolean(FIELD_WINDOW_COLOR_SET, false) == true) goto L54;
        r3.clearWindowColor();
    L54:
        String r22 = FIELD_VERTICAL_TYPE;
        if (r5.containsKey(r22) == false) goto L57;
        r3.setVerticalType(r5.getInt(r22));
    L57:
        String r23 = FIELD_SHEAR_DEGREES;
        if (r5.containsKey(r23) == false) goto L60;
        r3.setShearDegrees(r5.getFloat(r23));
    L60:
        String r24 = FIELD_Z_INDEX;
        if (r5.containsKey(r24) == false) goto L64;
        r3.setZIndex(r5.getInt(r24));
    L64:
        return r3.build();
    L20:
        byte[] r25 = r5.getByteArray(FIELD_BITMAP_BYTES);
        if (r25 == null) goto L23;
        r3.setBitmap(BitmapFactory.decodeByteArray(r25, 0, r25.length));
        goto L23
    }

    private Bundle toBundleWithoutBitmap() {
        Bundle r3 = new Bundle();
        CharSequence r4 = this.text;
        if (r4 == null) goto L9;
        r3.putCharSequence(FIELD_TEXT, r4);
        CharSequence r5 = this.text;
        if ((r5 instanceof Spanned) == false) goto L9;
        ArrayList<Bundle> r6 = CustomSpanBundler.bundleCustomSpans((Spanned) r5);
        if (r6.isEmpty() == true) goto L9;
        r3.putParcelableArrayList(FIELD_CUSTOM_SPANS, r6);
    L9:
        r3.putSerializable(FIELD_TEXT_ALIGNMENT, this.textAlignment);
        r3.putSerializable(FIELD_MULTI_ROW_ALIGNMENT, this.multiRowAlignment);
        r3.putFloat(FIELD_LINE, this.line);
        r3.putInt(FIELD_LINE_TYPE, this.lineType);
        r3.putInt(FIELD_LINE_ANCHOR, this.lineAnchor);
        r3.putFloat(FIELD_POSITION, this.position);
        r3.putInt(FIELD_POSITION_ANCHOR, this.positionAnchor);
        r3.putInt(FIELD_TEXT_SIZE_TYPE, this.textSizeType);
        r3.putFloat(FIELD_TEXT_SIZE, this.textSize);
        r3.putFloat(FIELD_SIZE, this.size);
        r3.putFloat(FIELD_BITMAP_HEIGHT, this.bitmapHeight);
        r3.putBoolean(FIELD_WINDOW_COLOR_SET, this.windowColorSet);
        r3.putInt(FIELD_WINDOW_COLOR, this.windowColor);
        r3.putInt(FIELD_VERTICAL_TYPE, this.verticalType);
        r3.putFloat(FIELD_SHEAR_DEGREES, this.shearDegrees);
        r3.putInt(FIELD_Z_INDEX, this.zIndex);
        return r3;
    }

    @UnstableApi
    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L54:
        return false;
    L8:
        if (Cue.class != r5.getClass()) goto L54;
        Cue r6 = (Cue) r5;
        if (TextUtils.equals(this.text, r6.text) == false) goto L54;
        if (this.textAlignment != r6.textAlignment) goto L54;
        if (this.multiRowAlignment != r6.multiRowAlignment) goto L54;
        Bitmap r3 = this.bitmap;
        if (r3 == null) goto L19;
        Bitmap r4 = r6.bitmap;
        if (r4 == null) goto L54;
        if (r3.sameAs(r4) == false) goto L54;
    L26:
        if (this.line != r6.line) goto L54;
        if (this.lineType != r6.lineType) goto L54;
        if (this.lineAnchor != r6.lineAnchor) goto L54;
        if (this.position != r6.position) goto L54;
        if (this.positionAnchor != r6.positionAnchor) goto L54;
        if (this.size != r6.size) goto L54;
        if (this.bitmapHeight != r6.bitmapHeight) goto L54;
        if (this.windowColorSet != r6.windowColorSet) goto L54;
        if (this.windowColor != r6.windowColor) goto L54;
        if (this.textSizeType != r6.textSizeType) goto L54;
        if (this.textSize != r6.textSize) goto L54;
        if (this.verticalType != r6.verticalType) goto L54;
        if (this.shearDegrees != r6.shearDegrees) goto L54;
        if (this.zIndex != r6.zIndex) goto L54;
        return true;
    L19:
        if (r6.bitmap != null) goto L54;
        goto L54
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.text, this.textAlignment, this.multiRowAlignment, this.bitmap, Float.valueOf(this.line), Integer.valueOf(this.lineType), Integer.valueOf(this.lineAnchor), Float.valueOf(this.position), Integer.valueOf(this.positionAnchor), Float.valueOf(this.size), Float.valueOf(this.bitmapHeight), Boolean.valueOf(this.windowColorSet), Integer.valueOf(this.windowColor), Integer.valueOf(this.textSizeType), Float.valueOf(this.textSize), Integer.valueOf(this.verticalType), Float.valueOf(this.shearDegrees), Integer.valueOf(this.zIndex)});
    }

    @UnstableApi
    public Bundle toBinderBasedBundle() {
        Bundle r3 = toBundleWithoutBitmap();
        Bitmap r4 = this.bitmap;
        if (r4 == null) goto L5;
        r3.putParcelable(FIELD_BITMAP_PARCELABLE, r4);
    L5:
        return r3;
    }

    @UnstableApi
    @Deprecated
    public Bundle toBundle() {
        return toBinderBasedBundle();
    }

    @UnstableApi
    public Bundle toSerializableBundle() {
        Bundle r3 = toBundleWithoutBitmap();
        if (this.bitmap == null) goto L5;
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        Preconditions.z(this.bitmap.compress(Bitmap.CompressFormat.PNG, 0, r4));
        r3.putByteArray(FIELD_BITMAP_BYTES, r4.toByteArray());
    L5:
        return r3;
    }

    private Cue(@Nullable CharSequence r3, @Nullable Layout.Alignment r4, @Nullable Layout.Alignment r5, @Nullable Bitmap r6, float r7, int r8, int r9, float r10, int r11, int r12, float r13, float r14, float r15, boolean r16, int r17, int r18, float r19, int r110) {
        if (r3 != null) goto L5;
        Preconditions.t(r6);
    L10:
        if ((r3 instanceof Spanned) == false) goto L12;
        this.text = SpannedString.valueOf(r3);
    L15:
        this.textAlignment = r4;
        this.multiRowAlignment = r5;
        this.bitmap = r6;
        this.line = r7;
        this.lineType = r8;
        this.lineAnchor = r9;
        this.position = r10;
        this.positionAnchor = r11;
        this.size = r14;
        this.bitmapHeight = r15;
        this.windowColorSet = r16;
        this.windowColor = r17;
        this.textSizeType = r12;
        this.textSize = r13;
        this.verticalType = r18;
        this.shearDegrees = r19;
        this.zIndex = r110;
        return;
    L12:
        if (r3 == null) goto L14;
        this.text = r3.toString();
        goto L15
    L14:
        this.text = null;
        goto L15
    L5:
        if (r6 != null) goto L7;
        boolean r20 = true;
    L8:
        Preconditions.d(r20);
        goto L10
    L7:
        r20 = false;
        goto L8
    }
}
