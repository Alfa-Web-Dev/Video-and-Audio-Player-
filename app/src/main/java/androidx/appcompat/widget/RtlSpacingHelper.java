package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
class RtlSpacingHelper {
    public static final int UNDEFINED = Integer.MIN_VALUE;
    private int mEnd;
    private int mExplicitLeft;
    private int mExplicitRight;
    private boolean mIsRelative;
    private boolean mIsRtl;
    private int mLeft;
    private int mRight;
    private int mStart;

    RtlSpacingHelper() {
        this.mLeft = 0;
        this.mRight = 0;
        this.mStart = Integer.MIN_VALUE;
        this.mEnd = Integer.MIN_VALUE;
        this.mExplicitLeft = 0;
        this.mExplicitRight = 0;
        this.mIsRtl = false;
        this.mIsRelative = false;
    }

    public int getEnd() {
        if (this.mIsRtl == false) goto L7;
        return this.mLeft;
    L7:
        return this.mRight;
    }

    public int getLeft() {
        return this.mLeft;
    }

    public int getRight() {
        return this.mRight;
    }

    public int getStart() {
        if (this.mIsRtl == false) goto L7;
        return this.mRight;
    L7:
        return this.mLeft;
    }

    public void setAbsolute(int r3, int r4) {
        this.mIsRelative = false;
        if (r3 == Integer.MIN_VALUE) goto L5;
        this.mExplicitLeft = r3;
        this.mLeft = r3;
    L5:
        if (r4 == Integer.MIN_VALUE) goto L8;
        this.mExplicitRight = r4;
        this.mRight = r4;
        return;
    }

    public void setDirection(boolean r3) {
        if (r3 != this.mIsRtl) goto L5;
        return;
    L5:
        this.mIsRtl = r3;
        if (this.mIsRelative == true) goto L8;
        this.mLeft = this.mExplicitLeft;
        this.mRight = this.mExplicitRight;
        return;
    L8:
        if (r3 == false) goto L19;
        int r4 = this.mEnd;
        if (r4 != Integer.MIN_VALUE) goto L13;
        r4 = this.mExplicitLeft;
    L13:
        this.mLeft = r4;
        int r5 = this.mStart;
        if (r5 != Integer.MIN_VALUE) goto L17;
        r5 = this.mExplicitRight;
    L17:
        this.mRight = r5;
        return;
    L19:
        int r6 = this.mStart;
        if (r6 != Integer.MIN_VALUE) goto L23;
        r6 = this.mExplicitLeft;
    L23:
        this.mLeft = r6;
        int r7 = this.mEnd;
        if (r7 != Integer.MIN_VALUE) goto L27;
        r7 = this.mExplicitRight;
    L27:
        this.mRight = r7;
    }

    public void setRelative(int r3, int r4) {
        this.mStart = r3;
        this.mEnd = r4;
        this.mIsRelative = true;
        if (this.mIsRtl == false) goto L9;
        if (r4 == Integer.MIN_VALUE) goto L6;
        this.mLeft = r4;
    L6:
        if (r3 == Integer.MIN_VALUE) goto L14;
        this.mRight = r3;
        return;
    L14:
        return;
    L9:
        if (r3 == Integer.MIN_VALUE) goto L11;
        this.mLeft = r3;
    L11:
        if (r4 == Integer.MIN_VALUE) goto L15;
        this.mRight = r4;
        return;
    }
}
