package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ActionBarContainer extends FrameLayout {
    private View mActionBarView;
    Drawable mBackground;
    private View mContextView;
    private int mHeight;
    boolean mIsSplit;
    boolean mIsStacked;
    private boolean mIsTransitioning;
    Drawable mSplitBackground;
    Drawable mStackedBackground;
    private View mTabContainer;

    @RequiresApi(21)
    private static class Api21Impl {
        private Api21Impl() {
        }

        public static void invalidateOutline(ActionBarContainer r3) {
            r3.invalidateOutline();
        }
    }

    public ActionBarContainer(Context r3) {
        this(r3, null);
    }

    private int getMeasuredHeightWithMargins(View r3) {
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        return (r3.getMeasuredHeight() + r4.topMargin) + r4.bottomMargin;
    }

    private boolean isCollapsed(View r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.getVisibility() != 8) goto L6;
        return true;
    L6:
        if (r3.getMeasuredHeight() == 0) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r3 = this.mBackground;
        if (r3 != null) goto L5;
    L7:
        Drawable r4 = this.mStackedBackground;
        if (r4 != null) goto L10;
    L12:
        Drawable r5 = this.mSplitBackground;
        if (r5 != null) goto L15;
        return;
    L15:
        if (r5.isStateful() == false) goto L19;
        this.mSplitBackground.setState(getDrawableState());
        return;
    L19:
        return;
    L10:
        if (r4.isStateful() == false) goto L12;
        this.mStackedBackground.setState(getDrawableState());
        goto L12
    L5:
        if (r3.isStateful() == false) goto L7;
        this.mBackground.setState(getDrawableState());
        goto L7
    }

    public View getTabContainer() {
        return this.mTabContainer;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable r3 = this.mBackground;
        if (r3 == null) goto L5;
        r3.jumpToCurrentState();
    L5:
        Drawable r4 = this.mStackedBackground;
        if (r4 == null) goto L8;
        r4.jumpToCurrentState();
    L8:
        Drawable r5 = this.mSplitBackground;
        if (r5 == null) goto L12;
        r5.jumpToCurrentState();
        return;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mActionBarView = findViewById(R.id.action_bar);
        this.mContextView = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent r3) {
        super.onHoverEvent(r3);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        if (this.mIsTransitioning == false) goto L5;
        return true;
    L5:
        if (super.onInterceptTouchEvent(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        super.onLayout(r6, r7, r8, r9, r10);
        View r11 = this.mTabContainer;
        boolean r3 = true;
        boolean r4 = false;
        if (r11 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r11 == null) goto L13;
        if (r11.getVisibility() == 8) goto L13;
        int r12 = getMeasuredHeight();
        FrameLayout.LayoutParams r13 = (FrameLayout.LayoutParams) r11.getLayoutParams();
        int r14 = r12 - r11.getMeasuredHeight();
        int r15 = r13.bottomMargin;
        r11.layout(r7, r14 - r15, r9, r12 - r15);
    L13:
        if (this.mIsSplit == false) goto L19;
        Drawable r16 = this.mSplitBackground;
        if (r16 == null) goto L17;
        r16.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    L35:
        if (r3 == false) goto L38;
        invalidate();
        return;
    L38:
        return;
    L17:
        r3 = r4;
        goto L35
    L19:
        if (this.mBackground != null) goto L21;
    L30:
        this.mIsStacked = r5;
        if (r5 == false) goto L17;
        Drawable r17 = this.mStackedBackground;
        if (r17 == null) goto L17;
        r17.setBounds(r11.getLeft(), r11.getTop(), r11.getRight(), r11.getBottom());
        goto L35
    L21:
        if (this.mActionBarView.getVisibility() != 0) goto L23;
        this.mBackground.setBounds(this.mActionBarView.getLeft(), this.mActionBarView.getTop(), this.mActionBarView.getRight(), this.mActionBarView.getBottom());
    L29:
        r4 = true;
        goto L30
    L23:
        View r18 = this.mContextView;
        if (r18 != null) goto L26;
    L28:
        this.mBackground.setBounds(0, 0, 0, 0);
        goto L29
    L26:
        if (r18.getVisibility() != 0) goto L28;
        this.mBackground.setBounds(this.mContextView.getLeft(), this.mContextView.getTop(), this.mContextView.getRight(), this.mContextView.getBottom());
        goto L29
    L5:
        if (r11.getVisibility() == 8) goto L7;
        r5 = true;
        goto L8
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int r4, int r5) {
        if (this.mActionBarView == null) goto L5;
    L9:
        super.onMeasure(r4, r5);
        if (this.mActionBarView == null) goto L33;
        int r6 = View.MeasureSpec.getMode(r5);
        View r3 = this.mTabContainer;
        if (r3 != null) goto L15;
        return;
    L15:
        if (r3.getVisibility() != 8) goto L17;
        return;
    L17:
        if (r6 != 1073741824) goto L19;
        return;
    L19:
        if (isCollapsed(this.mActionBarView) == true) goto L22;
        int r7 = getMeasuredHeightWithMargins(this.mActionBarView);
    L25:
        if (r6 != Integer.MIN_VALUE) goto L27;
        int r8 = View.MeasureSpec.getSize(r5);
    L28:
        setMeasuredDimension(getMeasuredWidth(), Math.min(r7 + getMeasuredHeightWithMargins(this.mTabContainer), r8));
        return;
    L27:
        r8 = Integer.MAX_VALUE;
        goto L28
    L22:
        if (isCollapsed(this.mContextView) == true) goto L24;
        r7 = getMeasuredHeightWithMargins(this.mContextView);
        goto L25
    L24:
        r7 = 0;
        goto L25
    L33:
        return;
    L5:
        if (View.MeasureSpec.getMode(r5) != Integer.MIN_VALUE) goto L9;
        int r9 = this.mHeight;
        if (r9 < 0) goto L9;
        r5 = View.MeasureSpec.makeMeasureSpec(Math.min(r9, View.MeasureSpec.getSize(r5)), Integer.MIN_VALUE);
        goto L9
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        super.onTouchEvent(r3);
        return true;
    }

    public void setPrimaryBackground(Drawable r5) {
        Drawable r3 = this.mBackground;
        if (r3 == null) goto L5;
        r3.setCallback(null);
        unscheduleDrawable(this.mBackground);
    L5:
        this.mBackground = r5;
        if (r5 == null) goto L10;
        r5.setCallback(this);
        View r6 = this.mActionBarView;
        if (r6 == null) goto L10;
        this.mBackground.setBounds(r6.getLeft(), this.mActionBarView.getTop(), this.mActionBarView.getRight(), this.mActionBarView.getBottom());
    L10:
        boolean r4 = false;
        if (this.mIsSplit == false) goto L16;
        if (this.mSplitBackground != null) goto L20;
    L14:
        r4 = true;
    L20:
        setWillNotDraw(r4);
        invalidate();
        Api21Impl.invalidateOutline(this);
        return;
    L16:
        if (this.mBackground != null) goto L20;
        if (this.mStackedBackground != null) goto L20;
        goto L20
    }

    public void setSplitBackground(Drawable r4) {
        Drawable r3 = this.mSplitBackground;
        if (r3 == null) goto L5;
        r3.setCallback(null);
        unscheduleDrawable(this.mSplitBackground);
    L5:
        this.mSplitBackground = r4;
        boolean r5 = false;
        if (r4 == null) goto L13;
        r4.setCallback(this);
        if (this.mIsSplit == false) goto L13;
        Drawable r6 = this.mSplitBackground;
        if (r6 == null) goto L13;
        r6.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    L13:
        if (this.mIsSplit == false) goto L18;
        if (this.mSplitBackground != null) goto L22;
    L16:
        r5 = true;
    L22:
        setWillNotDraw(r5);
        invalidate();
        Api21Impl.invalidateOutline(this);
        return;
    L18:
        if (this.mBackground != null) goto L22;
        if (this.mStackedBackground != null) goto L22;
        goto L22
    }

    public void setStackedBackground(Drawable r5) {
        Drawable r3 = this.mStackedBackground;
        if (r3 == null) goto L5;
        r3.setCallback(null);
        unscheduleDrawable(this.mStackedBackground);
    L5:
        this.mStackedBackground = r5;
        if (r5 == null) goto L12;
        r5.setCallback(this);
        if (this.mIsStacked == false) goto L12;
        Drawable r6 = this.mStackedBackground;
        if (r6 == null) goto L12;
        r6.setBounds(this.mTabContainer.getLeft(), this.mTabContainer.getTop(), this.mTabContainer.getRight(), this.mTabContainer.getBottom());
    L12:
        boolean r4 = false;
        if (this.mIsSplit == false) goto L18;
        if (this.mSplitBackground != null) goto L22;
    L16:
        r4 = true;
    L22:
        setWillNotDraw(r4);
        invalidate();
        Api21Impl.invalidateOutline(this);
        return;
    L18:
        if (this.mBackground != null) goto L22;
        if (this.mStackedBackground != null) goto L22;
        goto L22
    }

    public void setTabContainer(ScrollingTabContainerView r3) {
        View r4 = this.mTabContainer;
        if (r4 == null) goto L5;
        removeView(r4);
    L5:
        this.mTabContainer = r3;
        if (r3 == null) goto L9;
        addView(r3);
        ViewGroup.LayoutParams r5 = r3.getLayoutParams();
        r5.width = -1;
        r5.height = -2;
        r3.setAllowCollapse(false);
        return;
    }

    public void setTransitioning(boolean r3) {
        this.mIsTransitioning = r3;
        if (r3 == false) goto L5;
        int r4 = 393216;
    L6:
        setDescendantFocusability(r4);
        return;
    L5:
        r4 = 262144;
        goto L6
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        if (r3 != 0) goto L5;
        boolean r4 = true;
    L6:
        Drawable r5 = this.mBackground;
        if (r5 == null) goto L9;
        r5.setVisible(r4, false);
    L9:
        Drawable r6 = this.mStackedBackground;
        if (r6 == null) goto L12;
        r6.setVisible(r4, false);
    L12:
        Drawable r7 = this.mSplitBackground;
        if (r7 == null) goto L16;
        r7.setVisible(r4, false);
        return;
    L16:
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View r3, ActionMode.Callback r4) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@NonNull Drawable r3) {
        if (r3 != this.mBackground) goto L7;
        if (this.mIsSplit == true) goto L7;
        return true;
    L7:
        if (r3 != this.mStackedBackground) goto L11;
        if (this.mIsStacked == false) goto L11;
        return true;
    L11:
        if (r3 != this.mSplitBackground) goto L15;
        if (this.mIsSplit == false) goto L15;
        return true;
    L15:
        if (super.verifyDrawable(r3) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public ActionBarContainer(Context r3, AttributeSet r4) {
        super(r3, r4);
        setBackground(new ActionBarBackgroundDrawable(this));
        TypedArray r5 = r3.obtainStyledAttributes(r4, R.styleable.ActionBar);
        this.mBackground = r5.getDrawable(R.styleable.ActionBar_background);
        this.mStackedBackground = r5.getDrawable(R.styleable.ActionBar_backgroundStacked);
        this.mHeight = r5.getDimensionPixelSize(R.styleable.ActionBar_height, -1);
        boolean r6 = true;
        if (getId() != R.id.split_action_bar) goto L5;
        this.mIsSplit = true;
        this.mSplitBackground = r5.getDrawable(R.styleable.ActionBar_backgroundSplit);
    L5:
        r5.recycle();
        if (this.mIsSplit == false) goto L12;
        if (this.mSplitBackground == null) goto L15;
    L10:
        r6 = false;
    L15:
        setWillNotDraw(r6);
        return;
    L12:
        if (this.mBackground != null) goto L10;
        if (this.mStackedBackground != null) goto L10;
        goto L10
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View r3, ActionMode.Callback r4, int r5) {
        if (r5 != 0) goto L4;
        return null;
    L4:
        return super.startActionModeForChild(r3, r4, r5);
    }
}
