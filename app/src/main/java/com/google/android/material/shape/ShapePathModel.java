package com.google.android.material.shape;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class ShapePathModel extends ShapeAppearanceModel {
    public ShapePathModel() {
    }

    @Deprecated
    public void setAllCorners(CornerTreatment r3) {
        this.topLeftCorner = r3;
        this.topRightCorner = r3;
        this.bottomRightCorner = r3;
        this.bottomLeftCorner = r3;
    }

    @Deprecated
    public void setAllEdges(EdgeTreatment r3) {
        this.leftEdge = r3;
        this.topEdge = r3;
        this.rightEdge = r3;
        this.bottomEdge = r3;
    }

    @Deprecated
    public void setBottomEdge(EdgeTreatment r3) {
        this.bottomEdge = r3;
    }

    @Deprecated
    public void setBottomLeftCorner(CornerTreatment r3) {
        this.bottomLeftCorner = r3;
    }

    @Deprecated
    public void setBottomRightCorner(CornerTreatment r3) {
        this.bottomRightCorner = r3;
    }

    @Deprecated
    public void setCornerTreatments(CornerTreatment r3, CornerTreatment r4, CornerTreatment r5, CornerTreatment r6) {
        this.topLeftCorner = r3;
        this.topRightCorner = r4;
        this.bottomRightCorner = r5;
        this.bottomLeftCorner = r6;
    }

    @Deprecated
    public void setEdgeTreatments(EdgeTreatment r3, EdgeTreatment r4, EdgeTreatment r5, EdgeTreatment r6) {
        this.leftEdge = r3;
        this.topEdge = r4;
        this.rightEdge = r5;
        this.bottomEdge = r6;
    }

    @Deprecated
    public void setLeftEdge(EdgeTreatment r3) {
        this.leftEdge = r3;
    }

    @Deprecated
    public void setRightEdge(EdgeTreatment r3) {
        this.rightEdge = r3;
    }

    @Deprecated
    public void setTopEdge(EdgeTreatment r3) {
        this.topEdge = r3;
    }

    @Deprecated
    public void setTopLeftCorner(CornerTreatment r3) {
        this.topLeftCorner = r3;
    }

    @Deprecated
    public void setTopRightCorner(CornerTreatment r3) {
        this.topRightCorner = r3;
    }
}
