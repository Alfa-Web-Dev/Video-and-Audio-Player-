package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.AttrRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import com.google.android.material.R;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeAppearanceModel {
    public static final CornerSize PILL = null;
    EdgeTreatment bottomEdge;
    CornerTreatment bottomLeftCorner;
    CornerSize bottomLeftCornerSize;
    CornerTreatment bottomRightCorner;
    CornerSize bottomRightCornerSize;
    EdgeTreatment leftEdge;
    EdgeTreatment rightEdge;
    EdgeTreatment topEdge;
    CornerTreatment topLeftCorner;
    CornerSize topLeftCornerSize;
    CornerTreatment topRightCorner;
    CornerSize topRightCornerSize;

    /* JADX INFO: renamed from: com.google.android.material.shape.ShapeAppearanceModel$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {

        @NonNull
        private EdgeTreatment bottomEdge;

        @NonNull
        private CornerTreatment bottomLeftCorner;

        @NonNull
        private CornerSize bottomLeftCornerSize;

        @NonNull
        private CornerTreatment bottomRightCorner;

        @NonNull
        private CornerSize bottomRightCornerSize;

        @NonNull
        private EdgeTreatment leftEdge;

        @NonNull
        private EdgeTreatment rightEdge;

        @NonNull
        private EdgeTreatment topEdge;

        @NonNull
        private CornerTreatment topLeftCorner;

        @NonNull
        private CornerSize topLeftCornerSize;

        @NonNull
        private CornerTreatment topRightCorner;

        @NonNull
        private CornerSize topRightCornerSize;

        public Builder() {
            this.topLeftCorner = MaterialShapeUtils.createDefaultCornerTreatment();
            this.topRightCorner = MaterialShapeUtils.createDefaultCornerTreatment();
            this.bottomRightCorner = MaterialShapeUtils.createDefaultCornerTreatment();
            this.bottomLeftCorner = MaterialShapeUtils.createDefaultCornerTreatment();
            this.topLeftCornerSize = new AbsoluteCornerSize(0.0f);
            this.topRightCornerSize = new AbsoluteCornerSize(0.0f);
            this.bottomRightCornerSize = new AbsoluteCornerSize(0.0f);
            this.bottomLeftCornerSize = new AbsoluteCornerSize(0.0f);
            this.topEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
            this.rightEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
            this.bottomEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
            this.leftEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
        }

        static /* synthetic */ CornerTreatment access$100(Builder r3) {
            return r3.topLeftCorner;
        }

        static /* synthetic */ EdgeTreatment access$1000(Builder r3) {
            return r3.rightEdge;
        }

        static /* synthetic */ EdgeTreatment access$1100(Builder r3) {
            return r3.bottomEdge;
        }

        static /* synthetic */ EdgeTreatment access$1200(Builder r3) {
            return r3.leftEdge;
        }

        static /* synthetic */ CornerTreatment access$200(Builder r3) {
            return r3.topRightCorner;
        }

        static /* synthetic */ CornerTreatment access$300(Builder r3) {
            return r3.bottomRightCorner;
        }

        static /* synthetic */ CornerTreatment access$400(Builder r3) {
            return r3.bottomLeftCorner;
        }

        static /* synthetic */ CornerSize access$500(Builder r3) {
            return r3.topLeftCornerSize;
        }

        static /* synthetic */ CornerSize access$600(Builder r3) {
            return r3.topRightCornerSize;
        }

        static /* synthetic */ CornerSize access$700(Builder r3) {
            return r3.bottomRightCornerSize;
        }

        static /* synthetic */ CornerSize access$800(Builder r3) {
            return r3.bottomLeftCornerSize;
        }

        static /* synthetic */ EdgeTreatment access$900(Builder r3) {
            return r3.topEdge;
        }

        private static float compatCornerTreatmentSize(CornerTreatment r3) {
            if ((r3 instanceof RoundedCornerTreatment) == false) goto L7;
            return ((RoundedCornerTreatment) r3).radius;
        L7:
            if ((r3 instanceof CutCornerTreatment) == true) goto L9;
            return -1.0f;
        L9:
            return ((CutCornerTreatment) r3).size;
        }

        @NonNull
        public ShapeAppearanceModel build() {
            return new ShapeAppearanceModel(this, null);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setAllCornerSizes(@NonNull CornerSize r3) {
            return setTopLeftCornerSize(r3).setTopRightCornerSize(r3).setBottomRightCornerSize(r3).setBottomLeftCornerSize(r3);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setAllCorners(int r3, @Dimension float r4) {
            return setAllCorners(MaterialShapeUtils.createCornerTreatment(r3)).setAllCornerSizes(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setAllEdges(@NonNull EdgeTreatment r3) {
            return setLeftEdge(r3).setTopEdge(r3).setRightEdge(r3).setBottomEdge(r3);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomEdge(@NonNull EdgeTreatment r3) {
            this.bottomEdge = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomLeftCorner(int r3, @Dimension float r4) {
            return setBottomLeftCorner(MaterialShapeUtils.createCornerTreatment(r3)).setBottomLeftCornerSize(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomLeftCornerSize(@Dimension float r3) {
            this.bottomLeftCornerSize = new AbsoluteCornerSize(r3);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomRightCorner(int r3, @Dimension float r4) {
            return setBottomRightCorner(MaterialShapeUtils.createCornerTreatment(r3)).setBottomRightCornerSize(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomRightCornerSize(@Dimension float r3) {
            this.bottomRightCornerSize = new AbsoluteCornerSize(r3);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setLeftEdge(@NonNull EdgeTreatment r3) {
            this.leftEdge = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setRightEdge(@NonNull EdgeTreatment r3) {
            this.rightEdge = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopEdge(@NonNull EdgeTreatment r3) {
            this.topEdge = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopLeftCorner(int r3, @Dimension float r4) {
            return setTopLeftCorner(MaterialShapeUtils.createCornerTreatment(r3)).setTopLeftCornerSize(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopLeftCornerSize(@Dimension float r3) {
            this.topLeftCornerSize = new AbsoluteCornerSize(r3);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopRightCorner(int r3, @Dimension float r4) {
            return setTopRightCorner(MaterialShapeUtils.createCornerTreatment(r3)).setTopRightCornerSize(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopRightCornerSize(@Dimension float r3) {
            this.topRightCornerSize = new AbsoluteCornerSize(r3);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomLeftCornerSize(@NonNull CornerSize r3) {
            this.bottomLeftCornerSize = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomRightCornerSize(@NonNull CornerSize r3) {
            this.bottomRightCornerSize = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopLeftCornerSize(@NonNull CornerSize r3) {
            this.topLeftCornerSize = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopRightCornerSize(@NonNull CornerSize r3) {
            this.topRightCornerSize = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setAllCorners(@NonNull CornerTreatment r3) {
            return setTopLeftCorner(r3).setTopRightCorner(r3).setBottomRightCorner(r3).setBottomLeftCorner(r3);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomLeftCorner(int r3, @NonNull CornerSize r4) {
            return setBottomLeftCorner(MaterialShapeUtils.createCornerTreatment(r3)).setBottomLeftCornerSize(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomRightCorner(int r3, @NonNull CornerSize r4) {
            return setBottomRightCorner(MaterialShapeUtils.createCornerTreatment(r3)).setBottomRightCornerSize(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopLeftCorner(int r3, @NonNull CornerSize r4) {
            return setTopLeftCorner(MaterialShapeUtils.createCornerTreatment(r3)).setTopLeftCornerSize(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopRightCorner(int r3, @NonNull CornerSize r4) {
            return setTopRightCorner(MaterialShapeUtils.createCornerTreatment(r3)).setTopRightCornerSize(r4);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setAllCornerSizes(@Dimension float r3) {
            return setTopLeftCornerSize(r3).setTopRightCornerSize(r3).setBottomRightCornerSize(r3).setBottomLeftCornerSize(r3);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomLeftCorner(@NonNull CornerTreatment r3) {
            this.bottomLeftCorner = r3;
            float r4 = compatCornerTreatmentSize(r3);
            if (r4 == (-1.0f)) goto L5;
            setBottomLeftCornerSize(r4);
        L5:
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setBottomRightCorner(@NonNull CornerTreatment r3) {
            this.bottomRightCorner = r3;
            float r4 = compatCornerTreatmentSize(r3);
            if (r4 == (-1.0f)) goto L5;
            setBottomRightCornerSize(r4);
        L5:
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopLeftCorner(@NonNull CornerTreatment r3) {
            this.topLeftCorner = r3;
            float r4 = compatCornerTreatmentSize(r3);
            if (r4 == (-1.0f)) goto L5;
            setTopLeftCornerSize(r4);
        L5:
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setTopRightCorner(@NonNull CornerTreatment r3) {
            this.topRightCorner = r3;
            float r4 = compatCornerTreatmentSize(r3);
            if (r4 == (-1.0f)) goto L5;
            setTopRightCornerSize(r4);
        L5:
            return this;
        }

        public Builder(@NonNull ShapeAppearanceModel r3) {
            this.topLeftCorner = MaterialShapeUtils.createDefaultCornerTreatment();
            this.topRightCorner = MaterialShapeUtils.createDefaultCornerTreatment();
            this.bottomRightCorner = MaterialShapeUtils.createDefaultCornerTreatment();
            this.bottomLeftCorner = MaterialShapeUtils.createDefaultCornerTreatment();
            this.topLeftCornerSize = new AbsoluteCornerSize(0.0f);
            this.topRightCornerSize = new AbsoluteCornerSize(0.0f);
            this.bottomRightCornerSize = new AbsoluteCornerSize(0.0f);
            this.bottomLeftCornerSize = new AbsoluteCornerSize(0.0f);
            this.topEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
            this.rightEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
            this.bottomEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
            this.leftEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
            this.topLeftCorner = r3.topLeftCorner;
            this.topRightCorner = r3.topRightCorner;
            this.bottomRightCorner = r3.bottomRightCorner;
            this.bottomLeftCorner = r3.bottomLeftCorner;
            this.topLeftCornerSize = r3.topLeftCornerSize;
            this.topRightCornerSize = r3.topRightCornerSize;
            this.bottomRightCornerSize = r3.bottomRightCornerSize;
            this.bottomLeftCornerSize = r3.bottomLeftCornerSize;
            this.topEdge = r3.topEdge;
            this.rightEdge = r3.rightEdge;
            this.bottomEdge = r3.bottomEdge;
            this.leftEdge = r3.leftEdge;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface CornerSizeUnaryOperator {
        @NonNull
        CornerSize apply(@NonNull CornerSize r3);
    }

    static {
        PILL = new RelativeCornerSize(0.5f);
    }

    /* synthetic */ ShapeAppearanceModel(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    private static CornerSize getCornerSize(TypedArray r3, int r4, @NonNull CornerSize r5) {
        TypedValue r6 = r3.peekValue(r4);
        if (r6 == null) goto L13;
        int r7 = r6.type;
        if (r7 != 5) goto L10;
        return new AbsoluteCornerSize(TypedValue.complexToDimensionPixelSize(r6.data, r3.getResources().getDisplayMetrics()));
    L10:
        if (r7 != 6) goto L13;
        return new RelativeCornerSize(r6.getFraction(1.0f, 1.0f));
    L13:
        return r5;
    }

    @NonNull
    public EdgeTreatment getBottomEdge() {
        return this.bottomEdge;
    }

    @NonNull
    public CornerTreatment getBottomLeftCorner() {
        return this.bottomLeftCorner;
    }

    @NonNull
    public CornerSize getBottomLeftCornerSize() {
        return this.bottomLeftCornerSize;
    }

    @NonNull
    public CornerTreatment getBottomRightCorner() {
        return this.bottomRightCorner;
    }

    @NonNull
    public CornerSize getBottomRightCornerSize() {
        return this.bottomRightCornerSize;
    }

    @NonNull
    public EdgeTreatment getLeftEdge() {
        return this.leftEdge;
    }

    @NonNull
    public EdgeTreatment getRightEdge() {
        return this.rightEdge;
    }

    @NonNull
    public EdgeTreatment getTopEdge() {
        return this.topEdge;
    }

    @NonNull
    public CornerTreatment getTopLeftCorner() {
        return this.topLeftCorner;
    }

    @NonNull
    public CornerSize getTopLeftCornerSize() {
        return this.topLeftCornerSize;
    }

    @NonNull
    public CornerTreatment getTopRightCorner() {
        return this.topRightCorner;
    }

    @NonNull
    public CornerSize getTopRightCornerSize() {
        return this.topRightCornerSize;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isRoundRect(@NonNull RectF r6) {
        if (this.leftEdge.getClass().equals(EdgeTreatment.class) == true) goto L5;
    L11:
        boolean r3 = false;
    L12:
        float r4 = this.topLeftCornerSize.getCornerSize(r6);
        if (this.topRightCornerSize.getCornerSize(r6) == r4) goto L15;
    L19:
        boolean r7 = false;
    L21:
        if ((this.topRightCorner instanceof RoundedCornerTreatment) == true) goto L23;
    L29:
        boolean r5 = false;
    L30:
        if (r3 == false) goto L34;
        if (r7 == false) goto L34;
        if (r5 == false) goto L34;
        return true;
    L34:
        return false;
    L23:
        if ((this.topLeftCorner instanceof RoundedCornerTreatment) == false) goto L29;
        if ((this.bottomRightCorner instanceof RoundedCornerTreatment) == false) goto L29;
        if ((this.bottomLeftCorner instanceof RoundedCornerTreatment) == false) goto L29;
        r5 = true;
        goto L30
    L15:
        if (this.bottomLeftCornerSize.getCornerSize(r6) != r4) goto L19;
        if (this.bottomRightCornerSize.getCornerSize(r6) != r4) goto L19;
        r7 = true;
        goto L21
    L5:
        if (this.rightEdge.getClass().equals(EdgeTreatment.class) == false) goto L11;
        if (this.topEdge.getClass().equals(EdgeTreatment.class) == false) goto L11;
        if (this.bottomEdge.getClass().equals(EdgeTreatment.class) == false) goto L11;
        r3 = true;
        goto L12
    }

    @NonNull
    public Builder toBuilder() {
        return new Builder(this);
    }

    @NonNull
    public ShapeAppearanceModel withCornerSize(float r3) {
        return toBuilder().setAllCornerSizes(r3).build();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ShapeAppearanceModel withTransformedCornerSizes(@NonNull CornerSizeUnaryOperator r3) {
        return toBuilder().setTopLeftCornerSize(r3.apply(getTopLeftCornerSize())).setTopRightCornerSize(r3.apply(getTopRightCornerSize())).setBottomLeftCornerSize(r3.apply(getBottomLeftCornerSize())).setBottomRightCornerSize(r3.apply(getBottomRightCornerSize())).build();
    }

    private ShapeAppearanceModel(@NonNull Builder r3) {
        this.topLeftCorner = Builder.access$100(r3);
        this.topRightCorner = Builder.access$200(r3);
        this.bottomRightCorner = Builder.access$300(r3);
        this.bottomLeftCorner = Builder.access$400(r3);
        this.topLeftCornerSize = Builder.access$500(r3);
        this.topRightCornerSize = Builder.access$600(r3);
        this.bottomRightCornerSize = Builder.access$700(r3);
        this.bottomLeftCornerSize = Builder.access$800(r3);
        this.topEdge = Builder.access$900(r3);
        this.rightEdge = Builder.access$1000(r3);
        this.bottomEdge = Builder.access$1100(r3);
        this.leftEdge = Builder.access$1200(r3);
    }

    @NonNull
    public static Builder builder(@NonNull Context r3, AttributeSet r4, @AttrRes int r5, @StyleRes int r6) {
        return builder(r3, r4, r5, r6, 0);
    }

    @NonNull
    public ShapeAppearanceModel withCornerSize(@NonNull CornerSize r3) {
        return toBuilder().setAllCornerSizes(r3).build();
    }

    @NonNull
    public static Builder builder(@NonNull Context r3, AttributeSet r4, @AttrRes int r5, @StyleRes int r6, int r7) {
        return builder(r3, r4, r5, r6, new AbsoluteCornerSize(r7));
    }

    @NonNull
    public static Builder builder(@NonNull Context r3, AttributeSet r4, @AttrRes int r5, @StyleRes int r6, @NonNull CornerSize r7) {
        TypedArray r8 = r3.obtainStyledAttributes(r4, R.styleable.MaterialShape, r5, r6);
        int r9 = r8.getResourceId(R.styleable.MaterialShape_shapeAppearance, 0);
        int r10 = r8.getResourceId(R.styleable.MaterialShape_shapeAppearanceOverlay, 0);
        r8.recycle();
        return builder(r3, r9, r10, r7);
    }

    @NonNull
    public static Builder builder(Context r3, @StyleRes int r4, @StyleRes int r5) {
        return builder(r3, r4, r5, 0);
    }

    @NonNull
    private static Builder builder(Context r3, @StyleRes int r4, @StyleRes int r5, int r6) {
        return builder(r3, r4, r5, new AbsoluteCornerSize(r6));
    }

    @NonNull
    private static Builder builder(Context r6, @StyleRes int r7, @StyleRes int r8, @NonNull CornerSize r9) {
        ContextThemeWrapper r3 = new ContextThemeWrapper(r6, r7);
        if (r8 == 0) goto L5;
        r3 = new ContextThemeWrapper(r3, r8);
    L5:
        TypedArray r10 = r3.obtainStyledAttributes(R.styleable.ShapeAppearance);
        int r11 = r10.getInt(R.styleable.ShapeAppearance_cornerFamily, 0);     // Catch: Throwable -> L9
        int r12 = r10.getInt(R.styleable.ShapeAppearance_cornerFamilyTopLeft, r11);     // Catch: Throwable -> L9
        int r4 = r10.getInt(R.styleable.ShapeAppearance_cornerFamilyTopRight, r11);     // Catch: Throwable -> L9
        int r5 = r10.getInt(R.styleable.ShapeAppearance_cornerFamilyBottomRight, r11);     // Catch: Throwable -> L9
        int r13 = r10.getInt(R.styleable.ShapeAppearance_cornerFamilyBottomLeft, r11);     // Catch: Throwable -> L9
        CornerSize r14 = getCornerSize(r10, R.styleable.ShapeAppearance_cornerSize, r9);     // Catch: Throwable -> L9
        CornerSize r15 = getCornerSize(r10, R.styleable.ShapeAppearance_cornerSizeTopLeft, r14);     // Catch: Throwable -> L9
        CornerSize r16 = getCornerSize(r10, R.styleable.ShapeAppearance_cornerSizeTopRight, r14);     // Catch: Throwable -> L9
        CornerSize r17 = getCornerSize(r10, R.styleable.ShapeAppearance_cornerSizeBottomRight, r14);     // Catch: Throwable -> L9
        CornerSize r18 = getCornerSize(r10, R.styleable.ShapeAppearance_cornerSizeBottomLeft, r14);     // Catch: Throwable -> L9
        Builder r19 = new Builder().setTopLeftCorner(r12, r15).setTopRightCorner(r4, r16).setBottomRightCorner(r5, r17).setBottomLeftCorner(r13, r18);     // Catch: Throwable -> L9
        r10.recycle();
        return r19;
    L9:
        th = move-exception;
        r10.recycle();
        throw th;
    }

    public ShapeAppearanceModel() {
        this.topLeftCorner = MaterialShapeUtils.createDefaultCornerTreatment();
        this.topRightCorner = MaterialShapeUtils.createDefaultCornerTreatment();
        this.bottomRightCorner = MaterialShapeUtils.createDefaultCornerTreatment();
        this.bottomLeftCorner = MaterialShapeUtils.createDefaultCornerTreatment();
        this.topLeftCornerSize = new AbsoluteCornerSize(0.0f);
        this.topRightCornerSize = new AbsoluteCornerSize(0.0f);
        this.bottomRightCornerSize = new AbsoluteCornerSize(0.0f);
        this.bottomLeftCornerSize = new AbsoluteCornerSize(0.0f);
        this.topEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
        this.rightEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
        this.bottomEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
        this.leftEdge = MaterialShapeUtils.createDefaultEdgeTreatment();
    }
}
