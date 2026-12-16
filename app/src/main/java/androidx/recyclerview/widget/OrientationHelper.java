package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OrientationHelper {
    public static final int HORIZONTAL = 0;
    private static final int INVALID_SIZE = Integer.MIN_VALUE;
    public static final int VERTICAL = 1;
    private int mLastTotalSpace;
    protected final RecyclerView.LayoutManager mLayoutManager;
    final Rect mTmpRect;

    /* synthetic */ OrientationHelper(RecyclerView.LayoutManager r3, AnonymousClass1 r4) {
        this(r3);
    }

    public static OrientationHelper createHorizontalHelper(final RecyclerView.LayoutManager r3) {
        return new AnonymousClass1(r3);
    }

    public static OrientationHelper createOrientationHelper(RecyclerView.LayoutManager r3, int r4) {
        if (r4 == 0) goto L10;
        if (r4 != 1) goto L8;
        return createVerticalHelper(r3);
    L8:
        throw new IllegalArgumentException("invalid orientation");
    L10:
        return createHorizontalHelper(r3);
    }

    public static OrientationHelper createVerticalHelper(final RecyclerView.LayoutManager r3) {
        return new AnonymousClass2(r3);
    }

    public abstract int getDecoratedEnd(View r3);

    public abstract int getDecoratedMeasurement(View r3);

    public abstract int getDecoratedMeasurementInOther(View r3);

    public abstract int getDecoratedStart(View r3);

    public abstract int getEnd();

    public abstract int getEndAfterPadding();

    public abstract int getEndPadding();

    public RecyclerView.LayoutManager getLayoutManager() {
        return this.mLayoutManager;
    }

    public abstract int getMode();

    public abstract int getModeInOther();

    public abstract int getStartAfterPadding();

    public abstract int getTotalSpace();

    public int getTotalSpaceChange() {
        if (Integer.MIN_VALUE != this.mLastTotalSpace) goto L7;
        return 0;
    L7:
        return getTotalSpace() - this.mLastTotalSpace;
    }

    public abstract int getTransformedEndWithDecoration(View r3);

    public abstract int getTransformedStartWithDecoration(View r3);

    public abstract void offsetChild(View r3, int r4);

    public abstract void offsetChildren(int r3);

    public void onLayoutComplete() {
        this.mLastTotalSpace = getTotalSpace();
    }

    private OrientationHelper(RecyclerView.LayoutManager r3) {
        this.mLastTotalSpace = Integer.MIN_VALUE;
        this.mTmpRect = new Rect();
        this.mLayoutManager = r3;
    }
}
