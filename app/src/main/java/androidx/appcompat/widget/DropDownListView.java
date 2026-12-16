package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.widget.ListViewAutoScrollHelper;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class DropDownListView extends ListView {
    public static final int INVALID_POSITION = -1;
    public static final int NO_POSITION = -1;
    private ViewPropertyAnimatorCompat mClickAnimation;
    private boolean mDrawsInPressedState;
    private boolean mHijackFocus;
    private boolean mListSelectionHidden;
    private int mMotionPosition;
    ResolveHoverRunnable mResolveHoverRunnable;
    private ListViewAutoScrollHelper mScrollHelper;
    private int mSelectionBottomPadding;
    private int mSelectionLeftPadding;
    private int mSelectionRightPadding;
    private int mSelectionTopPadding;
    private GateKeeperDrawable mSelector;
    private final Rect mSelectorRect;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static void drawableHotspotChanged(View r3, float r4, float r5) {
            r3.drawableHotspotChanged(r4, r5);
        }
    }

    @RequiresApi(30)
    static class Api30Impl {
        private static boolean sHasMethods;
        private static Method sPositionSelector;
        private static Method sSetNextSelectedPositionInt;
        private static Method sSetSelectedPositionInt;

        static {
            Class r3 = Integer.TYPE;     // Catch: NoSuchMethodException -> L5
            Class r5 = Boolean.TYPE;     // Catch: NoSuchMethodException -> L5
            Class r6 = Float.TYPE;     // Catch: NoSuchMethodException -> L5
            Method r4 = AbsListView.class.getDeclaredMethod("positionSelector", new Class[]{r3, View.class, r5, r6, r6});     // Catch: NoSuchMethodException -> L5
            sPositionSelector = r4;     // Catch: NoSuchMethodException -> L5
            r4.setAccessible(true);     // Catch: NoSuchMethodException -> L5
            Method r7 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", new Class[]{r3});     // Catch: NoSuchMethodException -> L5
            sSetSelectedPositionInt = r7;     // Catch: NoSuchMethodException -> L5
            r7.setAccessible(true);     // Catch: NoSuchMethodException -> L5
            Method r8 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", new Class[]{r3});     // Catch: NoSuchMethodException -> L5
            sSetNextSelectedPositionInt = r8;     // Catch: NoSuchMethodException -> L5
            r8.setAccessible(true);     // Catch: NoSuchMethodException -> L5
            sHasMethods = true;     // Catch: NoSuchMethodException -> L5
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
        }

        private Api30Impl() {
        }

        static boolean canPositionSelectorForHoveredItem() {
            return sHasMethods;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void positionSelectorForHoveredItem(DropDownListView r4, int r5, View r6) {
            sPositionSelector.invoke(r4, new Object[]{Integer.valueOf(r5), r6, Boolean.FALSE, -1, -1});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7
            sSetSelectedPositionInt.invoke(r4, new Object[]{Integer.valueOf(r5)});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7
            sSetNextSelectedPositionInt.invoke(r4, new Object[]{Integer.valueOf(r5)});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7
            return;
        L7:
            e = move-exception;
            e.printStackTrace();
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
        }
    }

    @RequiresApi(33)
    static class Api33Impl {
        private Api33Impl() {
        }

        @DoNotInline
        static boolean isSelectedChildViewEnabled(AbsListView r3) {
            return r3.isSelectedChildViewEnabled();
        }

        @DoNotInline
        static void setSelectedChildViewEnabled(AbsListView r3, boolean r4) {
            r3.setSelectedChildViewEnabled(r4);
        }
    }

    private static class GateKeeperDrawable extends DrawableWrapperCompat {
        private boolean mEnabled;

        GateKeeperDrawable(Drawable r3) {
            super(r3);
            this.mEnabled = true;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas r3) {
            if (this.mEnabled == false) goto L6;
            super.draw(r3);
            return;
        }

        void setEnabled(boolean r3) {
            this.mEnabled = r3;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void setHotspot(float r3, float r4) {
            if (this.mEnabled == false) goto L6;
            super.setHotspot(r3, r4);
            return;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void setHotspotBounds(int r3, int r4, int r5, int r6) {
            if (this.mEnabled == false) goto L6;
            super.setHotspotBounds(r3, r4, r5, r6);
            return;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public boolean setState(int[] r3) {
            if (this.mEnabled == true) goto L5;
            return false;
        L5:
            return super.setState(r3);
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public boolean setVisible(boolean r3, boolean r4) {
            if (this.mEnabled == true) goto L5;
            return false;
        L5:
            return super.setVisible(r3, r4);
        }
    }

    static class PreApi33Impl {
        private static final Field sIsChildViewEnabled = null;

        static {
            Field r3 = null;
            r3 = AbsListView.class.getDeclaredField("mIsChildViewEnabled");     // Catch: NoSuchFieldException -> L5
            r3.setAccessible(true);     // Catch: NoSuchFieldException -> L5
        L7:
            sIsChildViewEnabled = r3;
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
            goto L7
        }

        private PreApi33Impl() {
        }

        static boolean isSelectedChildViewEnabled(AbsListView r3) {
            Field r4 = sIsChildViewEnabled;
            if (r4 == null) goto L12;
            return r4.getBoolean(r3);
        L6:
            e = move-exception;
            e.printStackTrace();
            return false;
        L12:
            return false;
        }

        static void setSelectedChildViewEnabled(AbsListView r3, boolean r4) {
            Field r5 = sIsChildViewEnabled;
            if (r5 == null) goto L11;
            r5.set(r3, Boolean.valueOf(r4));     // Catch: IllegalAccessException -> L6
            return;
        L6:
            e = move-exception;
            e.printStackTrace();
            return;
        }
    }

    private class ResolveHoverRunnable implements Runnable {
        final /* synthetic */ DropDownListView this$0;

        ResolveHoverRunnable(DropDownListView r3) {
            this.this$0 = r3;
        }

        public void cancel() {
            DropDownListView r3 = this.this$0;
            r3.mResolveHoverRunnable = null;
            r3.removeCallbacks(this);
        }

        public void post() {
            this.this$0.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView r3 = this.this$0;
            r3.mResolveHoverRunnable = null;
            r3.drawableStateChanged();
        }
    }

    DropDownListView(@NonNull Context r3, boolean r4) {
        super(r3, null, R.attr.dropDownListViewStyle);
        this.mSelectorRect = new Rect();
        this.mSelectionLeftPadding = 0;
        this.mSelectionTopPadding = 0;
        this.mSelectionRightPadding = 0;
        this.mSelectionBottomPadding = 0;
        this.mHijackFocus = r4;
        setCacheColorHint(0);
    }

    private void clearPressedItem() {
        this.mDrawsInPressedState = false;
        setPressed(false);
        drawableStateChanged();
        View r3 = getChildAt(this.mMotionPosition - getFirstVisiblePosition());
        if (r3 == null) goto L5;
        r3.setPressed(false);
    L5:
        ViewPropertyAnimatorCompat r4 = this.mClickAnimation;
        if (r4 == null) goto L9;
        r4.cancel();
        this.mClickAnimation = null;
        return;
    }

    private void clickPressedItem(View r3, int r4) {
        performItemClick(r3, r4, getItemIdAtPosition(r4));
    }

    private void drawSelectorCompat(Canvas r3) {
        if (this.mSelectorRect.isEmpty() == true) goto L8;
        Drawable r4 = getSelector();
        if (r4 == null) goto L9;
        r4.setBounds(this.mSelectorRect);
        r4.draw(r3);
        return;
    L9:
        return;
    }

    private void positionSelectorCompat(int r6, View r7) {
        Rect r3 = this.mSelectorRect;
        r3.set(r7.getLeft(), r7.getTop(), r7.getRight(), r7.getBottom());
        r3.left -= this.mSelectionLeftPadding;
        r3.top -= this.mSelectionTopPadding;
        r3.right += this.mSelectionRightPadding;
        r3.bottom += this.mSelectionBottomPadding;
        boolean r4 = superIsSelectedChildViewEnabled();
        if (r7.isEnabled() == r4) goto L8;
        superSetSelectedChildViewEnabled(!r4);
        if (r6 == (-1)) goto L9;
        refreshDrawableState();
        return;
    L9:
        return;
    }

    private void positionSelectorLikeFocusCompat(int r5, View r6) {
        Drawable r3 = getSelector();
        boolean r4 = true;
        if (r3 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == false) goto L10;
        r3.setVisible(false, false);
    L10:
        positionSelectorCompat(r5, r6);
        if (r7 == false) goto L18;
        Rect r8 = this.mSelectorRect;
        float r9 = r8.exactCenterX();
        float r10 = r8.exactCenterY();
        if (getVisibility() == 0) goto L16;
        r4 = false;
    L16:
        r3.setVisible(r4, false);
        DrawableCompat.setHotspot(r3, r9, r10);
        return;
    L18:
        return;
    L5:
        if (r5 == (-1)) goto L7;
        r7 = true;
        goto L8
    }

    private void positionSelectorLikeTouchCompat(int r3, View r4, float r5, float r6) {
        positionSelectorLikeFocusCompat(r3, r4);
        Drawable r7 = getSelector();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r3 == (-1)) goto L9;
        DrawableCompat.setHotspot(r7, r5, r6);
        return;
    }

    private void setPressedItem(View r5, int r6, float r7, float r8) {
        this.mDrawsInPressedState = true;
        Api21Impl.drawableHotspotChanged(this, r7, r8);
        if (isPressed() == true) goto L5;
        setPressed(true);
    L5:
        layoutChildren();
        int r3 = this.mMotionPosition;
        if (r3 == (-1)) goto L13;
        View r4 = getChildAt(r3 - getFirstVisiblePosition());
        if (r4 == null) goto L13;
        if (r4 == r5) goto L13;
        if (r4.isPressed() == false) goto L13;
        r4.setPressed(false);
    L13:
        this.mMotionPosition = r6;
        Api21Impl.drawableHotspotChanged(r5, r7 - r5.getLeft(), r8 - r5.getTop());
        if (r5.isPressed() == true) goto L16;
        r5.setPressed(true);
    L16:
        positionSelectorLikeTouchCompat(r6, r5, r7, r8);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private void setSelectorEnabled(boolean r3) {
        GateKeeperDrawable r4 = this.mSelector;
        if (r4 == null) goto L6;
        r4.setEnabled(r3);
        return;
    }

    private boolean superIsSelectedChildViewEnabled() {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return Api33Impl.isSelectedChildViewEnabled(this);
    L7:
        return PreApi33Impl.isSelectedChildViewEnabled(this);
    }

    private void superSetSelectedChildViewEnabled(boolean r3) {
        if (Build.VERSION.SDK_INT < 33) goto L6;
        Api33Impl.setSelectedChildViewEnabled(this, r3);
        return;
    L6:
        PreApi33Impl.setSelectedChildViewEnabled(this, r3);
    }

    private boolean touchModeDrawsInPressedStateCompat() {
        return this.mDrawsInPressedState;
    }

    private void updateSelectorStateCompat() {
        Drawable r3 = getSelector();
        if (r3 != null) goto L5;
        return;
    L5:
        if (touchModeDrawsInPressedStateCompat() == true) goto L7;
        return;
    L7:
        if (isPressed() == false) goto L12;
        r3.setState(getDrawableState());
        return;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r3) {
        drawSelectorCompat(r3);
        super.dispatchDraw(r3);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.mResolveHoverRunnable == null) goto L5;
        return;
    L5:
        super.drawableStateChanged();
        setSelectorEnabled(true);
        updateSelectorStateCompat();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        if (this.mHijackFocus == false) goto L5;
        return true;
    L5:
        if (super.hasFocus() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        if (this.mHijackFocus == false) goto L5;
        return true;
    L5:
        if (super.hasWindowFocus() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.mHijackFocus == false) goto L5;
        return true;
    L5:
        if (super.isFocused() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        if (this.mHijackFocus == false) goto L7;
        if (this.mListSelectionHidden == false) goto L7;
        return true;
    L7:
        if (super.isInTouchMode() == true) goto L12;
        return false;
    L12:
        return true;
    }

    public int lookForSelectablePosition(int r5, boolean r6) {
        ListAdapter r3 = getAdapter();
        if (r3 != null) goto L5;
    L29:
        return -1;
    L5:
        if (isInTouchMode() == true) goto L29;
        int r4 = r3.getCount();
        if (getAdapter().areAllItemsEnabled() == true) goto L25;
        if (r6 == false) goto L15;
        int r7 = Math.max(0, r5);
    L11:
        if (r7 >= r4) goto L20;
        if (r3.isEnabled(r7) == true) goto L20;
        r7 = r7 + 1;
    L20:
        if (r7 < 0) goto L24;
        if (r7 >= r4) goto L24;
        return r7;
    L24:
        return -1;
    L15:
        r7 = Math.min(r5, r4 - 1);
    L16:
        if (r7 < 0) goto L20;
        if (r3.isEnabled(r7) == true) goto L20;
        r7 = r7 - 1;
        goto L16
    L25:
        if (r5 < 0) goto L29;
        if (r5 >= r4) goto L29;
        return r5;
    }

    public int measureHeightOfChildrenCompat(int r11, int r12, int r13, int r14, int r15) {
        int r16 = getListPaddingTop();
        int r17 = getListPaddingBottom();
        int r3 = getDividerHeight();
        Drawable r4 = getDivider();
        ListAdapter r5 = getAdapter();
        if (r5 == null) goto L5;
        int r18 = r16 + r17;
        if (r3 <= 0) goto L10;
        if (r4 == null) goto L10;
    L11:
        int r6 = r5.getCount();
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
        View r10 = null;
    L12:
        if (r7 >= r6) goto L38;
        int r19 = r5.getItemViewType(r7);
        if (r19 == r8) goto L16;
        r10 = null;
        r8 = r19;
    L16:
        r10 = r5.getView(r7, r10, this);
        ViewGroup.LayoutParams r20 = r10.getLayoutParams();
        if (r20 != null) goto L19;
        r20 = generateDefaultLayoutParams();
        r10.setLayoutParams(r20);
    L19:
        int r21 = r20.height;
        if (r21 <= 0) goto L22;
        int r22 = View.MeasureSpec.makeMeasureSpec(r21, 1073741824);
    L23:
        r10.measure(r11, r22);
        r10.forceLayout();
        if (r7 <= 0) goto L26;
        r18 = r18 + r3;
    L26:
        r18 = r18 + r10.getMeasuredHeight();
        if (r18 >= r14) goto L28;
        if (r15 < 0) goto L37;
        if (r7 < r15) goto L37;
        r9 = r18;
    L37:
        r7 = r7 + 1;
        goto L12
    L28:
        if (r15 < 0) goto L33;
        if (r7 <= r15) goto L33;
        if (r9 <= 0) goto L33;
        if (r18 == r14) goto L33;
        return r9;
    L33:
        return r14;
    L22:
        r22 = View.MeasureSpec.makeMeasureSpec(0, 0);
        goto L23
    L38:
        return r18;
    L10:
        r3 = 0;
        goto L11
    L5:
        return r16 + r17;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.mResolveHoverRunnable = null;
        super.onDetachedFromWindow();
    }

    public boolean onForwardedEvent(MotionEvent r8, int r9) {
        int r3 = r8.getActionMasked();
        if (r3 != 1) goto L5;
        boolean r4 = false;
    L12:
        int r10 = r8.findPointerIndex(r9);
        if (r10 < 0) goto L9;
        int r5 = (int) r8.getX(r10);
        int r11 = (int) r8.getY(r10);
        int r6 = pointToPosition(r5, r11);
        if (r6 != (-1)) goto L18;
        boolean r12 = true;
    L21:
        if (r4 == false) goto L23;
        if (r12 == true) goto L23;
    L24:
        if (r4 == true) goto L26;
        ListViewAutoScrollHelper r13 = this.mScrollHelper;
        if (r13 == null) goto L33;
        r13.setEnabled(false);
    L33:
        return r4;
    L26:
        if (this.mScrollHelper != null) goto L28;
        this.mScrollHelper = new ListViewAutoScrollHelper(this);
    L28:
        this.mScrollHelper.setEnabled(true);
        this.mScrollHelper.onTouch(this, r8);
        return r4;
    L23:
        clearPressedItem();
        goto L24
    L18:
        View r7 = getChildAt(r6 - getFirstVisiblePosition());
        setPressedItem(r7, r6, r5, r11);
        if (r3 == 1) goto L20;
    L8:
        r4 = true;
        r12 = false;
        goto L21
    L20:
        clickPressedItem(r7, r6);
    L9:
        r12 = false;
        r4 = false;
        goto L21
    L5:
        if (r3 != 2) goto L7;
        r4 = true;
        goto L12
    L7:
        if (r3 == 3) goto L9;
        goto L8
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent r6) {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 26) goto L5;
        int r4 = r6.getActionMasked();
        if (r4 == 10) goto L9;
    L11:
        boolean r5 = super.onHoverEvent(r6);
        if (r4 != 9) goto L14;
    L18:
        int r7 = pointToPosition((int) r6.getX(), (int) r6.getY());
        if (r7 != (-1)) goto L21;
    L31:
        return r5;
    L21:
        if (r7 == getSelectedItemPosition()) goto L31;
        View r8 = getChildAt(r7 - getFirstVisiblePosition());
        if (r8.isEnabled() == false) goto L30;
        requestFocus();
        if (r3 >= 30) goto L27;
    L29:
        setSelectionFromTop(r7, r8.getTop() - getTop());
        goto L30
    L27:
        if (Api30Impl.canPositionSelectorForHoveredItem() == false) goto L29;
        Api30Impl.positionSelectorForHoveredItem(this, r7, r8);
    L30:
        updateSelectorStateCompat();
        goto L31
    L14:
        if (r4 == 7) goto L18;
        setSelection(-1);
        return r5;
    L9:
        if (this.mResolveHoverRunnable != null) goto L11;
        ResolveHoverRunnable r9 = new ResolveHoverRunnable(this);
        this.mResolveHoverRunnable = r9;
        r9.post();
        goto L11
    L5:
        return super.onHoverEvent(r6);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        if (r3.getAction() != 0) goto L6;
        this.mMotionPosition = pointToPosition((int) r3.getX(), (int) r3.getY());
    L6:
        ResolveHoverRunnable r4 = this.mResolveHoverRunnable;
        if (r4 == null) goto L10;
        r4.cancel();
    L10:
        return super.onTouchEvent(r3);
    }

    void setListSelectionHidden(boolean r3) {
        this.mListSelectionHidden = r3;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable r3) {
        if (r3 == null) goto L4;
        GateKeeperDrawable r4 = new GateKeeperDrawable(r3);
    L5:
        this.mSelector = r4;
        super.setSelector(r4);
        Rect r5 = new Rect();
        if (r3 == null) goto L8;
        r3.getPadding(r5);
    L8:
        this.mSelectionLeftPadding = r5.left;
        this.mSelectionTopPadding = r5.top;
        this.mSelectionRightPadding = r5.right;
        this.mSelectionBottomPadding = r5.bottom;
        return;
    L4:
        r4 = null;
        goto L5
    }
}
