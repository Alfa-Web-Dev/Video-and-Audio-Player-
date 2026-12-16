package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PercentFrameLayout extends FrameLayout {
    private final PercentLayoutHelper mHelper;

    @Deprecated
    public static class LayoutParams extends FrameLayout.LayoutParams implements PercentLayoutHelper.PercentLayoutParams {
        private PercentLayoutHelper.PercentLayoutInfo mPercentLayoutInfo;

        public LayoutParams(Context r3, AttributeSet r4) {
            super(r3, r4);
            this.mPercentLayoutInfo = PercentLayoutHelper.getPercentLayoutInfo(r3, r4);
        }

        @Override // androidx.percentlayout.widget.PercentLayoutHelper.PercentLayoutParams
        public PercentLayoutHelper.PercentLayoutInfo getPercentLayoutInfo() {
            if (this.mPercentLayoutInfo != null) goto L6;
            this.mPercentLayoutInfo = new PercentLayoutHelper.PercentLayoutInfo();
        L6:
            return this.mPercentLayoutInfo;
        }

        @Override // android.view.ViewGroup.LayoutParams
        protected void setBaseAttributes(TypedArray r3, int r4, int r5) {
            PercentLayoutHelper.fetchWidthAndHeight(this, r3, r4, r5);
        }

        public LayoutParams(int r3, int r4) {
            super(r3, r4);
        }

        public LayoutParams(int r3, int r4, int r5) {
            super(r3, r4, r5);
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r3) {
            super(r3);
        }

        public LayoutParams(FrameLayout.LayoutParams r3) {
            super(r3);
            ((FrameLayout.LayoutParams) this).gravity = r3.gravity;
        }

        @RequiresApi(19)
        public LayoutParams(LayoutParams r3) {
            this(r3);
            this.mPercentLayoutInfo = r3.mPercentLayoutInfo;
        }
    }

    public PercentFrameLayout(Context r3) {
        super(r3);
        this.mHelper = new PercentLayoutHelper(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return generateLayoutParams(r3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
        this.mHelper.restoreOriginalParams();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        this.mHelper.adjustChildren(r3, r4);
        super.onMeasure(r3, r4);
        if (this.mHelper.handleMeasuredStateTooSmall() == false) goto L6;
        super.onMeasure(r3, r4);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ FrameLayout.LayoutParams generateLayoutParams(AttributeSet r3) {
        return generateLayoutParams(r3);
    }

    public PercentFrameLayout(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mHelper = new PercentLayoutHelper(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    public PercentFrameLayout(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mHelper = new PercentLayoutHelper(this);
    }
}
