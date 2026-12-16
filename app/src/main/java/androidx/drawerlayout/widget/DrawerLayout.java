package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.Openable;
import androidx.customview.widget.ViewDragHelper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup implements Openable {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.drawerlayout.widget.DrawerLayout";
    private static final boolean ALLOW_EDGE_LOCK = false;
    static final boolean CAN_HIDE_DESCENDANTS = false;
    private static final boolean CHILDREN_DISALLOW_INTERCEPT = true;
    private static final int DEFAULT_SCRIM_COLOR = -1728053248;
    static final int[] LAYOUT_ATTRS = null;
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    private static final int MIN_DRAWER_MARGIN = 64;
    private static final int MIN_FLING_VELOCITY = 400;
    private static final int PEEK_DELAY = 160;
    private static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION = false;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "DrawerLayout";
    private static final int[] THEME_ATTRS = null;
    private static final float TOUCH_SLOP_SENSITIVITY = 1.0f;
    private static boolean sEdgeSizeUsingSystemGestureInsets;
    private final AccessibilityViewCommand mActionDismiss;
    private final ChildAccessibilityDelegate mChildAccessibilityDelegate;
    private Rect mChildHitRect;
    private Matrix mChildInvertedMatrix;
    private boolean mChildrenCanceledTouch;
    private boolean mDrawStatusBarBackground;
    private float mDrawerElevation;
    private int mDrawerState;
    private boolean mFirstLayout;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private Object mLastInsets;
    private final ViewDragCallback mLeftCallback;
    private final ViewDragHelper mLeftDragger;

    @Nullable
    private DrawerListener mListener;
    private List<DrawerListener> mListeners;
    private int mLockModeEnd;
    private int mLockModeLeft;
    private int mLockModeRight;
    private int mLockModeStart;
    private int mMinDrawerMargin;
    private final ArrayList<View> mNonDrawerViews;
    private final ViewDragCallback mRightCallback;
    private final ViewDragHelper mRightDragger;
    private int mScrimColor;
    private float mScrimOpacity;
    private Paint mScrimPaint;
    private Drawable mShadowEnd;
    private Drawable mShadowLeft;
    private Drawable mShadowLeftResolved;
    private Drawable mShadowRight;
    private Drawable mShadowRightResolved;
    private Drawable mShadowStart;
    private Drawable mStatusBarBackground;
    private CharSequence mTitleLeft;
    private CharSequence mTitleRight;

    class AccessibilityDelegate extends AccessibilityDelegateCompat {
        private final Rect mTmpRect;
        final /* synthetic */ DrawerLayout this$0;

        AccessibilityDelegate(DrawerLayout r3) {
            this.this$0 = r3;
            this.mTmpRect = new Rect();
        }

        private void addChildrenForAccessibility(AccessibilityNodeInfoCompat r5, ViewGroup r6) {
            int r3 = r6.getChildCount();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L8;
            View r7 = r6.getChildAt(r4);
            if (DrawerLayout.includeChildForAccessibility(r7) == false) goto L7;
            r5.addChild(r7);
        L7:
            r4 = r4 + 1;
            goto L3
        }

        private void copyNodeInfoNoChildren(AccessibilityNodeInfoCompat r3, AccessibilityNodeInfoCompat r4) {
            Rect r5 = this.mTmpRect;
            r4.getBoundsInScreen(r5);
            r3.setBoundsInScreen(r5);
            r3.setVisibleToUser(r4.isVisibleToUser());
            r3.setPackageName(r4.getPackageName());
            r3.setClassName(r4.getClassName());
            r3.setContentDescription(r4.getContentDescription());
            r3.setEnabled(r4.isEnabled());
            r3.setFocused(r4.isFocused());
            r3.setAccessibilityFocused(r4.isAccessibilityFocused());
            r3.setSelected(r4.isSelected());
            r3.addAction(r4.getActions());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean dispatchPopulateAccessibilityEvent(View r3, AccessibilityEvent r4) {
            if (r4.getEventType() != 32) goto L12;
            List<CharSequence> r5 = r4.getText();
            View r6 = this.this$0.findVisibleDrawer();
            if (r6 == null) goto L13;
            int r7 = this.this$0.getDrawerViewAbsoluteGravity(r6);
            CharSequence r8 = this.this$0.getDrawerTitle(r7);
            if (r8 == null) goto L14;
            r5.add(r8);
            return true;
        L14:
            return true;
        L13:
            return true;
        L12:
            return super.dispatchPopulateAccessibilityEvent(r3, r4);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View r3, AccessibilityEvent r4) {
            super.onInitializeAccessibilityEvent(r3, r4);
            r4.setClassName(DrawerLayout.ACCESSIBILITY_CLASS_NAME);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View r4, AccessibilityNodeInfoCompat r5) {
            if (DrawerLayout.CAN_HIDE_DESCENDANTS == false) goto L5;
            super.onInitializeAccessibilityNodeInfo(r4, r5);
        L9:
            r5.setClassName(DrawerLayout.ACCESSIBILITY_CLASS_NAME);
            r5.setFocusable(false);
            r5.setFocused(false);
            r5.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_FOCUS);
            r5.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLEAR_FOCUS);
            return;
        L5:
            AccessibilityNodeInfoCompat r3 = AccessibilityNodeInfoCompat.obtain(r5);
            super.onInitializeAccessibilityNodeInfo(r4, r3);
            r5.setSource(r4);
            Object r6 = ViewCompat.getParentForAccessibility(r4);
            if ((r6 instanceof View) == false) goto L8;
            r5.setParent((View) r6);
        L8:
            copyNodeInfoNoChildren(r5, r3);
            r3.recycle();
            addChildrenForAccessibility(r5, (ViewGroup) r4);
            goto L9
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup r3, View r4, AccessibilityEvent r5) {
            if (DrawerLayout.CAN_HIDE_DESCENDANTS == true) goto L10;
            if (DrawerLayout.includeChildForAccessibility(r4) == true) goto L10;
            return false;
        L10:
            return super.onRequestSendAccessibilityEvent(r3, r4, r5);
        }
    }

    static final class ChildAccessibilityDelegate extends AccessibilityDelegateCompat {
        ChildAccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View r3, AccessibilityNodeInfoCompat r4) {
            super.onInitializeAccessibilityNodeInfo(r3, r4);
            if (DrawerLayout.includeChildForAccessibility(r3) == true) goto L6;
            r4.setParent(null);
            return;
        }
    }

    public interface DrawerListener {
        void onDrawerClosed(@NonNull View r3);

        void onDrawerOpened(@NonNull View r3);

        void onDrawerSlide(@NonNull View r3, float r4);

        void onDrawerStateChanged(int r3);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int FLAG_IS_CLOSING = 4;
        private static final int FLAG_IS_OPENED = 1;
        private static final int FLAG_IS_OPENING = 2;
        public int gravity;
        boolean isPeeking;
        float onScreen;
        int openState;

        public LayoutParams(@NonNull Context r3, @Nullable AttributeSet r4) {
            super(r3, r4);
            this.gravity = 0;
            TypedArray r5 = r3.obtainStyledAttributes(r4, DrawerLayout.LAYOUT_ATTRS);
            this.gravity = r5.getInt(0, 0);
            r5.recycle();
        }

        public LayoutParams(int r3, int r4) {
            super(r3, r4);
            this.gravity = 0;
        }

        public LayoutParams(int r3, int r4, int r5) {
            this(r3, r4);
            this.gravity = r5;
        }

        public LayoutParams(@NonNull LayoutParams r3) {
            super(r3);
            this.gravity = 0;
            this.gravity = r3.gravity;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams r3) {
            super(r3);
            this.gravity = 0;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams r3) {
            super(r3);
            this.gravity = 0;
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        int lockModeEnd;
        int lockModeLeft;
        int lockModeRight;
        int lockModeStart;
        int openDrawerGravity;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SavedState(@NonNull Parcel r3, @Nullable ClassLoader r4) {
            super(r3, r4);
            this.openDrawerGravity = 0;
            this.openDrawerGravity = r3.readInt();
            this.lockModeLeft = r3.readInt();
            this.lockModeRight = r3.readInt();
            this.lockModeStart = r3.readInt();
            this.lockModeEnd = r3.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeInt(this.openDrawerGravity);
            r3.writeInt(this.lockModeLeft);
            r3.writeInt(this.lockModeRight);
            r3.writeInt(this.lockModeStart);
            r3.writeInt(this.lockModeEnd);
        }

        public SavedState(@NonNull Parcelable r3) {
            super(r3);
            this.openDrawerGravity = 0;
        }
    }

    public static abstract class SimpleDrawerListener implements DrawerListener {
        public SimpleDrawerListener() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerClosed(View r3) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerOpened(View r3) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerSlide(View r3, float r4) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerStateChanged(int r3) {
        }
    }

    private class ViewDragCallback extends ViewDragHelper.Callback {
        private final int mAbsGravity;
        private ViewDragHelper mDragger;
        private final Runnable mPeekRunnable;
        final /* synthetic */ DrawerLayout this$0;

        ViewDragCallback(DrawerLayout r3, int r4) {
            this.this$0 = r3;
            this.mPeekRunnable = new AnonymousClass1(this);
            this.mAbsGravity = r4;
        }

        private void closeOtherDrawer() {
            int r3 = 3;
            if (this.mAbsGravity != 3) goto L5;
            r3 = 5;
        L5:
            View r4 = this.this$0.findDrawerWithGravity(r3);
            if (r4 == null) goto L9;
            this.this$0.closeDrawer(r4);
            return;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View r3, int r4, int r5) {
            if (this.this$0.checkDrawerViewAbsoluteGravity(r3, 3) == true) goto L5;
            int r6 = this.this$0.getWidth();
            return Math.max(r6 - r3.getWidth(), Math.min(r4, r6));
        L5:
            return Math.max(-r3.getWidth(), Math.min(r4, 0));
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View r3, int r4, int r5) {
            return r3.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View r3) {
            if (this.this$0.isDrawerView(r3) == true) goto L5;
            return 0;
        L5:
            return r3.getWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeDragStarted(int r3, int r4) {
            if ((r3 & 1) != 1) goto L5;
            View r5 = this.this$0.findDrawerWithGravity(3);
        L6:
            if (r5 != null) goto L8;
            return;
        L8:
            if (this.this$0.getDrawerLockMode(r5) != 0) goto L12;
            this.mDragger.captureChildView(r5, r4);
            return;
        L12:
            return;
        L5:
            r5 = this.this$0.findDrawerWithGravity(5);
            goto L6
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean onEdgeLock(int r3) {
            return false;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeTouched(int r3, int r4) {
            this.this$0.postDelayed(this.mPeekRunnable, 160);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewCaptured(View r3, int r4) {
            ((LayoutParams) r3.getLayoutParams()).isPeeking = false;
            closeOtherDrawer();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int r3) {
            this.this$0.updateDrawerState(r3, this.mDragger.getCapturedView());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View r3, int r4, int r5, int r6, int r7) {
            int r8 = r3.getWidth();
            if (this.this$0.checkDrawerViewAbsoluteGravity(r3, 3) == false) goto L6;
            float r9 = r4 + r8;
        L5:
            float r10 = r9 / r8;
            this.this$0.setDrawerViewOffset(r3, r10);
            if (r10 != 0.0f) goto L10;
            int r11 = 4;
        L11:
            r3.setVisibility(r11);
            this.this$0.invalidate();
            return;
        L10:
            r11 = 0;
            goto L11
        L6:
            r9 = this.this$0.getWidth() - r4;
            goto L5
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View r6, float r7, float r8) {
            float r9 = this.this$0.getDrawerViewOffset(r6);
            int r3 = r6.getWidth();
            if (this.this$0.checkDrawerViewAbsoluteGravity(r6, 3) == true) goto L5;
            int r4 = this.this$0.getWidth();
            if (r7 >= 0.0f) goto L15;
        L20:
            r4 = r4 - r3;
        L19:
            int r10 = r4;
        L21:
            this.mDragger.settleCapturedViewAt(r10, r6.getTop());
            this.this$0.invalidate();
            return;
        L15:
            if (r7 != 0.0f) goto L19;
            if (r9 <= 0.5f) goto L19;
        L5:
            if (r7 > 0.0f) goto L11;
            if (r7 == 0.0f) goto L8;
        L10:
            r10 = -r3;
            goto L21
        L8:
            if (r9 <= 0.5f) goto L10;
        L11:
            r10 = 0;
            goto L21
        }

        void peekDrawer() {
            int r3 = this.mDragger.getEdgeSize();
            int r4 = 0;
            if (this.mAbsGravity != 3) goto L5;
            boolean r5 = true;
        L6:
            if (r5 == false) goto L11;
            View r6 = this.this$0.findDrawerWithGravity(3);
            if (r6 == null) goto L10;
            r4 = -r6.getWidth();
        L10:
            int r7 = r4 + r3;
        L12:
            if (r6 == null) goto L23;
            if (r5 == true) goto L15;
        L16:
            if (r5 == false) goto L18;
            return;
        L18:
            if (r6.getLeft() > r7) goto L20;
            return;
        L20:
            if (this.this$0.getDrawerLockMode(r6) != 0) goto L26;
            LayoutParams r8 = (LayoutParams) r6.getLayoutParams();
            this.mDragger.smoothSlideViewTo(r6, r7, r6.getTop());
            r8.isPeeking = true;
            this.this$0.invalidate();
            closeOtherDrawer();
            this.this$0.cancelChildViewTouch();
            return;
        L26:
            return;
        L15:
            if (r6.getLeft() < r7) goto L20;
        L23:
            return;
        L11:
            r6 = this.this$0.findDrawerWithGravity(5);
            r7 = this.this$0.getWidth() - r3;
            goto L12
        L5:
            r5 = false;
            goto L6
        }

        public void removeCallbacks() {
            this.this$0.removeCallbacks(this.mPeekRunnable);
        }

        public void setDragger(ViewDragHelper r3) {
            this.mDragger = r3;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View r3, int r4) {
            if (this.this$0.isDrawerView(r3) == true) goto L5;
            return false;
        L5:
            if (this.this$0.checkDrawerViewAbsoluteGravity(r3, this.mAbsGravity) == true) goto L7;
            return false;
        L7:
            if (this.this$0.getDrawerLockMode(r3) != 0) goto L13;
            return true;
        L13:
            return false;
        }
    }

    static {
        THEME_ATTRS = new int[]{R.attr.colorPrimaryDark};
        LAYOUT_ATTRS = new int[]{R.attr.layout_gravity};
        int r3 = Build.VERSION.SDK_INT;
        boolean r4 = true;
        CAN_HIDE_DESCENDANTS = true;
        SET_DRAWER_SHADOW_FROM_ELEVATION = true;
        if (r3 >= 29) goto L6;
        r4 = false;
    L6:
        sEdgeSizeUsingSystemGestureInsets = r4;
    }

    public DrawerLayout(@NonNull Context r3) {
        this(r3, null);
    }

    private boolean dispatchTransformedGenericPointerEvent(MotionEvent r4, View r5) {
        if (r5.getMatrix().isIdentity() == true) goto L6;
        MotionEvent r6 = getTransformedMotionEvent(r4, r5);
        boolean r7 = r5.dispatchGenericMotionEvent(r6);
        r6.recycle();
        return r7;
    L6:
        float r3 = getScrollX() - r5.getLeft();
        float r8 = getScrollY() - r5.getTop();
        r4.offsetLocation(r3, r8);
        boolean r9 = r5.dispatchGenericMotionEvent(r4);
        r4.offsetLocation(-r3, -r8);
        return r9;
    }

    private MotionEvent getTransformedMotionEvent(MotionEvent r4, View r5) {
        float r3 = getScrollX() - r5.getLeft();
        float r6 = getScrollY() - r5.getTop();
        MotionEvent r7 = MotionEvent.obtain(r4);
        r7.offsetLocation(r3, r6);
        Matrix r8 = r5.getMatrix();
        if (r8.isIdentity() == false) goto L5;
    L8:
        return r7;
    L5:
        if (this.mChildInvertedMatrix != null) goto L7;
        this.mChildInvertedMatrix = new Matrix();
    L7:
        r8.invert(this.mChildInvertedMatrix);
        r7.transform(this.mChildInvertedMatrix);
        goto L8
    }

    static String gravityToString(int r3) {
        if ((r3 & 3) != 3) goto L7;
        return "LEFT";
    L7:
        if ((r3 & 5) != 5) goto L11;
        return "RIGHT";
    L11:
        return Integer.toHexString(r3);
    }

    private static boolean hasOpaqueBackground(View r3) {
        Drawable r4 = r3.getBackground();
        if (r4 != null) goto L5;
    L8:
        return false;
    L5:
        if (r4.getOpacity() != (-1)) goto L8;
        return true;
    }

    private boolean hasPeekingDrawer() {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (((LayoutParams) getChildAt(r4).getLayoutParams()).isPeeking == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private boolean hasVisibleDrawer() {
        if (findVisibleDrawer() == null) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean includeChildForAccessibility(View r3) {
        if (ViewCompat.getImportantForAccessibility(r3) != 4) goto L5;
        return false;
    L5:
        if (ViewCompat.getImportantForAccessibility(r3) == 2) goto L10;
        return true;
    L10:
        return false;
    }

    private boolean isInBoundsOfChild(float r3, float r4, View r5) {
        if (this.mChildHitRect != null) goto L5;
        this.mChildHitRect = new Rect();
    L5:
        r5.getHitRect(this.mChildHitRect);
        return this.mChildHitRect.contains((int) r3, (int) r4);
    }

    private void mirror(Drawable r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (DrawableCompat.isAutoMirrored(r3) == false) goto L8;
        DrawableCompat.setLayoutDirection(r3, r4);
        return;
    }

    private Drawable resolveLeftShadow() {
        int r3 = ViewCompat.getLayoutDirection(this);
        if (r3 != 0) goto L8;
        Drawable r4 = this.mShadowStart;
        if (r4 == null) goto L13;
        mirror(r4, r3);
        return this.mShadowStart;
    L13:
        return this.mShadowLeft;
    L8:
        Drawable r5 = this.mShadowEnd;
        if (r5 == null) goto L13;
        mirror(r5, r3);
        return this.mShadowEnd;
    }

    private Drawable resolveRightShadow() {
        int r3 = ViewCompat.getLayoutDirection(this);
        if (r3 != 0) goto L8;
        Drawable r4 = this.mShadowEnd;
        if (r4 == null) goto L13;
        mirror(r4, r3);
        return this.mShadowEnd;
    L13:
        return this.mShadowRight;
    L8:
        Drawable r5 = this.mShadowStart;
        if (r5 == null) goto L13;
        mirror(r5, r3);
        return this.mShadowStart;
    }

    private void resolveShadowDrawables() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION == false) goto L5;
        return;
    L5:
        this.mShadowLeftResolved = resolveLeftShadow();
        this.mShadowRightResolved = resolveRightShadow();
    }

    private void updateChildAccessibilityAction(View r4) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat r3 = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS;
        ViewCompat.removeAccessibilityAction(r4, r3.getId());
        if (isDrawerOpen(r4) == true) goto L5;
        return;
    L5:
        if (getDrawerLockMode(r4) == 2) goto L9;
        ViewCompat.replaceAccessibilityAction(r4, r3, null, this.mActionDismiss);
        return;
    }

    private void updateChildrenImportantForAccessibility(View r5, boolean r6) {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L13;
        View r7 = getChildAt(r4);
        if (r6 == false) goto L7;
    L8:
        if (r6 == false) goto L11;
        if (r7 != r5) goto L11;
    L10:
        ViewCompat.setImportantForAccessibility(r7, 1);
    L12:
        r4 = r4 + 1;
    L11:
        ViewCompat.setImportantForAccessibility(r7, 4);
        goto L12
    L7:
        if (isDrawerView(r7) == false) goto L10;
    }

    public void addDrawerListener(@NonNull DrawerListener r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.mListeners != null) goto L7;
        this.mListeners = new ArrayList();
    L7:
        this.mListeners.add(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> r7, int r8, int r9) {
        if (getDescendantFocusability() != 393216) goto L5;
        return;
    L5:
        int r3 = getChildCount();
        int r4 = 0;
        int r5 = 0;
        boolean r6 = false;
    L6:
        if (r5 >= r3) goto L14;
        View r10 = getChildAt(r5);
        if (isDrawerView(r10) == true) goto L10;
        this.mNonDrawerViews.add(r10);
    L13:
        r5 = r5 + 1;
        goto L6
    L10:
        if (isDrawerOpen(r10) == false) goto L13;
        r10.addFocusables(r7, r8, r9);
        r6 = true;
        goto L13
    L14:
        if (r6 == true) goto L21;
        int r11 = this.mNonDrawerViews.size();
    L16:
        if (r4 >= r11) goto L21;
        View r12 = this.mNonDrawerViews.get(r4);
        if (r12.getVisibility() != 0) goto L20;
        r12.addFocusables(r7, r8, r9);
    L20:
        r4 = r4 + 1;
    L21:
        this.mNonDrawerViews.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        super.addView(r3, r4, r5);
        if (findOpenDrawer() == null) goto L5;
    L8:
        ViewCompat.setImportantForAccessibility(r3, 4);
    L10:
        if (CAN_HIDE_DESCENDANTS == true) goto L13;
        ViewCompat.setAccessibilityDelegate(r3, this.mChildAccessibilityDelegate);
        return;
    L13:
        return;
    L5:
        if (isDrawerView(r3) == true) goto L8;
        ViewCompat.setImportantForAccessibility(r3, 1);
        goto L10
    }

    void cancelChildViewTouch() {
        if (this.mChildrenCanceledTouch == true) goto L10;
        long r3 = SystemClock.uptimeMillis();
        MotionEvent r4 = MotionEvent.obtain(r3, r3, 3, 0.0f, 0.0f, 0);
        int r5 = getChildCount();
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L7;
        getChildAt(r6).dispatchTouchEvent(r4);
        r6 = r6 + 1;
        goto L5
    L7:
        r4.recycle();
        this.mChildrenCanceledTouch = true;
        return;
    }

    boolean checkDrawerViewAbsoluteGravity(View r3, int r4) {
        if ((getDrawerViewAbsoluteGravity(r3) & r4) != r4) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof LayoutParams) == true) goto L5;
        return false;
    L5:
        if (super.checkLayoutParams(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // androidx.customview.widget.Openable
    public void close() {
        closeDrawer(8388611);
    }

    public void closeDrawer(@NonNull View r3) {
        closeDrawer(r3, true);
    }

    public void closeDrawers() {
        closeDrawers(false);
    }

    @Override // android.view.View
    public void computeScroll() {
        int r3 = getChildCount();
        float r4 = 0.0f;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4 = Math.max(r4, ((LayoutParams) getChildAt(r5).getLayoutParams()).onScreen);
        r5 = r5 + 1;
        goto L3
    L5:
        this.mScrimOpacity = r4;
        boolean r6 = this.mLeftDragger.continueSettling(true);
        boolean r7 = this.mRightDragger.continueSettling(true);
        if (r6 == true) goto L10;
        if (r7 == true) goto L10;
        return;
    L10:
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent r7) {
        if ((r7.getSource() & 2) == 0) goto L25;
        if (r7.getAction() == 10) goto L25;
        if (this.mScrimOpacity <= 0.0f) goto L25;
        int r3 = getChildCount();
        if (r3 == 0) goto L22;
        float r4 = r7.getX();
        float r5 = r7.getY();
        int r6 = r3 - 1;
    L12:
        if (r6 < 0) goto L31;
        View r8 = getChildAt(r6);
        if (isInBoundsOfChild(r4, r5, r8) == false) goto L21;
        if (isContentView(r8) == true) goto L21;
        if (dispatchTransformedGenericPointerEvent(r7, r8) == false) goto L21;
        return true;
    L21:
        r6 = r6 - 1;
        goto L12
    L31:
        return false;
    L22:
        return false;
    L25:
        return super.dispatchGenericMotionEvent(r7);
    }

    void dispatchOnDrawerClosed(View r4) {
        LayoutParams r3 = (LayoutParams) r4.getLayoutParams();
        if ((r3.openState & 1) != 1) goto L16;
        r3.openState = 0;
        List<DrawerListener> r5 = this.mListeners;
        if (r5 == null) goto L9;
        int r6 = r5.size() - 1;
    L7:
        if (r6 < 0) goto L9;
        this.mListeners.get(r6).onDrawerClosed(r4);
        r6 = r6 - 1;
    L9:
        updateChildrenImportantForAccessibility(r4, false);
        updateChildAccessibilityAction(r4);
        if (hasWindowFocus() == false) goto L17;
        View r7 = getRootView();
        if (r7 == null) goto L18;
        r7.sendAccessibilityEvent(32);
        return;
    L18:
        return;
    L17:
        return;
    }

    void dispatchOnDrawerOpened(View r4) {
        LayoutParams r3 = (LayoutParams) r4.getLayoutParams();
        if ((r3.openState & 1) != 0) goto L14;
        r3.openState = 1;
        List<DrawerListener> r5 = this.mListeners;
        if (r5 == null) goto L9;
        int r6 = r5.size() - 1;
    L7:
        if (r6 < 0) goto L9;
        this.mListeners.get(r6).onDrawerOpened(r4);
        r6 = r6 - 1;
    L9:
        updateChildrenImportantForAccessibility(r4, true);
        updateChildAccessibilityAction(r4);
        if (hasWindowFocus() == false) goto L15;
        sendAccessibilityEvent(32);
        return;
    L15:
        return;
    }

    void dispatchOnDrawerSlide(View r3, float r4) {
        List<DrawerListener> r5 = this.mListeners;
        if (r5 == null) goto L7;
        int r6 = r5.size() - 1;
    L5:
        if (r6 < 0) goto L9;
        this.mListeners.get(r6).onDrawerSlide(r3, r4);
        r6 = r6 - 1;
        goto L5
    L9:
        return;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r13, View r14, long r15) {
        int r3 = getHeight();
        boolean r4 = isContentView(r14);
        int r5 = getWidth();
        int r6 = r13.save();
        int r7 = 0;
        if (r4 == false) goto L27;
        int r8 = getChildCount();
        int r9 = 0;
        int r10 = 0;
    L5:
        if (r9 >= r8) goto L26;
        View r11 = getChildAt(r9);
        if (r11 == r14) goto L25;
        if (r11.getVisibility() != 0) goto L25;
        if (hasOpaqueBackground(r11) == false) goto L25;
        if (isDrawerView(r11) == false) goto L25;
        if (r11.getHeight() < r3) goto L25;
        if (checkDrawerViewAbsoluteGravity(r11, 3) == false) goto L22;
        int r12 = r11.getRight();
        if (r12 <= r10) goto L25;
        r10 = r12;
        goto L25
    L22:
        int r16 = r11.getLeft();
        if (r16 >= r5) goto L25;
        r5 = r16;
    L25:
        r9 = r9 + 1;
        goto L5
    L26:
        r13.clipRect(r10, 0, r5, getHeight());
        r7 = r10;
    L27:
        boolean r17 = super.drawChild(r13, r14, r15);
        r13.restoreToCount(r6);
        float r18 = this.mScrimOpacity;
        if (r18 <= 0.0f) goto L33;
        if (r4 == false) goto L33;
        int r19 = this.mScrimColor;
        this.mScrimPaint.setColor((r19 & ViewCompat.MEASURED_SIZE_MASK) | (((int) ((((-16777216) & r19) >>> 24) * r18)) << 24));
        r13.drawRect(r7, 0.0f, r5, getHeight(), this.mScrimPaint);
        return r17;
    L33:
        if (this.mShadowLeftResolved == null) goto L39;
        if (checkDrawerViewAbsoluteGravity(r14, 3) == false) goto L39;
        int r20 = this.mShadowLeftResolved.getIntrinsicWidth();
        int r21 = r14.getRight();
        float r22 = Math.max(0.0f, Math.min(r21 / this.mLeftDragger.getEdgeSize(), 1.0f));
        this.mShadowLeftResolved.setBounds(r21, r14.getTop(), r20 + r21, r14.getBottom());
        this.mShadowLeftResolved.setAlpha((int) (r22 * 255.0f));
        this.mShadowLeftResolved.draw(r13);
        return r17;
    L39:
        if (this.mShadowRightResolved != null) goto L41;
    L43:
        return r17;
    L41:
        if (checkDrawerViewAbsoluteGravity(r14, 5) == false) goto L43;
        int r23 = this.mShadowRightResolved.getIntrinsicWidth();
        int r24 = r14.getLeft();
        float r25 = Math.max(0.0f, Math.min((getWidth() - r24) / this.mRightDragger.getEdgeSize(), 1.0f));
        this.mShadowRightResolved.setBounds(r24 - r23, r14.getTop(), r24, r14.getBottom());
        this.mShadowRightResolved.setAlpha((int) (r25 * 255.0f));
        this.mShadowRightResolved.draw(r13);
        goto L43
    }

    View findDrawerWithGravity(int r5) {
        int r6 = GravityCompat.getAbsoluteGravity(r5, ViewCompat.getLayoutDirection(this)) & 7;
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        View r7 = getChildAt(r4);
        if ((getDrawerViewAbsoluteGravity(r7) & 7) == r6) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    View findOpenDrawer() {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        View r5 = getChildAt(r4);
        if ((((LayoutParams) r5.getLayoutParams()).openState & 1) == 1) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r5;
    L8:
        return null;
    }

    View findVisibleDrawer() {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L10;
        View r5 = getChildAt(r4);
        if (isDrawerView(r5) == false) goto L9;
        if (isDrawerVisible(r5) == false) goto L9;
        return r5;
    L9:
        r4 = r4 + 1;
        goto L3
    L10:
        return null;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof LayoutParams) == false) goto L7;
        return new LayoutParams((LayoutParams) r3);
    L7:
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r3);
    L11:
        return new LayoutParams(r3);
    }

    public float getDrawerElevation() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION == true) goto L5;
        return 0.0f;
    L5:
        return this.mDrawerElevation;
    }

    public int getDrawerLockMode(int r4) {
        int r3 = ViewCompat.getLayoutDirection(this);
        if (r4 != 3) goto L5;
        int r5 = this.mLockModeLeft;
        if (r5 == 3) goto L38;
        return r5;
    L38:
        if (r3 != 0) goto L40;
        int r6 = this.mLockModeStart;
    L41:
        if (r6 == 3) goto L47;
        return r6;
    L47:
        return 0;
    L40:
        r6 = this.mLockModeEnd;
        goto L41
    L5:
        if (r4 != 5) goto L7;
        int r7 = this.mLockModeRight;
        if (r7 == 3) goto L30;
        return r7;
    L30:
        if (r3 != 0) goto L32;
        int r8 = this.mLockModeEnd;
    L33:
        if (r8 == 3) goto L46;
        return r8;
    L46:
        return 0;
    L32:
        r8 = this.mLockModeStart;
        goto L33
    L7:
        if (r4 != 8388611) goto L9;
        int r9 = this.mLockModeStart;
        if (r9 == 3) goto L22;
        return r9;
    L22:
        if (r3 != 0) goto L24;
        int r10 = this.mLockModeLeft;
    L25:
        if (r10 == 3) goto L45;
        return r10;
    L45:
        return 0;
    L24:
        r10 = this.mLockModeRight;
        goto L25
    L9:
        if (r4 != 8388613) goto L48;
        int r11 = this.mLockModeEnd;
        if (r11 == 3) goto L14;
        return r11;
    L14:
        if (r3 != 0) goto L16;
        int r12 = this.mLockModeRight;
    L17:
        if (r12 == 3) goto L43;
        return r12;
    L43:
        return 0;
    L16:
        r12 = this.mLockModeLeft;
        goto L17
    L48:
        return 0;
    }

    @Nullable
    public CharSequence getDrawerTitle(int r3) {
        int r4 = GravityCompat.getAbsoluteGravity(r3, ViewCompat.getLayoutDirection(this));
        if (r4 != 3) goto L7;
        return this.mTitleLeft;
    L7:
        if (r4 == 5) goto L9;
        return null;
    L9:
        return this.mTitleRight;
    }

    int getDrawerViewAbsoluteGravity(View r3) {
        return GravityCompat.getAbsoluteGravity(((LayoutParams) r3.getLayoutParams()).gravity, ViewCompat.getLayoutDirection(this));
    }

    float getDrawerViewOffset(View r3) {
        return ((LayoutParams) r3.getLayoutParams()).onScreen;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.mStatusBarBackground;
    }

    boolean isContentView(View r3) {
        if (((LayoutParams) r3.getLayoutParams()).gravity != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isDrawerOpen(@NonNull View r4) {
        if (isDrawerView(r4) == false) goto L10;
        if ((((LayoutParams) r4.getLayoutParams()).openState & 1) != 1) goto L7;
        return true;
    L7:
        return false;
    L10:
        throw new IllegalArgumentException("View " + r4 + " is not a drawer");
    }

    boolean isDrawerView(View r3) {
        int r4 = GravityCompat.getAbsoluteGravity(((LayoutParams) r3.getLayoutParams()).gravity, ViewCompat.getLayoutDirection(r3));
        if ((r4 & 3) == 0) goto L6;
        return true;
    L6:
        if ((r4 & 5) == 0) goto L8;
        return true;
    L8:
        return false;
    }

    public boolean isDrawerVisible(@NonNull View r4) {
        if (isDrawerView(r4) == false) goto L11;
        if (((LayoutParams) r4.getLayoutParams()).onScreen <= 0.0f) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new IllegalArgumentException("View " + r4 + " is not a drawer");
    }

    @Override // androidx.customview.widget.Openable
    public boolean isOpen() {
        return isDrawerOpen(8388611);
    }

    void moveDrawerToOffset(View r3, float r4) {
        float r5 = getDrawerViewOffset(r3);
        float r6 = r3.getWidth();
        int r7 = ((int) (r6 * r4)) - ((int) (r5 * r6));
        if (checkDrawerViewAbsoluteGravity(r3, 3) == true) goto L6;
        r7 = -r7;
    L6:
        r3.offsetLeftAndRight(r7);
        setDrawerViewOffset(r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas r5) {
        super.onDraw(r5);
        if (this.mDrawStatusBarBackground == true) goto L5;
        return;
    L5:
        if (this.mStatusBarBackground == null) goto L14;
        Object r3 = this.mLastInsets;
        if (r3 == null) goto L9;
        int r4 = ((WindowInsets) r3).getSystemWindowInsetTop();
    L10:
        if (r4 <= 0) goto L15;
        this.mStatusBarBackground.setBounds(0, 0, getWidth(), r4);
        this.mStatusBarBackground.draw(r5);
        return;
    L15:
        return;
    L9:
        r4 = 0;
        goto L10
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r7) {
        int r3 = r7.getActionMasked();
        boolean r4 = this.mLeftDragger.shouldInterceptTouchEvent(r7) | this.mRightDragger.shouldInterceptTouchEvent(r7);
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L6;
    L12:
        closeDrawers(true);
        this.mChildrenCanceledTouch = false;
    L13:
        boolean r8 = false;
    L23:
        if (r4 == true) goto L31;
        if (r8 == true) goto L31;
        if (hasPeekingDrawer() == true) goto L31;
        if (this.mChildrenCanceledTouch == true) goto L31;
        return false;
    L31:
        return true;
    L6:
        if (r3 == 2) goto L10;
        if (r3 == 3) goto L12;
    L10:
        if (this.mLeftDragger.checkTouchSlop(3) == false) goto L13;
        this.mLeftCallback.removeCallbacks();
        this.mRightCallback.removeCallbacks();
        goto L13
    L14:
        float r5 = r7.getX();
        float r9 = r7.getY();
        this.mInitialMotionX = r5;
        this.mInitialMotionY = r9;
        if (this.mScrimOpacity <= 0.0f) goto L21;
        View r10 = this.mLeftDragger.findTopChildUnder((int) r5, (int) r9);
        if (r10 == null) goto L21;
        if (isContentView(r10) == false) goto L21;
        r8 = true;
    L22:
        this.mChildrenCanceledTouch = false;
    L21:
        r8 = false;
        goto L22
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r3, KeyEvent r4) {
        if (r3 != 4) goto L9;
        if (hasVisibleDrawer() == false) goto L9;
        r4.startTracking();
        return true;
    L9:
        return super.onKeyDown(r3, r4);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r3, KeyEvent r4) {
        if (r3 != 4) goto L15;
        View r5 = findVisibleDrawer();
        if (r5 != null) goto L7;
    L9:
        if (r5 == null) goto L12;
        return true;
    L12:
        return false;
    L7:
        if (getDrawerLockMode(r5) != 0) goto L9;
        closeDrawers();
        goto L9
    L15:
        return super.onKeyUp(r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        boolean r3 = true;
        this.mInLayout = true;
        int r4 = r20 - r18;
        int r5 = getChildCount();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L42;
        View r7 = getChildAt(r6);
        if (r7.getVisibility() == 8) goto L40;
        LayoutParams r8 = (LayoutParams) r7.getLayoutParams();
        if (isContentView(r7) == false) goto L10;
        int r9 = ((ViewGroup.MarginLayoutParams) r8).leftMargin;
        r7.layout(r9, ((ViewGroup.MarginLayoutParams) r8).topMargin, r7.getMeasuredWidth() + r9, ((ViewGroup.MarginLayoutParams) r8).topMargin + r7.getMeasuredHeight());
        goto L40
    L10:
        int r10 = r7.getMeasuredWidth();
        int r11 = r7.getMeasuredHeight();
        if (checkDrawerViewAbsoluteGravity(r7, 3) == false) goto L13;
        float r12 = r10;
        int r13 = (-r10) + ((int) (r8.onScreen * r12));
        float r14 = (r10 + r13) / r12;
    L15:
        if (r14 == r8.onScreen) goto L17;
        boolean r15 = r3;
    L18:
        int r16 = r8.gravity & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        if (r16 != 16) goto L21;
        int r110 = r21 - r19;
        int r111 = (r110 - r11) / 2;
        int r112 = ((ViewGroup.MarginLayoutParams) r8).topMargin;
        if (r111 >= r112) goto L27;
        r111 = r112;
    L30:
        r7.layout(r13, r111, r10 + r13, r11 + r111);
    L31:
        if (r15 == false) goto L34;
        setDrawerViewOffset(r7, r14);
    L34:
        if (r8.onScreen <= 0.0f) goto L36;
        int r22 = 0;
    L38:
        if (r7.getVisibility() == r22) goto L40;
        r7.setVisibility(r22);
        goto L40
    L36:
        r22 = 4;
        goto L38
    L27:
        int r113 = r111 + r11;
        int r23 = ((ViewGroup.MarginLayoutParams) r8).bottomMargin;
        if (r113 <= (r110 - r23)) goto L30;
        r111 = (r110 - r23) - r11;
        goto L30
    L21:
        if (r16 == 80) goto L23;
        int r114 = ((ViewGroup.MarginLayoutParams) r8).topMargin;
        r7.layout(r13, r114, r10 + r13, r11 + r114);
        goto L31
    L23:
        int r24 = r21 - r19;
        r7.layout(r13, (r24 - ((ViewGroup.MarginLayoutParams) r8).bottomMargin) - r7.getMeasuredHeight(), r10 + r13, r24 - ((ViewGroup.MarginLayoutParams) r8).bottomMargin);
        goto L31
    L17:
        r15 = false;
        goto L18
    L13:
        float r115 = r10;
        int r116 = r4 - ((int) (r8.onScreen * r115));
        r14 = (r4 - r116) / r115;
        r13 = r116;
    L40:
        r6 = r6 + 1;
        r3 = true;
        goto L3
    L42:
        if (sEdgeSizeUsingSystemGestureInsets == false) goto L46;
        WindowInsets r25 = getRootWindowInsets();
        if (r25 == null) goto L46;
        Insets r26 = WindowInsetsCompat.toWindowInsetsCompat(r25).getSystemGestureInsets();
        ViewDragHelper r27 = this.mLeftDragger;
        r27.setEdgeSize(Math.max(r27.getDefaultEdgeSize(), r26.left));
        ViewDragHelper r28 = this.mRightDragger;
        r28.setEdgeSize(Math.max(r28.getDefaultEdgeSize(), r26.right));
    L46:
        this.mInLayout = false;
        this.mFirstLayout = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int r18, int r19) {
        int r3 = View.MeasureSpec.getMode(r18);
        int r4 = View.MeasureSpec.getMode(r19);
        int r5 = View.MeasureSpec.getSize(r18);
        int r6 = View.MeasureSpec.getSize(r19);
        if (r3 != 1073741824) goto L6;
        if (r4 != 1073741824) goto L6;
    L12:
        setMeasuredDimension(r5, r6);
        if (this.mLastInsets != null) goto L15;
    L17:
        boolean r7 = false;
    L18:
        int r8 = ViewCompat.getLayoutDirection(this);
        int r9 = getChildCount();
        int r10 = 0;
        boolean r11 = false;
        boolean r12 = false;
    L19:
        if (r10 >= r9) goto L68;
        View r13 = getChildAt(r10);
        if (r13.getVisibility() == 8) goto L65;
        LayoutParams r14 = (LayoutParams) r13.getLayoutParams();
        if (r7 == false) goto L40;
        int r15 = GravityCompat.getAbsoluteGravity(r14.gravity, r8);
        if (ViewCompat.getFitsSystemWindows(r13) == false) goto L33;
        WindowInsets r16 = (WindowInsets) this.mLastInsets;
        if (r15 != 3) goto L30;
        r16 = r16.replaceSystemWindowInsets(r16.getSystemWindowInsetLeft(), r16.getSystemWindowInsetTop(), 0, r16.getSystemWindowInsetBottom());
    L32:
        r13.dispatchApplyWindowInsets(r16);
        goto L40
    L30:
        if (r15 != 5) goto L32;
        r16 = r16.replaceSystemWindowInsets(0, r16.getSystemWindowInsetTop(), r16.getSystemWindowInsetRight(), r16.getSystemWindowInsetBottom());
        goto L32
    L33:
        WindowInsets r17 = (WindowInsets) this.mLastInsets;
        if (r15 != 3) goto L36;
        r17 = r17.replaceSystemWindowInsets(r17.getSystemWindowInsetLeft(), r17.getSystemWindowInsetTop(), 0, r17.getSystemWindowInsetBottom());
    L38:
        ((ViewGroup.MarginLayoutParams) r14).leftMargin = r17.getSystemWindowInsetLeft();
        ((ViewGroup.MarginLayoutParams) r14).topMargin = r17.getSystemWindowInsetTop();
        ((ViewGroup.MarginLayoutParams) r14).rightMargin = r17.getSystemWindowInsetRight();
        ((ViewGroup.MarginLayoutParams) r14).bottomMargin = r17.getSystemWindowInsetBottom();
        goto L40
    L36:
        if (r15 != 5) goto L38;
        r17 = r17.replaceSystemWindowInsets(0, r17.getSystemWindowInsetTop(), r17.getSystemWindowInsetRight(), r17.getSystemWindowInsetBottom());
    L40:
        if (isContentView(r13) == false) goto L44;
        r13.measure(View.MeasureSpec.makeMeasureSpec((r5 - ((ViewGroup.MarginLayoutParams) r14).leftMargin) - ((ViewGroup.MarginLayoutParams) r14).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((r6 - ((ViewGroup.MarginLayoutParams) r14).topMargin) - ((ViewGroup.MarginLayoutParams) r14).bottomMargin, 1073741824));
        goto L65
    L44:
        if (isDrawerView(r13) == false) goto L67;
        if (SET_DRAWER_SHADOW_FROM_ELEVATION == false) goto L50;
        float r20 = ViewCompat.getElevation(r13);
        float r110 = this.mDrawerElevation;
        if (r20 == r110) goto L50;
        ViewCompat.setElevation(r13, r110);
    L50:
        int r21 = getDrawerViewAbsoluteGravity(r13) & 7;
        if (r21 != 3) goto L53;
        boolean r111 = true;
    L54:
        if (r111 == false) goto L56;
        if (r11 == false) goto L56;
    L60:
        throw new IllegalStateException("Child drawer has absolute gravity " + gravityToString(r21) + " but this " + TAG + " already has a drawer view along that edge");
    L56:
        if (r111 == true) goto L61;
        if (r12 == true) goto L60;
    L61:
        if (r111 == false) goto L63;
        r11 = true;
    L64:
        r13.measure(ViewGroup.getChildMeasureSpec(r18, (this.mMinDrawerMargin + ((ViewGroup.MarginLayoutParams) r14).leftMargin) + ((ViewGroup.MarginLayoutParams) r14).rightMargin, ((ViewGroup.MarginLayoutParams) r14).width), ViewGroup.getChildMeasureSpec(r19, ((ViewGroup.MarginLayoutParams) r14).topMargin + ((ViewGroup.MarginLayoutParams) r14).bottomMargin, ((ViewGroup.MarginLayoutParams) r14).height));
        goto L65
    L63:
        r12 = true;
        goto L64
    L53:
        r111 = false;
        goto L54
    L67:
        throw new IllegalStateException("Child " + r13 + " at index " + r10 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
    L65:
        r10 = r10 + 1;
        goto L19
    L68:
        return;
    L15:
        if (ViewCompat.getFitsSystemWindows(this) == false) goto L17;
        r7 = true;
    L6:
        if (isInEditMode() == false) goto L70;
        if (r3 != 0) goto L10;
        r5 = 300;
    L10:
        if (r4 != 0) goto L12;
        r6 = 300;
        goto L12
    L70:
        throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r4) {
        if ((r4 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r4);
        return;
    L6:
        SavedState r5 = (SavedState) r4;
        super.onRestoreInstanceState(r5.getSuperState());
        int r3 = r5.openDrawerGravity;
        if (r3 == 0) goto L11;
        View r6 = findDrawerWithGravity(r3);
        if (r6 == null) goto L11;
        openDrawer(r6);
    L11:
        int r7 = r5.lockModeLeft;
        if (r7 == 3) goto L14;
        setDrawerLockMode(r7, 3);
    L14:
        int r8 = r5.lockModeRight;
        if (r8 == 3) goto L17;
        setDrawerLockMode(r8, 5);
    L17:
        int r9 = r5.lockModeStart;
        if (r9 == 3) goto L20;
        setDrawerLockMode(r9, 8388611);
    L20:
        int r10 = r5.lockModeEnd;
        if (r10 == 3) goto L24;
        setDrawerLockMode(r10, GravityCompat.END);
        return;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r3) {
        resolveShadowDrawables();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        int r4 = getChildCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L17;
        LayoutParams r6 = (LayoutParams) getChildAt(r5).getLayoutParams();
        int r7 = r6.openState;
        boolean r8 = true;
        if (r7 != 1) goto L7;
        boolean r9 = true;
    L9:
        if (r7 == 2) goto L12;
        r8 = false;
    L12:
        if (r9 == true) goto L16;
        if (r8 == true) goto L16;
        r5 = r5 + 1;
    L16:
        r3.openDrawerGravity = r6.gravity;
        goto L17
    L7:
        r9 = false;
    L17:
        r3.lockModeLeft = this.mLockModeLeft;
        r3.lockModeRight = this.mLockModeRight;
        r3.lockModeStart = this.mLockModeStart;
        r3.lockModeEnd = this.mLockModeEnd;
        return r3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r7) {
        this.mLeftDragger.processTouchEvent(r7);
        this.mRightDragger.processTouchEvent(r7);
        int r3 = r7.getAction() & 255;
        boolean r4 = false;
        if (r3 == 0) goto L21;
        if (r3 != 1) goto L6;
        float r5 = r7.getX();
        float r8 = r7.getY();
        View r6 = this.mLeftDragger.findTopChildUnder((int) r5, (int) r8);
        if (r6 != null) goto L12;
    L19:
        r4 = true;
    L20:
        closeDrawers(r4);
    L22:
        return true;
    L12:
        if (isContentView(r6) == false) goto L19;
        float r9 = r5 - this.mInitialMotionX;
        float r10 = r8 - this.mInitialMotionY;
        int r11 = this.mLeftDragger.getTouchSlop();
        if (((r9 * r9) + (r10 * r10)) >= (r11 * r11)) goto L19;
        View r12 = findOpenDrawer();
        if (r12 == null) goto L19;
        if (getDrawerLockMode(r12) != 2) goto L20;
    L6:
        if (r3 != 3) goto L22;
        closeDrawers(true);
        this.mChildrenCanceledTouch = false;
        goto L22
    L21:
        float r13 = r7.getX();
        float r14 = r7.getY();
        this.mInitialMotionX = r13;
        this.mInitialMotionY = r14;
        this.mChildrenCanceledTouch = false;
        goto L22
    }

    @Override // androidx.customview.widget.Openable
    public void open() {
        openDrawer(8388611);
    }

    public void openDrawer(@NonNull View r3) {
        openDrawer(r3, true);
    }

    public void removeDrawerListener(@NonNull DrawerListener r3) {
        if (r3 == null) goto L9;
        List<DrawerListener> r4 = this.mListeners;
        if (r4 != null) goto L7;
        return;
    L7:
        r4.remove(r3);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r3) {
        super.requestDisallowInterceptTouchEvent(r3);
        if (r3 == false) goto L6;
        closeDrawers(true);
        return;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInLayout == true) goto L6;
        super.requestLayout();
        return;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setChildInsets(Object r3, boolean r4) {
        this.mLastInsets = r3;
        this.mDrawStatusBarBackground = r4;
        if (r4 == false) goto L5;
    L7:
        boolean r5 = false;
    L8:
        setWillNotDraw(r5);
        requestLayout();
        return;
    L5:
        if (getBackground() != null) goto L7;
        r5 = true;
        goto L8
    }

    public void setDrawerElevation(float r3) {
        this.mDrawerElevation = r3;
        int r4 = 0;
    L4:
        if (r4 >= getChildCount()) goto L9;
        View r5 = getChildAt(r4);
        if (isDrawerView(r5) == false) goto L8;
        ViewCompat.setElevation(r5, this.mDrawerElevation);
    L8:
        r4 = r4 + 1;
        goto L4
    }

    @Deprecated
    public void setDrawerListener(DrawerListener r3) {
        DrawerListener r4 = this.mListener;
        if (r4 == null) goto L5;
        removeDrawerListener(r4);
    L5:
        if (r3 == null) goto L7;
        addDrawerListener(r3);
    L7:
        this.mListener = r3;
    }

    public void setDrawerLockMode(int r3) {
        setDrawerLockMode(r3, 3);
        setDrawerLockMode(r3, 5);
    }

    public void setDrawerShadow(Drawable r3, int r4) {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION == false) goto L6;
        return;
    L6:
        if ((r4 & 8388611) != 8388611) goto L9;
        this.mShadowStart = r3;
    L17:
        resolveShadowDrawables();
        invalidate();
        return;
    L9:
        if ((r4 & GravityCompat.END) != 8388613) goto L12;
        this.mShadowEnd = r3;
        goto L17
    L12:
        if ((r4 & 3) != 3) goto L15;
        this.mShadowLeft = r3;
        goto L17
    L15:
        if ((r4 & 5) != 5) goto L19;
        this.mShadowRight = r3;
        goto L17
    }

    public void setDrawerTitle(int r3, @Nullable CharSequence r4) {
        int r5 = GravityCompat.getAbsoluteGravity(r3, ViewCompat.getLayoutDirection(this));
        if (r5 != 3) goto L7;
        this.mTitleLeft = r4;
        return;
    L7:
        if (r5 != 5) goto L10;
        this.mTitleRight = r4;
        return;
    }

    void setDrawerViewOffset(View r3, float r4) {
        LayoutParams r5 = (LayoutParams) r3.getLayoutParams();
        if (r4 != r5.onScreen) goto L5;
        return;
    L5:
        r5.onScreen = r4;
        dispatchOnDrawerSlide(r3, r4);
    }

    public void setScrimColor(@ColorInt int r3) {
        this.mScrimColor = r3;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable r3) {
        this.mStatusBarBackground = r3;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int r3) {
        this.mStatusBarBackground = new ColorDrawable(r3);
        invalidate();
    }

    void updateDrawerState(int r5, View r6) {
        int r3 = this.mLeftDragger.getViewDragState();
        int r4 = this.mRightDragger.getViewDragState();
        if (r3 == 1) goto L11;
        if (r4 == 1) goto L11;
        int r7 = 2;
        if (r3 == 2) goto L12;
        if (r4 == 2) goto L12;
        r7 = 0;
    L12:
        if (r6 == null) goto L21;
        if (r5 != 0) goto L21;
        float r8 = ((LayoutParams) r6.getLayoutParams()).onScreen;
        if (r8 != 0.0f) goto L18;
        dispatchOnDrawerClosed(r6);
        goto L21
    L18:
        if (r8 != 1.0f) goto L21;
        dispatchOnDrawerOpened(r6);
    L21:
        if (r7 == this.mDrawerState) goto L27;
        this.mDrawerState = r7;
        List<DrawerListener> r9 = this.mListeners;
        if (r9 == null) goto L29;
        int r10 = r9.size() - 1;
    L25:
        if (r10 < 0) goto L30;
        this.mListeners.get(r10).onDrawerStateChanged(r7);
        r10 = r10 - 1;
        goto L25
    L30:
        return;
    L29:
        return;
    L27:
        return;
    L11:
        r7 = 1;
        goto L12
    }

    public DrawerLayout(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, androidx.drawerlayout.R.attr.drawerLayoutStyle);
    }

    public void closeDrawer(@NonNull View r5, boolean r6) {
        if (isDrawerView(r5) == false) goto L17;
        LayoutParams r3 = (LayoutParams) r5.getLayoutParams();
        if (this.mFirstLayout == false) goto L8;
        r3.onScreen = 0.0f;
        r3.openState = 0;
    L14:
        invalidate();
        return;
    L8:
        if (r6 == false) goto L13;
        r3.openState |= 4;
        if (checkDrawerViewAbsoluteGravity(r5, 3) == false) goto L12;
        this.mLeftDragger.smoothSlideViewTo(r5, -r5.getWidth(), r5.getTop());
        goto L14
    L12:
        this.mRightDragger.smoothSlideViewTo(r5, getWidth(), r5.getTop());
        goto L14
    L13:
        moveDrawerToOffset(r5, 0.0f);
        updateDrawerState(0, r5);
        r5.setVisibility(4);
        goto L14
    L17:
        throw new IllegalArgumentException("View " + r5 + " is not a sliding drawer");
    }

    void closeDrawers(boolean r10) {
        int r3 = getChildCount();
        int r4 = 0;
        boolean r5 = false;
    L3:
        if (r4 >= r3) goto L17;
        View r6 = getChildAt(r4);
        LayoutParams r7 = (LayoutParams) r6.getLayoutParams();
        if (isDrawerView(r6) == false) goto L16;
        if (r10 == true) goto L8;
    L10:
        int r8 = r6.getWidth();
        if (checkDrawerViewAbsoluteGravity(r6, 3) == false) goto L14;
        boolean r9 = this.mLeftDragger.smoothSlideViewTo(r6, -r8, r6.getTop());
    L13:
        r5 = r5 | r9;
        r7.isPeeking = false;
        goto L16
    L14:
        r9 = this.mRightDragger.smoothSlideViewTo(r6, getWidth(), r6.getTop());
        goto L13
    L8:
        if (r7.isPeeking == true) goto L10;
    L16:
        r4 = r4 + 1;
        goto L3
    L17:
        this.mLeftCallback.removeCallbacks();
        this.mRightCallback.removeCallbacks();
        if (r5 == false) goto L25;
        invalidate();
        return;
    }

    public void openDrawer(@NonNull View r4, boolean r5) {
        if (isDrawerView(r4) == false) goto L17;
        LayoutParams r3 = (LayoutParams) r4.getLayoutParams();
        if (this.mFirstLayout == false) goto L8;
        r3.onScreen = 1.0f;
        r3.openState = 1;
        updateChildrenImportantForAccessibility(r4, true);
        updateChildAccessibilityAction(r4);
    L14:
        invalidate();
        return;
    L8:
        if (r5 == false) goto L13;
        r3.openState |= 2;
        if (checkDrawerViewAbsoluteGravity(r4, 3) == false) goto L12;
        this.mLeftDragger.smoothSlideViewTo(r4, 0, r4.getTop());
        goto L14
    L12:
        this.mRightDragger.smoothSlideViewTo(r4, getWidth() - r4.getWidth(), r4.getTop());
        goto L14
    L13:
        moveDrawerToOffset(r4, 1.0f);
        updateDrawerState(0, r4);
        r4.setVisibility(0);
        goto L14
    L17:
        throw new IllegalArgumentException("View " + r4 + " is not a sliding drawer");
    }

    public DrawerLayout(@NonNull Context r7, @Nullable AttributeSet r8, int r9) {
        super(r7, r8, r9);
        this.mChildAccessibilityDelegate = new ChildAccessibilityDelegate();
        this.mScrimColor = DEFAULT_SCRIM_COLOR;
        this.mScrimPaint = new Paint();
        this.mFirstLayout = true;
        this.mLockModeLeft = 3;
        this.mLockModeRight = 3;
        this.mLockModeStart = 3;
        this.mLockModeEnd = 3;
        this.mShadowStart = null;
        this.mShadowEnd = null;
        this.mShadowLeft = null;
        this.mShadowRight = null;
        this.mActionDismiss = new AnonymousClass1(this);
        setDescendantFocusability(262144);
        float r3 = getResources().getDisplayMetrics().density;
        this.mMinDrawerMargin = (int) ((64.0f * r3) + 0.5f);
        float r4 = r3 * 400.0f;
        ViewDragCallback r5 = new ViewDragCallback(this, 3);
        this.mLeftCallback = r5;
        ViewDragCallback r6 = new ViewDragCallback(this, 5);
        this.mRightCallback = r6;
        ViewDragHelper r10 = ViewDragHelper.create(this, 1.0f, r5);
        this.mLeftDragger = r10;
        r10.setEdgeTrackingEnabled(1);
        r10.setMinVelocity(r4);
        r5.setDragger(r10);
        ViewDragHelper r11 = ViewDragHelper.create(this, 1.0f, r6);
        this.mRightDragger = r11;
        r11.setEdgeTrackingEnabled(2);
        r11.setMinVelocity(r4);
        r6.setDragger(r11);
        setFocusableInTouchMode(true);
        ViewCompat.setImportantForAccessibility(this, 1);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegate(this));
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.getFitsSystemWindows(this) == false) goto L10;
        setOnApplyWindowInsetsListener(new AnonymousClass2(this));
        setSystemUiVisibility(1280);
        TypedArray r12 = r7.obtainStyledAttributes(THEME_ATTRS);
        this.mStatusBarBackground = r12.getDrawable(0);     // Catch: Throwable -> L7
        r12.recycle();
    L7:
        th = move-exception;
        r12.recycle();
        throw th;
    L10:
        TypedArray r13 = r7.obtainStyledAttributes(r8, androidx.drawerlayout.R.styleable.DrawerLayout, r9, 0);
    L14:
        th = move-exception;
        r13.recycle();
        throw th;
    L12:
        if (r13.hasValue(androidx.drawerlayout.R.styleable.DrawerLayout_elevation) == false) goto L16;
        this.mDrawerElevation = r13.getDimension(androidx.drawerlayout.R.styleable.DrawerLayout_elevation, 0.0f);     // Catch: Throwable -> L14
    L17:
        r13.recycle();
        this.mNonDrawerViews = new ArrayList();
        return;
    L16:
        this.mDrawerElevation = getResources().getDimension(androidx.drawerlayout.R.dimen.def_drawer_elevation);     // Catch: Throwable -> L14
        goto L17
    }

    public void setDrawerLockMode(int r4, int r5) {
        int r3 = GravityCompat.getAbsoluteGravity(r5, ViewCompat.getLayoutDirection(this));
        if (r5 != 3) goto L5;
        this.mLockModeLeft = r4;
    L15:
        if (r4 == 0) goto L21;
        if (r3 != 3) goto L18;
        ViewDragHelper r6 = this.mLeftDragger;
    L19:
        r6.cancel();
        goto L21
    L18:
        r6 = this.mRightDragger;
    L21:
        if (r4 != 1) goto L23;
        View r7 = findDrawerWithGravity(r3);
        if (r7 == null) goto L34;
        closeDrawer(r7);
        return;
    L34:
        return;
    L23:
        if (r4 != 2) goto L35;
        View r8 = findDrawerWithGravity(r3);
        if (r8 == null) goto L33;
        openDrawer(r8);
        return;
    L33:
        return;
    L35:
        return;
    L5:
        if (r5 != 5) goto L7;
        this.mLockModeRight = r4;
        goto L15
    L7:
        if (r5 != 8388611) goto L9;
        this.mLockModeStart = r4;
        goto L15
    L9:
        if (r5 != 8388613) goto L15;
        this.mLockModeEnd = r4;
        goto L15
    }

    public void setStatusBarBackground(int r3) {
        if (r3 == 0) goto L4;
        Drawable r4 = ContextCompat.getDrawable(getContext(), r3);
    L5:
        this.mStatusBarBackground = r4;
        invalidate();
        return;
    L4:
        r4 = null;
        goto L5
    }

    public boolean isDrawerVisible(int r3) {
        View r4 = findDrawerWithGravity(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        return isDrawerVisible(r4);
    }

    public boolean isDrawerOpen(int r3) {
        View r4 = findDrawerWithGravity(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        return isDrawerOpen(r4);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    public void setDrawerShadow(@DrawableRes int r3, int r4) {
        setDrawerShadow(ContextCompat.getDrawable(getContext(), r3), r4);
    }

    public int getDrawerLockMode(@NonNull View r4) {
        if (isDrawerView(r4) == false) goto L7;
        return getDrawerLockMode(((LayoutParams) r4.getLayoutParams()).gravity);
    L7:
        throw new IllegalArgumentException("View " + r4 + " is not a drawer");
    }

    public void setDrawerLockMode(int r3, @NonNull View r4) {
        if (isDrawerView(r4) == false) goto L7;
        setDrawerLockMode(r3, ((LayoutParams) r4.getLayoutParams()).gravity);
        return;
    L7:
        throw new IllegalArgumentException("View " + r4 + " is not a drawer with appropriate layout_gravity");
    }

    public void closeDrawer(int r3) {
        closeDrawer(r3, true);
    }

    public void closeDrawer(int r3, boolean r4) {
        View r5 = findDrawerWithGravity(r3);
        if (r5 == null) goto L7;
        closeDrawer(r5, r4);
        return;
    L7:
        throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(r3));
    }

    public void openDrawer(int r3) {
        openDrawer(r3, true);
    }

    public void openDrawer(int r3, boolean r4) {
        View r5 = findDrawerWithGravity(r3);
        if (r5 == null) goto L7;
        openDrawer(r5, r4);
        return;
    L7:
        throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(r3));
    }
}
