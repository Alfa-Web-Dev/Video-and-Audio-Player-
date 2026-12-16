package androidx.core.graphics;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class PathSegment {
    private final PointF mEnd;
    private final float mEndFraction;
    private final PointF mStart;
    private final float mStartFraction;

    public PathSegment(@NonNull PointF r3, float r4, @NonNull PointF r5, float r6) {
        this.mStart = (PointF) Preconditions.checkNotNull(r3, "start == null");
        this.mStartFraction = r4;
        this.mEnd = (PointF) Preconditions.checkNotNull(r5, "end == null");
        this.mEndFraction = r6;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PathSegment) == true) goto L8;
        return false;
    L8:
        PathSegment r6 = (PathSegment) r5;
        if (Float.compare(this.mStartFraction, r6.mStartFraction) == 0) goto L11;
    L17:
        return false;
    L11:
        if (Float.compare(this.mEndFraction, r6.mEndFraction) != 0) goto L17;
        if (this.mStart.equals(r6.mStart) == false) goto L17;
        if (this.mEnd.equals(r6.mEnd) == false) goto L17;
        return true;
    }

    @NonNull
    public PointF getEnd() {
        return this.mEnd;
    }

    public float getEndFraction() {
        return this.mEndFraction;
    }

    @NonNull
    public PointF getStart() {
        return this.mStart;
    }

    public float getStartFraction() {
        return this.mStartFraction;
    }

    public int hashCode() {
        int r3 = this.mStart.hashCode() * 31;
        float r4 = this.mStartFraction;
        int r5 = 0;
        if (r4 == 0.0f) goto L5;
        int r6 = Float.floatToIntBits(r4);
    L6:
        int r7 = (((r3 + r6) * 31) + this.mEnd.hashCode()) * 31;
        float r8 = this.mEndFraction;
        if (r8 == 0.0f) goto L10;
        r5 = Float.floatToIntBits(r8);
    L10:
        return r7 + r5;
    L5:
        r6 = 0;
        goto L6
    }

    public String toString() {
        return "PathSegment{start=" + this.mStart + ", startFraction=" + this.mStartFraction + ", end=" + this.mEnd + ", endFraction=" + this.mEndFraction + '}';
    }
}
