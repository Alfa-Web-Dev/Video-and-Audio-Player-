package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.android.material.shadow.ShadowRenderer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ShapePath {
    protected static final float ANGLE_LEFT = 180.0f;
    private static final float ANGLE_UP = 270.0f;
    private boolean containsIncompatibleShadowOp;

    @Deprecated
    public float currentShadowAngle;

    @Deprecated
    public float endShadowAngle;

    @Deprecated
    public float endX;

    @Deprecated
    public float endY;
    private final List<PathOperation> operations;
    private final List<ShadowCompatOperation> shadowCompatOperations;

    @Deprecated
    public float startX;

    @Deprecated
    public float startY;

    static class ArcShadowOperation extends ShadowCompatOperation {
        private final PathArcOperation operation;

        public ArcShadowOperation(PathArcOperation r3) {
            this.operation = r3;
        }

        @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
        public void draw(Matrix r9, @NonNull ShadowRenderer r10, int r11, @NonNull Canvas r12) {
            float r6 = PathArcOperation.access$800(this.operation);
            float r7 = PathArcOperation.access$900(this.operation);
            r10.drawCornerShadow(r12, r9, new RectF(PathArcOperation.access$1000(this.operation), PathArcOperation.access$1100(this.operation), PathArcOperation.access$1200(this.operation), PathArcOperation.access$1300(this.operation)), r11, r6, r7);
        }
    }

    static class InnerCornerShadowOperation extends ShadowCompatOperation {
        private final PathLineOperation operation1;
        private final PathLineOperation operation2;
        private final float startX;
        private final float startY;

        public InnerCornerShadowOperation(PathLineOperation r3, PathLineOperation r4, float r5, float r6) {
            this.operation1 = r3;
            this.operation2 = r4;
            this.startX = r5;
            this.startY = r6;
        }

        @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
        public void draw(Matrix r18, ShadowRenderer r19, int r20, Canvas r21) {
            float r8 = getSweepAngle();
            if (r8 > 0.0f) goto L14;
            double r4 = Math.hypot(PathLineOperation.access$000(this.operation1) - this.startX, PathLineOperation.access$100(this.operation1) - this.startY);
            double r12 = Math.hypot(PathLineOperation.access$000(this.operation2) - PathLineOperation.access$000(this.operation1), PathLineOperation.access$100(this.operation2) - PathLineOperation.access$100(this.operation1));
            float r6 = (float) Math.min(r20, Math.min(r4, r12));
            double r14 = r6;
            double r9 = Math.tan(Math.toRadians((-r8) / 2.0f)) * r14;
            if (r4 <= r9) goto L8;
            RectF r7 = new RectF(0.0f, 0.0f, (float) (r4 - r9), 0.0f);
            this.renderMatrix.set(r18);
            this.renderMatrix.preTranslate(this.startX, this.startY);
            this.renderMatrix.preRotate(getStartAngle());
            int r11 = r20;
            r19.drawEdgeShadow(r21, this.renderMatrix, r7, r11);
        L9:
            float r5 = r6 * 2.0f;
            RectF r10 = new RectF(0.0f, 0.0f, r5, r5);
            this.renderMatrix.set(r18);
            this.renderMatrix.preTranslate(PathLineOperation.access$000(this.operation1), PathLineOperation.access$100(this.operation1));
            this.renderMatrix.preRotate(getStartAngle());
            this.renderMatrix.preTranslate((float) ((-r9) - r14), (-2.0f) * r6);
            r19.drawInnerCornerShadow(r21, this.renderMatrix, r10, (int) r6, 450.0f, r8, new float[]{(float) (r14 + r9), r5});
            if (r12 <= r9) goto L13;
            RectF r13 = new RectF(0.0f, 0.0f, (float) (r12 - r9), 0.0f);
            this.renderMatrix.set(r18);
            this.renderMatrix.preTranslate(PathLineOperation.access$000(this.operation1), PathLineOperation.access$100(this.operation1));
            this.renderMatrix.preRotate(getEndAngle());
            this.renderMatrix.preTranslate((float) r9, 0.0f);
            r19.drawEdgeShadow(r21, this.renderMatrix, r13, r11);
            return;
        L13:
            return;
        L8:
            r11 = r20;
            goto L9
        }

        float getEndAngle() {
            return (float) Math.toDegrees(Math.atan((PathLineOperation.access$100(this.operation2) - PathLineOperation.access$100(this.operation1)) / (PathLineOperation.access$000(this.operation2) - PathLineOperation.access$000(this.operation1))));
        }

        float getStartAngle() {
            return (float) Math.toDegrees(Math.atan((PathLineOperation.access$100(this.operation1) - this.startY) / (PathLineOperation.access$000(this.operation1) - this.startX)));
        }

        float getSweepAngle() {
            float r3 = ((getEndAngle() - getStartAngle()) + 360.0f) % 360.0f;
            if (r3 > ShapePath.ANGLE_LEFT) goto L6;
            return r3;
        L6:
            return r3 - 360.0f;
        }
    }

    static class LineShadowOperation extends ShadowCompatOperation {
        private final PathLineOperation operation;
        private final float startX;
        private final float startY;

        public LineShadowOperation(PathLineOperation r3, float r4, float r5) {
            this.operation = r3;
            this.startX = r4;
            this.startY = r5;
        }

        @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
        public void draw(Matrix r6, @NonNull ShadowRenderer r7, int r8, @NonNull Canvas r9) {
            RectF r3 = new RectF(0.0f, 0.0f, (float) Math.hypot(PathLineOperation.access$100(this.operation) - this.startY, PathLineOperation.access$000(this.operation) - this.startX), 0.0f);
            this.renderMatrix.set(r6);
            this.renderMatrix.preTranslate(this.startX, this.startY);
            this.renderMatrix.preRotate(getAngle());
            r7.drawEdgeShadow(r9, this.renderMatrix, r3, r8);
        }

        float getAngle() {
            return (float) Math.toDegrees(Math.atan((PathLineOperation.access$100(this.operation) - this.startY) / (PathLineOperation.access$000(this.operation) - this.startX)));
        }
    }

    public static class PathArcOperation extends PathOperation {
        private static final RectF rectF = null;

        @Deprecated
        public float bottom;

        @Deprecated
        public float left;

        @Deprecated
        public float right;

        @Deprecated
        public float startAngle;

        @Deprecated
        public float sweepAngle;

        @Deprecated
        public float top;

        static {
            rectF = new RectF();
        }

        public PathArcOperation(float r3, float r4, float r5, float r6) {
            setLeft(r3);
            setTop(r4);
            setRight(r5);
            setBottom(r6);
        }

        static /* synthetic */ float access$1000(PathArcOperation r3) {
            return r3.getLeft();
        }

        static /* synthetic */ float access$1100(PathArcOperation r3) {
            return r3.getTop();
        }

        static /* synthetic */ float access$1200(PathArcOperation r3) {
            return r3.getRight();
        }

        static /* synthetic */ float access$1300(PathArcOperation r3) {
            return r3.getBottom();
        }

        static /* synthetic */ void access$600(PathArcOperation r3, float r4) {
            r3.setStartAngle(r4);
        }

        static /* synthetic */ void access$700(PathArcOperation r3, float r4) {
            r3.setSweepAngle(r4);
        }

        static /* synthetic */ float access$800(PathArcOperation r3) {
            return r3.getStartAngle();
        }

        static /* synthetic */ float access$900(PathArcOperation r3) {
            return r3.getSweepAngle();
        }

        private float getBottom() {
            return this.bottom;
        }

        private float getLeft() {
            return this.left;
        }

        private float getRight() {
            return this.right;
        }

        private float getStartAngle() {
            return this.startAngle;
        }

        private float getSweepAngle() {
            return this.sweepAngle;
        }

        private float getTop() {
            return this.top;
        }

        private void setBottom(float r3) {
            this.bottom = r3;
        }

        private void setLeft(float r3) {
            this.left = r3;
        }

        private void setRight(float r3) {
            this.right = r3;
        }

        private void setStartAngle(float r3) {
            this.startAngle = r3;
        }

        private void setSweepAngle(float r3) {
            this.sweepAngle = r3;
        }

        private void setTop(float r3) {
            this.top = r3;
        }

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        public void applyToPath(@NonNull Matrix r6, @NonNull Path r7) {
            Matrix r3 = this.matrix;
            r6.invert(r3);
            r7.transform(r3);
            RectF r4 = rectF;
            r4.set(getLeft(), getTop(), getRight(), getBottom());
            r7.arcTo(r4, getStartAngle(), getSweepAngle(), false);
            r7.transform(r6);
        }
    }

    public static class PathCubicOperation extends PathOperation {
        private float controlX1;
        private float controlX2;
        private float controlY1;
        private float controlY2;
        private float endX;
        private float endY;

        public PathCubicOperation(float r3, float r4, float r5, float r6, float r7, float r8) {
            setControlX1(r3);
            setControlY1(r4);
            setControlX2(r5);
            setControlY2(r6);
            setEndX(r7);
            setEndY(r8);
        }

        private float getControlX1() {
            return this.controlX1;
        }

        private float getControlX2() {
            return this.controlX2;
        }

        private float getControlY1() {
            return this.controlY1;
        }

        private float getControlY2() {
            return this.controlY1;
        }

        private float getEndX() {
            return this.endX;
        }

        private float getEndY() {
            return this.endY;
        }

        private void setControlX1(float r3) {
            this.controlX1 = r3;
        }

        private void setControlX2(float r3) {
            this.controlX2 = r3;
        }

        private void setControlY1(float r3) {
            this.controlY1 = r3;
        }

        private void setControlY2(float r3) {
            this.controlY2 = r3;
        }

        private void setEndX(float r3) {
            this.endX = r3;
        }

        private void setEndY(float r3) {
            this.endY = r3;
        }

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        public void applyToPath(@NonNull Matrix r9, @NonNull Path r10) {
            Matrix r3 = this.matrix;
            r9.invert(r3);
            r10.transform(r3);
            r10.cubicTo(this.controlX1, this.controlY1, this.controlX2, this.controlY2, this.endX, this.endY);
            r10.transform(r9);
        }
    }

    public static class PathLineOperation extends PathOperation {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private float f34145x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private float f34146y;

        public PathLineOperation() {
        }

        static /* synthetic */ float access$000(PathLineOperation r3) {
            return r3.f34145x;
        }

        static /* synthetic */ float access$002(PathLineOperation r3, float r4) {
            r3.f34145x = r4;
            return r4;
        }

        static /* synthetic */ float access$100(PathLineOperation r3) {
            return r3.f34146y;
        }

        static /* synthetic */ float access$102(PathLineOperation r3, float r4) {
            r3.f34146y = r4;
            return r4;
        }

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        public void applyToPath(@NonNull Matrix r3, @NonNull Path r4) {
            Matrix r5 = this.matrix;
            r3.invert(r5);
            r4.transform(r5);
            r4.lineTo(this.f34145x, this.f34146y);
            r4.transform(r3);
        }
    }

    public static abstract class PathOperation {
        protected final Matrix matrix;

        public PathOperation() {
            this.matrix = new Matrix();
        }

        public abstract void applyToPath(Matrix r3, Path r4);
    }

    public static class PathQuadOperation extends PathOperation {

        @Deprecated
        public float controlX;

        @Deprecated
        public float controlY;

        @Deprecated
        public float endX;

        @Deprecated
        public float endY;

        public PathQuadOperation() {
        }

        static /* synthetic */ void access$200(PathQuadOperation r3, float r4) {
            r3.setControlX(r4);
        }

        static /* synthetic */ void access$300(PathQuadOperation r3, float r4) {
            r3.setControlY(r4);
        }

        static /* synthetic */ void access$400(PathQuadOperation r3, float r4) {
            r3.setEndX(r4);
        }

        static /* synthetic */ void access$500(PathQuadOperation r3, float r4) {
            r3.setEndY(r4);
        }

        private float getControlX() {
            return this.controlX;
        }

        private float getControlY() {
            return this.controlY;
        }

        private float getEndX() {
            return this.endX;
        }

        private float getEndY() {
            return this.endY;
        }

        private void setControlX(float r3) {
            this.controlX = r3;
        }

        private void setControlY(float r3) {
            this.controlY = r3;
        }

        private void setEndX(float r3) {
            this.endX = r3;
        }

        private void setEndY(float r3) {
            this.endY = r3;
        }

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        public void applyToPath(@NonNull Matrix r5, @NonNull Path r6) {
            Matrix r3 = this.matrix;
            r5.invert(r3);
            r6.transform(r3);
            r6.quadTo(getControlX(), getControlY(), getEndX(), getEndY());
            r6.transform(r5);
        }
    }

    static abstract class ShadowCompatOperation {
        static final Matrix IDENTITY_MATRIX = null;
        final Matrix renderMatrix;

        static {
            IDENTITY_MATRIX = new Matrix();
        }

        ShadowCompatOperation() {
            this.renderMatrix = new Matrix();
        }

        public abstract void draw(Matrix r3, ShadowRenderer r4, int r5, Canvas r6);

        public final void draw(ShadowRenderer r3, int r4, Canvas r5) {
            draw(IDENTITY_MATRIX, r3, r4, r5);
        }
    }

    public ShapePath() {
        this.operations = new ArrayList();
        this.shadowCompatOperations = new ArrayList();
        reset(0.0f, 0.0f);
    }

    private void addConnectingShadowIfNecessary(float r7) {
        if (getCurrentShadowAngle() == r7) goto L10;
        float r3 = ((r7 - getCurrentShadowAngle()) + 360.0f) % 360.0f;
        if (r3 <= ANGLE_LEFT) goto L8;
        return;
    L8:
        PathArcOperation r4 = new PathArcOperation(getEndX(), getEndY(), getEndX(), getEndY());
        PathArcOperation.access$600(r4, getCurrentShadowAngle());
        PathArcOperation.access$700(r4, r3);
        this.shadowCompatOperations.add(new ArcShadowOperation(r4));
        setCurrentShadowAngle(r7);
        return;
    }

    private void addShadowCompatOperation(ShadowCompatOperation r3, float r4, float r5) {
        addConnectingShadowIfNecessary(r4);
        this.shadowCompatOperations.add(r3);
        setCurrentShadowAngle(r5);
    }

    private float getCurrentShadowAngle() {
        return this.currentShadowAngle;
    }

    private float getEndShadowAngle() {
        return this.endShadowAngle;
    }

    private void setCurrentShadowAngle(float r3) {
        this.currentShadowAngle = r3;
    }

    private void setEndShadowAngle(float r3) {
        this.endShadowAngle = r3;
    }

    private void setEndX(float r3) {
        this.endX = r3;
    }

    private void setEndY(float r3) {
        this.endY = r3;
    }

    private void setStartX(float r3) {
        this.startX = r3;
    }

    private void setStartY(float r3) {
        this.startY = r3;
    }

    public void addArc(float r5, float r6, float r7, float r8, float r9, float r10) {
        PathArcOperation r3 = new PathArcOperation(r5, r6, r7, r8);
        PathArcOperation.access$600(r3, r9);
        PathArcOperation.access$700(r3, r10);
        this.operations.add(r3);
        ArcShadowOperation r4 = new ArcShadowOperation(r3);
        float r11 = r9 + r10;
        if (r10 >= 0.0f) goto L5;
        boolean r12 = true;
    L7:
        if (r12 == false) goto L9;
        r9 = (r9 + ANGLE_LEFT) % 360.0f;
    L9:
        if (r12 == false) goto L11;
        float r13 = (ANGLE_LEFT + r11) % 360.0f;
    L12:
        addShadowCompatOperation(r4, r9, r13);
        double r14 = r11;
        setEndX(((r5 + r7) * 0.5f) + (((r7 - r5) / 2.0f) * ((float) Math.cos(Math.toRadians(r14)))));
        setEndY(((r6 + r8) * 0.5f) + (((r8 - r6) / 2.0f) * ((float) Math.sin(Math.toRadians(r14)))));
        return;
    L11:
        r13 = r11;
        goto L12
    L5:
        r12 = false;
        goto L7
    }

    public void applyToPath(Matrix r4, Path r5) {
        int r3 = this.operations.size();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        this.operations.get(r6).applyToPath(r4, r5);
        r6 = r6 + 1;
        goto L3
    }

    boolean containsIncompatibleShadowOp() {
        return this.containsIncompatibleShadowOp;
    }

    @NonNull
    ShadowCompatOperation createShadowCompatOperation(Matrix r3) {
        addConnectingShadowIfNecessary(getEndShadowAngle());
        final Matrix r4 = new Matrix(r3);
        final ArrayList r5 = new ArrayList(this.shadowCompatOperations);
        return new AnonymousClass1(this, r5, r4);
    }

    @RequiresApi(21)
    public void cubicToPoint(float r8, float r9, float r10, float r11, float r12, float r13) {
        PathCubicOperation r3 = new PathCubicOperation(r8, r9, r10, r11, r12, r13);
        this.operations.add(r3);
        this.containsIncompatibleShadowOp = true;
        setEndX(r12);
        setEndY(r13);
    }

    float getEndX() {
        return this.endX;
    }

    float getEndY() {
        return this.endY;
    }

    float getStartX() {
        return this.startX;
    }

    float getStartY() {
        return this.startY;
    }

    public void lineTo(float r5, float r6) {
        PathLineOperation r3 = new PathLineOperation();
        PathLineOperation.access$002(r3, r5);
        PathLineOperation.access$102(r3, r6);
        this.operations.add(r3);
        LineShadowOperation r4 = new LineShadowOperation(r3, getEndX(), getEndY());
        addShadowCompatOperation(r4, r4.getAngle() + ANGLE_UP, r4.getAngle() + ANGLE_UP);
        setEndX(r5);
        setEndY(r6);
    }

    @RequiresApi(21)
    public void quadToPoint(float r3, float r4, float r5, float r6) {
        PathQuadOperation r7 = new PathQuadOperation();
        PathQuadOperation.access$200(r7, r3);
        PathQuadOperation.access$300(r7, r4);
        PathQuadOperation.access$400(r7, r5);
        PathQuadOperation.access$500(r7, r6);
        this.operations.add(r7);
        this.containsIncompatibleShadowOp = true;
        setEndX(r5);
        setEndY(r6);
    }

    public void reset(float r3, float r4) {
        reset(r3, r4, ANGLE_UP, 0.0f);
    }

    public void reset(float r3, float r4, float r5, float r6) {
        setStartX(r3);
        setStartY(r4);
        setEndX(r3);
        setEndY(r4);
        setCurrentShadowAngle(r5);
        setEndShadowAngle((r5 + r6) % 360.0f);
        this.operations.clear();
        this.shadowCompatOperations.clear();
        this.containsIncompatibleShadowOp = false;
    }

    public ShapePath(float r3, float r4) {
        this.operations = new ArrayList();
        this.shadowCompatOperations = new ArrayList();
        reset(r3, r4);
    }

    public void lineTo(float r6, float r7, float r8, float r9) {
        if (Math.abs(r6 - getEndX()) >= 0.001f) goto L7;
        if (Math.abs(r7 - getEndY()) >= 0.001f) goto L7;
    L10:
        lineTo(r8, r9);
        return;
    L7:
        if (Math.abs(r6 - r8) < 0.001f) goto L9;
    L12:
        PathLineOperation r3 = new PathLineOperation();
        PathLineOperation.access$002(r3, r6);
        PathLineOperation.access$102(r3, r7);
        this.operations.add(r3);
        PathLineOperation r4 = new PathLineOperation();
        PathLineOperation.access$002(r4, r8);
        PathLineOperation.access$102(r4, r9);
        this.operations.add(r4);
        InnerCornerShadowOperation r5 = new InnerCornerShadowOperation(r3, r4, getEndX(), getEndY());
        if (r5.getSweepAngle() <= 0.0f) goto L16;
        lineTo(r6, r7);
        lineTo(r8, r9);
        return;
    L16:
        addShadowCompatOperation(r5, r5.getStartAngle() + ANGLE_UP, r5.getEndAngle() + ANGLE_UP);
        setEndX(r8);
        setEndY(r9);
        return;
    L9:
        if (Math.abs(r7 - r9) >= 0.001f) goto L12;
        goto L10
    }
}
