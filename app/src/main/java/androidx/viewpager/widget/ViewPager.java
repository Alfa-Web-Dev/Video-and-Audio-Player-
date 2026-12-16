package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.CallSuper;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final Comparator<ItemInfo> COMPARATOR = null;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    static final int[] LAYOUT_ATTRS = null;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    private static final Interpolator sInterpolator = null;
    private static final ViewPositionComparator sPositionComparator = null;
    private int mActivePointerId;
    PagerAdapter mAdapter;
    private List<OnAdapterChangeListener> mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private final Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private OnPageChangeListener mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private final ArrayList<ItemInfo> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private EdgeEffect mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private PagerObserver mObserver;
    private int mOffscreenPageLimit;
    private OnPageChangeListener mOnPageChangeListener;
    private List<OnPageChangeListener> mOnPageChangeListeners;
    private int mPageMargin;
    private PageTransformer mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private EdgeEffect mRightEdge;
    private int mScrollState;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private final ItemInfo mTempItem;
    private final Rect mTempRect;
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    static class ItemInfo {
        Object object;
        float offset;
        int position;
        boolean scrolling;
        float widthFactor;

        ItemInfo() {
        }
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        int childIndex;
        public int gravity;
        public boolean isDecor;
        boolean needsMeasure;
        int position;
        float widthFactor;

        public LayoutParams() {
            super(-1, -1);
            this.widthFactor = 0.0f;
        }

        public LayoutParams(Context r3, AttributeSet r4) {
            super(r3, r4);
            this.widthFactor = 0.0f;
            TypedArray r5 = r3.obtainStyledAttributes(r4, ViewPager.LAYOUT_ATTRS);
            this.gravity = r5.getInteger(0, 48);
            r5.recycle();
        }
    }

    class MyAccessibilityDelegate extends AccessibilityDelegateCompat {
        final /* synthetic */ ViewPager this$0;

        MyAccessibilityDelegate(ViewPager r3) {
            this.this$0 = r3;
        }

        private boolean canScroll() {
            PagerAdapter r3 = this.this$0.mAdapter;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.getCount() <= 1) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View r3, AccessibilityEvent r4) {
            super.onInitializeAccessibilityEvent(r3, r4);
            r4.setClassName(ViewPager.class.getName());
            r4.setScrollable(canScroll());
            if (r4.getEventType() != 4096) goto L8;
            PagerAdapter r5 = this.this$0.mAdapter;
            if (r5 == null) goto L9;
            r4.setItemCount(r5.getCount());
            r4.setFromIndex(this.this$0.mCurItem);
            r4.setToIndex(this.this$0.mCurItem);
            return;
        L9:
            return;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View r3, AccessibilityNodeInfoCompat r4) {
            super.onInitializeAccessibilityNodeInfo(r3, r4);
            r4.setClassName(ViewPager.class.getName());
            r4.setScrollable(canScroll());
            if (this.this$0.canScrollHorizontally(1) == false) goto L6;
            r4.addAction(4096);
        L6:
            if (this.this$0.canScrollHorizontally(-1) == false) goto L9;
            r4.addAction(8192);
            return;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View r3, int r4, Bundle r5) {
            if (super.performAccessibilityAction(r3, r4, r5) == false) goto L6;
            return true;
        L6:
            if (r4 == 4096) goto L16;
            if (r4 == 8192) goto L11;
            return false;
        L11:
            if (this.this$0.canScrollHorizontally(-1) == false) goto L14;
            ViewPager r6 = this.this$0;
            r6.setCurrentItem(r6.mCurItem - 1);
            return true;
        L14:
            return false;
        L16:
            if (this.this$0.canScrollHorizontally(1) == false) goto L19;
            ViewPager r7 = this.this$0;
            r7.setCurrentItem(r7.mCurItem + 1);
            return true;
        L19:
            return false;
        }
    }

    public interface OnAdapterChangeListener {
        void onAdapterChanged(@NonNull ViewPager r3, @Nullable PagerAdapter r4, @Nullable PagerAdapter r5);
    }

    public interface OnPageChangeListener {
        void onPageScrollStateChanged(int r3);

        void onPageScrolled(int r3, float r4, @Px int r5);

        void onPageSelected(int r3);
    }

    public interface PageTransformer {
        void transformPage(@NonNull View r3, float r4);
    }

    private class PagerObserver extends DataSetObserver {
        final /* synthetic */ ViewPager this$0;

        PagerObserver(ViewPager r3) {
            this.this$0 = r3;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            this.this$0.dataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            this.this$0.dataSetChanged();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        Parcelable adapterState;
        ClassLoader loader;
        int position;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SavedState(@NonNull Parcelable r3) {
            super(r3);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.position + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeInt(this.position);
            r3.writeParcelable(this.adapterState, r4);
        }

        SavedState(Parcel r3, ClassLoader r4) {
            super(r3, r4);
            if (r4 != null) goto L5;
            r4 = getClass().getClassLoader();
        L5:
            this.position = r3.readInt();
            this.adapterState = r3.readParcelable(r4);
            this.loader = r4;
        }
    }

    public static class SimpleOnPageChangeListener implements OnPageChangeListener {
        public SimpleOnPageChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r3, float r4, int r5) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
        }
    }

    static class ViewPositionComparator implements Comparator<View> {
        ViewPositionComparator() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(View r3, View r4) {
            return compare2(r3, r4);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(View r3, View r4) {
            LayoutParams r5 = (LayoutParams) r3.getLayoutParams();
            LayoutParams r6 = (LayoutParams) r4.getLayoutParams();
            boolean r7 = r5.isDecor;
            if (r7 == r6.isDecor) goto L10;
            if (r7 == false) goto L7;
            return 1;
        L7:
            return -1;
        L10:
            return r5.position - r6.position;
        }
    }

    static {
        LAYOUT_ATTRS = new int[]{R.attr.layout_gravity};
        COMPARATOR = new AnonymousClass1();
        sInterpolator = new AnonymousClass2();
        sPositionComparator = new ViewPositionComparator();
    }

    public ViewPager(@NonNull Context r3) {
        super(r3);
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new AnonymousClass3(this);
        this.mScrollState = 0;
        initViewPager();
    }

    private void calculatePageOffsets(ItemInfo r11, int r12, ItemInfo r13) {
        int r3 = this.mAdapter.getCount();
        int r4 = getClientWidth();
        if (r4 <= 0) goto L5;
        float r5 = this.mPageMargin / r4;
    L7:
        if (r13 == null) goto L39;
        int r6 = r13.position;
        int r7 = r11.position;
        if (r6 >= r7) goto L25;
        float r8 = (r13.offset + r13.widthFactor) + r5;
        int r9 = r6 + 1;
        int r14 = 0;
    L12:
        if (r9 > r11.position) goto L39;
        if (r14 >= this.mItems.size()) goto L39;
        ItemInfo r10 = this.mItems.get(r14);
    L16:
        ItemInfo r15 = r10;
        if (r9 <= r15.position) goto L22;
        if (r14 >= (this.mItems.size() - 1)) goto L22;
        r14 = r14 + 1;
        r10 = this.mItems.get(r14);
    L22:
        if (r9 >= r15.position) goto L24;
        r8 = r8 + (this.mAdapter.getPageWidth(r9) + r5);
        r9 = r9 + 1;
        goto L22
    L24:
        r15.offset = r8;
        r8 = r8 + (r15.widthFactor + r5);
        r9 = r9 + 1;
        goto L12
    L25:
        if (r6 <= r7) goto L39;
        int r16 = this.mItems.size() - 1;
        float r17 = r13.offset;
    L27:
        r6 = r6 - 1;
        if (r6 < r11.position) goto L39;
        if (r16 < 0) goto L39;
        ItemInfo r18 = this.mItems.get(r16);
    L31:
        ItemInfo r19 = r18;
        if (r6 >= r19.position) goto L36;
        if (r16 <= 0) goto L36;
        r16 = r16 - 1;
        r18 = this.mItems.get(r16);
    L36:
        if (r6 <= r19.position) goto L38;
        r17 = r17 - (this.mAdapter.getPageWidth(r6) + r5);
        r6 = r6 - 1;
        goto L36
    L38:
        r17 = r17 - (r19.widthFactor + r5);
        r19.offset = r17;
    L39:
        int r110 = this.mItems.size();
        float r20 = r11.offset;
        int r21 = r11.position;
        int r22 = r21 - 1;
        if (r21 != 0) goto L42;
        float r23 = r20;
    L43:
        this.mFirstOffset = r23;
        int r24 = r3 - 1;
        if (r21 != r24) goto L46;
        float r25 = (r11.widthFactor + r20) - 1.0f;
    L47:
        this.mLastOffset = r25;
        int r26 = r12 - 1;
    L48:
        if (r26 < 0) goto L57;
        ItemInfo r27 = this.mItems.get(r26);
    L50:
        int r28 = r27.position;
        if (r22 <= r28) goto L53;
        r20 = r20 - (this.mAdapter.getPageWidth(r22) + r5);
        r22 = r22 - 1;
        goto L50
    L53:
        r20 = r20 - (r27.widthFactor + r5);
        r27.offset = r20;
        if (r28 != 0) goto L56;
        this.mFirstOffset = r20;
    L56:
        r26 = r26 - 1;
        r22 = r22 - 1;
        goto L48
    L57:
        float r29 = (r11.offset + r11.widthFactor) + r5;
        int r111 = r11.position + 1;
        int r112 = r12 + 1;
    L58:
        if (r112 >= r110) goto L66;
        ItemInfo r30 = this.mItems.get(r112);
    L60:
        int r31 = r30.position;
        if (r111 >= r31) goto L63;
        r29 = r29 + (this.mAdapter.getPageWidth(r111) + r5);
        r111 = r111 + 1;
        goto L60
    L63:
        if (r31 != r24) goto L65;
        this.mLastOffset = (r30.widthFactor + r29) - 1.0f;
    L65:
        r30.offset = r29;
        r29 = r29 + (r30.widthFactor + r5);
        r112 = r112 + 1;
        r111 = r111 + 1;
        goto L58
    L66:
        this.mNeedCalculatePageOffsets = false;
        return;
    L46:
        r25 = Float.MAX_VALUE;
        goto L47
    L42:
        r23 = -3.4028235E38f;
        goto L43
    L5:
        r5 = 0.0f;
        goto L7
    }

    private void completeScroll(boolean r8) {
        if (this.mScrollState != 2) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L15;
        setScrollingCacheEnabled(false);
        if (this.mScroller.isFinished() == true) goto L15;
        this.mScroller.abortAnimation();
        int r4 = getScrollX();
        int r5 = getScrollY();
        int r6 = this.mScroller.getCurrX();
        int r7 = this.mScroller.getCurrY();
        if (r4 != r6) goto L12;
        if (r5 == r7) goto L15;
    L12:
        scrollTo(r6, r7);
        if (r6 == r4) goto L15;
        pageScrolled(r6);
    L15:
        this.mPopulatePending = false;
        int r9 = 0;
    L17:
        if (r9 >= this.mItems.size()) goto L22;
        ItemInfo r10 = this.mItems.get(r9);
        if (r10.scrolling == false) goto L21;
        r10.scrolling = false;
        r3 = true;
    L21:
        r9 = r9 + 1;
        goto L17
    L22:
        if (r3 == false) goto L31;
        if (r8 == false) goto L26;
        ViewCompat.postOnAnimation(this, this.mEndScrollRunnable);
        return;
    L26:
        this.mEndScrollRunnable.run();
        return;
    L31:
        return;
    L5:
        r3 = false;
        goto L6
    }

    private int determineTargetPage(int r3, float r4, int r5, int r6) {
        if (Math.abs(r6) <= this.mFlingDistance) goto L10;
        if (Math.abs(r5) <= this.mMinimumVelocity) goto L10;
        if (r5 > 0) goto L15;
        r3 = r3 + 1;
    L15:
        if (this.mItems.size() <= 0) goto L18;
        ItemInfo r7 = this.mItems.get(0);
        ArrayList<ItemInfo> r8 = this.mItems;
        return Math.max(r7.position, Math.min(r3, r8.get(r8.size() - 1).position));
    L18:
        return r3;
    L10:
        if (r3 < this.mCurItem) goto L12;
        float r9 = 0.4f;
    L13:
        r3 = r3 + ((int) (r4 + r9));
        goto L15
    L12:
        r9 = 0.6f;
        goto L13
    }

    private void dispatchOnPageScrolled(int r4, float r5, int r6) {
        OnPageChangeListener r3 = this.mOnPageChangeListener;
        if (r3 == null) goto L5;
        r3.onPageScrolled(r4, r5, r6);
    L5:
        List<OnPageChangeListener> r7 = this.mOnPageChangeListeners;
        if (r7 == null) goto L13;
        int r8 = r7.size();
        int r9 = 0;
    L8:
        if (r9 >= r8) goto L13;
        OnPageChangeListener r10 = this.mOnPageChangeListeners.get(r9);
        if (r10 == null) goto L12;
        r10.onPageScrolled(r4, r5, r6);
    L12:
        r9 = r9 + 1;
    L13:
        OnPageChangeListener r11 = this.mInternalPageChangeListener;
        if (r11 == null) goto L20;
        r11.onPageScrolled(r4, r5, r6);
        return;
    }

    private void dispatchOnPageSelected(int r4) {
        OnPageChangeListener r3 = this.mOnPageChangeListener;
        if (r3 == null) goto L5;
        r3.onPageSelected(r4);
    L5:
        List<OnPageChangeListener> r5 = this.mOnPageChangeListeners;
        if (r5 == null) goto L13;
        int r6 = r5.size();
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L13;
        OnPageChangeListener r8 = this.mOnPageChangeListeners.get(r7);
        if (r8 == null) goto L12;
        r8.onPageSelected(r4);
    L12:
        r7 = r7 + 1;
    L13:
        OnPageChangeListener r9 = this.mInternalPageChangeListener;
        if (r9 == null) goto L20;
        r9.onPageSelected(r4);
        return;
    }

    private void dispatchOnScrollStateChanged(int r4) {
        OnPageChangeListener r3 = this.mOnPageChangeListener;
        if (r3 == null) goto L5;
        r3.onPageScrollStateChanged(r4);
    L5:
        List<OnPageChangeListener> r5 = this.mOnPageChangeListeners;
        if (r5 == null) goto L13;
        int r6 = r5.size();
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L13;
        OnPageChangeListener r8 = this.mOnPageChangeListeners.get(r7);
        if (r8 == null) goto L12;
        r8.onPageScrollStateChanged(r4);
    L12:
        r7 = r7 + 1;
    L13:
        OnPageChangeListener r9 = this.mInternalPageChangeListener;
        if (r9 == null) goto L20;
        r9.onPageScrollStateChanged(r4);
        return;
    }

    private void enableLayers(boolean r7) {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        if (r7 == false) goto L6;
        int r5 = this.mPageTransformerLayerType;
    L7:
        getChildAt(r4).setLayerType(r5, null);
        r4 = r4 + 1;
        goto L3
    L6:
        r5 = 0;
        goto L7
    }

    private void endDrag() {
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker r3 = this.mVelocityTracker;
        if (r3 == null) goto L6;
        r3.recycle();
        this.mVelocityTracker = null;
        return;
    }

    private Rect getChildRectInPagerCoordinates(Rect r3, View r4) {
        if (r3 != null) goto L4;
        r3 = new Rect();
    L4:
        if (r4 != null) goto L7;
        r3.set(0, 0, 0, 0);
        return r3;
    L7:
        r3.left = r4.getLeft();
        r3.right = r4.getRight();
        r3.top = r4.getTop();
        r3.bottom = r4.getBottom();
        ViewParent r5 = r4.getParent();
    L9:
        if ((r5 instanceof ViewGroup) == false) goto L12;
        if (r5 == this) goto L12;
        ViewGroup r6 = (ViewGroup) r5;
        r3.left += r6.getLeft();
        r3.right += r6.getRight();
        r3.top += r6.getTop();
        r3.bottom += r6.getBottom();
        r5 = r6.getParent();
    L12:
        return r3;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private ItemInfo infoForCurrentScrollPosition() {
        int r3 = getClientWidth();
        float r4 = 0.0f;
        if (r3 <= 0) goto L5;
        float r5 = getScrollX() / r3;
    L6:
        if (r3 <= 0) goto L8;
        float r6 = this.mPageMargin / r3;
    L9:
        int r8 = 0;
        boolean r9 = true;
        ItemInfo r7 = null;
        int r10 = -1;
        float r11 = 0.0f;
    L11:
        if (r8 >= this.mItems.size()) goto L28;
        ItemInfo r12 = this.mItems.get(r8);
        if (r9 == true) goto L17;
        int r13 = r10 + 1;
        if (r12.position == r13) goto L17;
        r12 = this.mTempItem;
        r12.offset = (r4 + r11) + r6;
        r12.position = r13;
        r12.widthFactor = this.mAdapter.getPageWidth(r13);
        r8 = r8 - 1;
    L17:
        ItemInfo r14 = r12;
        r4 = r14.offset;
        float r15 = (r14.widthFactor + r4) + r6;
        if (r9 == true) goto L22;
        if (r5 < r4) goto L28;
    L22:
        if (r5 < r15) goto L27;
        if (r8 == (this.mItems.size() - 1)) goto L27;
        int r16 = r14.position;
        float r17 = r14.widthFactor;
        r8 = r8 + 1;
        r10 = r16;
        r11 = r17;
        r7 = r14;
        r9 = false;
    L27:
        return r14;
    L28:
        return r7;
    L8:
        r6 = 0.0f;
        goto L9
    L5:
        r5 = 0.0f;
        goto L6
    }

    private static boolean isDecorView(@NonNull View r3) {
        if (r3.getClass().getAnnotation(DecorView.class) == null) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean isGutterDrag(float r4, float r5) {
        if (r4 >= this.mGutterSize) goto L7;
        if (r5 <= 0.0f) goto L7;
        return true;
    L7:
        if (r4 > (getWidth() - this.mGutterSize)) goto L9;
        return false;
    L9:
        if (r5 >= 0.0f) goto L15;
        return true;
    L15:
        return false;
    }

    private void onSecondaryPointerUp(MotionEvent r4) {
        int r3 = r4.getActionIndex();
        if (r4.getPointerId(r3) != this.mActivePointerId) goto L11;
        if (r3 != 0) goto L6;
        int r5 = 1;
    L7:
        this.mLastMotionX = r4.getX(r5);
        this.mActivePointerId = r4.getPointerId(r5);
        VelocityTracker r6 = this.mVelocityTracker;
        if (r6 == null) goto L12;
        r6.clear();
        return;
    L12:
        return;
    L6:
        r5 = 0;
        goto L7
    }

    private boolean pageScrolled(int r8) {
        if (this.mItems.size() == 0) goto L5;
        ItemInfo r3 = infoForCurrentScrollPosition();
        int r4 = getClientWidth();
        int r5 = this.mPageMargin;
        int r6 = r4 + r5;
        float r7 = r4;
        int r9 = r3.position;
        float r10 = ((r8 / r7) - r3.offset) / (r3.widthFactor + (r5 / r7));
        this.mCalledSuper = false;
        onPageScrolled(r9, r10, (int) (r6 * r10));
        if (this.mCalledSuper == false) goto L17;
        return true;
    L17:
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    L5:
        if (this.mFirstLayout == false) goto L7;
        return false;
    L7:
        this.mCalledSuper = false;
        onPageScrolled(0, 0.0f, 0);
        if (this.mCalledSuper == false) goto L11;
        return false;
    L11:
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean performDrag(float r10) {
        float r3 = this.mLastMotionX - r10;
        this.mLastMotionX = r10;
        float r11 = getScrollX() + r3;
        float r4 = getClientWidth();
        float r5 = this.mFirstOffset * r4;
        float r6 = this.mLastOffset * r4;
        boolean r7 = false;
        ItemInfo r8 = this.mItems.get(0);
        ArrayList<ItemInfo> r9 = this.mItems;
        ItemInfo r12 = r9.get(r9.size() - 1);
        if (r8.position == 0) goto L5;
        r5 = r8.offset * r4;
        boolean r13 = false;
    L7:
        if (r12.position == (this.mAdapter.getCount() - 1)) goto L9;
        r6 = r12.offset * r4;
        boolean r14 = false;
    L11:
        if (r11 >= r5) goto L16;
        if (r13 == false) goto L14;
        this.mLeftEdge.onPull(Math.abs(r5 - r11) / r4);
        r7 = true;
    L14:
        r11 = r5;
    L20:
        int r15 = (int) r11;
        this.mLastMotionX += r11 - r15;
        scrollTo(r15, getScrollY());
        pageScrolled(r15);
        return r7;
    L16:
        if (r11 <= r6) goto L20;
        if (r14 == false) goto L19;
        this.mRightEdge.onPull(Math.abs(r11 - r6) / r4);
        r7 = true;
    L19:
        r11 = r6;
        goto L20
    L9:
        r14 = true;
        goto L11
    L5:
        r13 = true;
        goto L7
    }

    private void recomputeScrollPosition(int r3, int r4, int r5, int r6) {
        if (r4 > 0) goto L4;
    L11:
        ItemInfo r7 = infoForPosition(this.mCurItem);
        if (r7 == null) goto L14;
        float r8 = Math.min(r7.offset, this.mLastOffset);
    L15:
        int r9 = (int) (r8 * ((r3 - getPaddingLeft()) - getPaddingRight()));
        if (r9 == getScrollX()) goto L19;
        completeScroll(false);
        scrollTo(r9, getScrollY());
        return;
    L19:
        return;
    L14:
        r8 = 0.0f;
        goto L15
    L4:
        if (this.mItems.isEmpty() == true) goto L11;
        if (this.mScroller.isFinished() == true) goto L9;
        this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
        return;
    L9:
        scrollTo((int) ((getScrollX() / (((r4 - getPaddingLeft()) - getPaddingRight()) + r6)) * (((r3 - getPaddingLeft()) - getPaddingRight()) + r5)), getScrollY());
    }

    private void removeNonDecorViews() {
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L9;
        if (((LayoutParams) getChildAt(r3).getLayoutParams()).isDecor == true) goto L8;
        removeViewAt(r3);
        r3 = r3 - 1;
    L8:
        r3 = r3 + 1;
        goto L4
    }

    private void requestParentDisallowInterceptTouchEvent(boolean r3) {
        ViewParent r4 = getParent();
        if (r4 == null) goto L6;
        r4.requestDisallowInterceptTouchEvent(r3);
        return;
    }

    private boolean resetTouch() {
        this.mActivePointerId = -1;
        endDrag();
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        if (this.mLeftEdge.isFinished() == false) goto L5;
        return true;
    L5:
        if (this.mRightEdge.isFinished() == true) goto L11;
        return false;
    L11:
        return true;
    }

    private void scrollToItem(int r6, boolean r7, int r8, boolean r9) {
        ItemInfo r3 = infoForPosition(r6);
        if (r3 == null) goto L5;
        int r4 = (int) (getClientWidth() * Math.max(this.mFirstOffset, Math.min(r3.offset, this.mLastOffset)));
    L6:
        if (r7 == false) goto L11;
        smoothScrollTo(r4, 0, r8);
        if (r9 == false) goto L15;
        dispatchOnPageSelected(r6);
        return;
    L15:
        return;
    L11:
        if (r9 == false) goto L13;
        dispatchOnPageSelected(r6);
    L13:
        completeScroll(false);
        scrollTo(r4, 0);
        pageScrolled(r4);
        return;
    L5:
        r4 = 0;
        goto L6
    }

    private void setScrollingCacheEnabled(boolean r3) {
        if (this.mScrollingCacheEnabled == r3) goto L6;
        this.mScrollingCacheEnabled = r3;
        return;
    }

    private void sortChildDrawingOrder() {
        if (this.mDrawingOrder == 0) goto L14;
        ArrayList<View> r3 = this.mDrawingOrderedChildren;
        if (r3 != null) goto L7;
        this.mDrawingOrderedChildren = new ArrayList();
    L8:
        int r4 = getChildCount();
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L11;
        View r6 = getChildAt(r5);
        this.mDrawingOrderedChildren.add(r6);
        r5 = r5 + 1;
        goto L9
    L11:
        Collections.sort(this.mDrawingOrderedChildren, sPositionComparator);
        return;
    L7:
        r3.clear();
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> r7, int r8, int r9) {
        int r3 = r7.size();
        int r4 = getDescendantFocusability();
        if (r4 == 393216) goto L16;
        int r5 = 0;
    L6:
        if (r5 >= getChildCount()) goto L16;
        View r6 = getChildAt(r5);
        if (r6.getVisibility() != 0) goto L14;
        ItemInfo r10 = infoForChild(r6);
        if (r10 == null) goto L14;
        if (r10.position != this.mCurItem) goto L14;
        r6.addFocusables(r7, r8, r9);
    L14:
        r5 = r5 + 1;
    L16:
        if (r4 != 262144) goto L20;
        if (r3 == r7.size()) goto L20;
        return;
    L20:
        if (isFocusable() == true) goto L23;
        return;
    L23:
        if ((r9 & 1) == 1) goto L25;
    L29:
        r7.add(this);
        return;
    L25:
        if (isInTouchMode() == false) goto L29;
        if (isFocusableInTouchMode() == true) goto L29;
    }

    ItemInfo addNewItem(int r3, int r4) {
        ItemInfo r5 = new ItemInfo();
        r5.position = r3;
        r5.object = this.mAdapter.instantiateItem(this, r3);
        r5.widthFactor = this.mAdapter.getPageWidth(r3);
        if (r4 >= 0) goto L5;
    L9:
        this.mItems.add(r5);
        return r5;
    L5:
        if (r4 >= this.mItems.size()) goto L9;
        this.mItems.add(r4, r5);
        return r5;
    }

    public void addOnAdapterChangeListener(@NonNull OnAdapterChangeListener r3) {
        if (this.mAdapterChangeListeners != null) goto L5;
        this.mAdapterChangeListeners = new ArrayList();
    L5:
        this.mAdapterChangeListeners.add(r3);
    }

    public void addOnPageChangeListener(@NonNull OnPageChangeListener r3) {
        if (this.mOnPageChangeListeners != null) goto L5;
        this.mOnPageChangeListeners = new ArrayList();
    L5:
        this.mOnPageChangeListeners.add(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> r5) {
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L13;
        View r4 = getChildAt(r3);
        if (r4.getVisibility() != 0) goto L12;
        ItemInfo r6 = infoForChild(r4);
        if (r6 == null) goto L12;
        if (r6.position != this.mCurItem) goto L12;
        r4.addTouchables(r5);
    L12:
        r3 = r3 + 1;
        goto L4
    }

    @Override // android.view.ViewGroup
    public void addView(View r4, int r5, ViewGroup.LayoutParams r6) {
        if (checkLayoutParams(r6) == true) goto L5;
        r6 = generateLayoutParams(r6);
    L5:
        LayoutParams r3 = (LayoutParams) r6;
        boolean r7 = r3.isDecor | isDecorView(r4);
        r3.isDecor = r7;
        if (this.mInLayout == false) goto L12;
        if (r7 == true) goto L11;
        r3.needsMeasure = true;
        addViewInLayout(r4, r5, r6);
        return;
    L11:
        throw new IllegalStateException("Cannot add pager decor view during layout");
    L12:
        super.addView(r4, r5, r6);
    }

    public boolean arrowScroll(int r5) {
        View r3 = findFocus();
        if (r3 != this) goto L5;
    L4:
        r3 = null;
    L17:
        View r4 = FocusFinder.getInstance().findNextFocus(this, r3, r5);
        if (r4 == null) goto L32;
        if (r4 == r3) goto L32;
        if (r5 != 17) goto L26;
        int r6 = getChildRectInPagerCoordinates(this.mTempRect, r4).left;
        int r7 = getChildRectInPagerCoordinates(this.mTempRect, r3).left;
        if (r3 == null) goto L25;
        if (r6 < r7) goto L25;
        boolean r8 = pageLeft();
    L43:
        if (r8 == false) goto L45;
        playSoundEffect(SoundEffectConstants.getContantForFocusDirection(r5));
    L45:
        return r8;
    L25:
        r8 = r4.requestFocus();
        goto L43
    L26:
        if (r5 != 66) goto L40;
        int r9 = getChildRectInPagerCoordinates(this.mTempRect, r4).left;
        int r10 = getChildRectInPagerCoordinates(this.mTempRect, r3).left;
        if (r3 == null) goto L31;
        if (r9 > r10) goto L31;
        r8 = pageRight();
    L31:
        r8 = r4.requestFocus();
    L40:
        r8 = false;
    L32:
        if (r5 != 17) goto L34;
    L42:
        r8 = pageLeft();
        goto L43
    L34:
        if (r5 == 1) goto L42;
        if (r5 != 66) goto L38;
    L41:
        r8 = pageRight();
        goto L43
    L38:
        if (r5 != 2) goto L40;
    L5:
        if (r3 == null) goto L17;
        ViewParent r11 = r3.getParent();
    L8:
        if ((r11 instanceof ViewGroup) == false) goto L12;
        if (r11 == this) goto L17;
        r11 = r11.getParent();
        goto L8
    L12:
        StringBuilder r12 = new StringBuilder();
        r12.append(r3.getClass().getSimpleName());
        ViewParent r13 = r3.getParent();
    L14:
        if ((r13 instanceof ViewGroup) == false) goto L16;
        r12.append(" => ");
        r12.append(r13.getClass().getSimpleName());
        r13 = r13.getParent();
        goto L14
    L16:
        Log.e(TAG, "arrowScroll tried to find focus based on non-child current focused view " + r12.toString());
        goto L4
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged == false) goto L6;
        return false;
    L6:
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionX = 0.0f;
        this.mInitialMotionX = 0.0f;
        VelocityTracker r3 = this.mVelocityTracker;
        if (r3 != null) goto L9;
        this.mVelocityTracker = VelocityTracker.obtain();
    L10:
        long r4 = SystemClock.uptimeMillis();
        MotionEvent r5 = MotionEvent.obtain(r4, r4, 0, 0.0f, 0.0f, 0);
        this.mVelocityTracker.addMovement(r5);
        r5.recycle();
        this.mFakeDragBeginTime = r4;
        return true;
    L9:
        r3.clear();
        goto L10
    }

    protected boolean canScroll(View r12, boolean r13, int r14, int r15, int r16) {
        if ((r12 instanceof ViewGroup) == false) goto L18;
        ViewGroup r3 = (ViewGroup) r12;
        int r4 = r12.getScrollX();
        int r5 = r12.getScrollY();
        int r6 = r3.getChildCount() - 1;
    L5:
        if (r6 < 0) goto L18;
        View r7 = r3.getChildAt(r6);
        int r8 = r15 + r4;
        if (r8 < r7.getLeft()) goto L17;
        if (r8 >= r7.getRight()) goto L17;
        int r9 = r16 + r5;
        if (r9 < r7.getTop()) goto L17;
        if (r9 >= r7.getBottom()) goto L17;
        if (canScroll(r7, true, r14, r8 - r7.getLeft(), r9 - r7.getTop()) == false) goto L17;
        return true;
    L17:
        r6 = r6 - 1;
    L18:
        if (r13 == true) goto L20;
        return false;
    L20:
        if (r12.canScrollHorizontally(-r14) == false) goto L31;
        return true;
    L31:
        return false;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int r5) {
        if (this.mAdapter != null) goto L5;
        return false;
    L5:
        int r3 = getClientWidth();
        int r4 = getScrollX();
        if (r5 < 0) goto L8;
        if (r5 > 0) goto L13;
    L15:
        return false;
    L13:
        if (r4 >= ((int) (r3 * this.mLastOffset))) goto L15;
        return true;
    L8:
        if (r4 <= ((int) (r3 * this.mFirstOffset))) goto L10;
        return true;
    L10:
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

    public void clearOnPageChangeListeners() {
        List<OnPageChangeListener> r3 = this.mOnPageChangeListeners;
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() == false) goto L5;
    L14:
        completeScroll(true);
        return;
    L5:
        if (this.mScroller.computeScrollOffset() == false) goto L14;
        int r3 = getScrollX();
        int r4 = getScrollY();
        int r5 = this.mScroller.getCurrX();
        int r6 = this.mScroller.getCurrY();
        if (r3 != r5) goto L9;
        if (r4 != r6) goto L9;
    L12:
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L9:
        scrollTo(r5, r6);
        if (pageScrolled(r5) == true) goto L12;
        this.mScroller.abortAnimation();
        scrollTo(0, r6);
        goto L12
    }

    void dataSetChanged() {
        int r3 = this.mAdapter.getCount();
        this.mExpectedAdapterCount = r3;
        if (this.mItems.size() < ((this.mOffscreenPageLimit * 2) + 1)) goto L5;
    L7:
        boolean r4 = false;
    L8:
        int r5 = this.mCurItem;
        int r6 = 0;
        boolean r7 = false;
    L10:
        if (r6 >= this.mItems.size()) goto L30;
        ItemInfo r8 = this.mItems.get(r6);
        int r9 = this.mAdapter.getItemPosition(r8.object);
        if (r9 == (-1)) goto L29;
        if (r9 != (-2)) goto L23;
        this.mItems.remove(r6);
        r6 = r6 - 1;
        if (r7 == true) goto L19;
        this.mAdapter.startUpdate(this);
        r7 = true;
    L19:
        this.mAdapter.destroyItem(this, r8.position, r8.object);
        int r10 = this.mCurItem;
        if (r10 != r8.position) goto L22;
        r5 = Math.max(0, Math.min(r10, r3 - 1));
    L22:
        r4 = true;
        goto L29
    L23:
        int r11 = r8.position;
        if (r11 == r9) goto L29;
        if (r11 != this.mCurItem) goto L28;
        r5 = r9;
    L28:
        r8.position = r9;
    L29:
        r6 = r6 + 1;
        goto L10
    L30:
        if (r7 == false) goto L32;
        this.mAdapter.finishUpdate(this);
    L32:
        Collections.sort(this.mItems, COMPARATOR);
        if (r4 == false) goto L49;
        int r12 = getChildCount();
        int r13 = 0;
    L35:
        if (r13 >= r12) goto L40;
        LayoutParams r14 = (LayoutParams) getChildAt(r13).getLayoutParams();
        if (r14.isDecor == true) goto L39;
        r14.widthFactor = 0.0f;
    L39:
        r13 = r13 + 1;
        goto L35
    L40:
        setCurrentItemInternal(r5, false, true);
        requestLayout();
        return;
    L49:
        return;
    L5:
        if (this.mItems.size() >= r3) goto L7;
        r4 = true;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r3) {
        if (super.dispatchKeyEvent(r3) == false) goto L5;
        return true;
    L5:
        if (executeKeyEvent(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r7) {
        if (r7.getEventType() == 4096) goto L5;
        int r3 = getChildCount();
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L19;
        View r5 = getChildAt(r4);
        if (r5.getVisibility() != 0) goto L18;
        ItemInfo r6 = infoForChild(r5);
        if (r6 == null) goto L18;
        if (r6.position != this.mCurItem) goto L18;
        if (r5.dispatchPopulateAccessibilityEvent(r7) == false) goto L18;
        return true;
    L18:
        r4 = r4 + 1;
        goto L7
    L19:
        return false;
    L5:
        return super.dispatchPopulateAccessibilityEvent(r7);
    }

    float distanceInfluenceForSnapDuration(float r3) {
        return (float) Math.sin((r3 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.View
    public void draw(Canvas r8) {
        super.draw(r8);
        int r3 = getOverScrollMode();
        boolean r4 = false;
        if (r3 == 0) goto L13;
        if (r3 != 1) goto L11;
        PagerAdapter r5 = this.mAdapter;
        if (r5 == null) goto L11;
        if (r5.getCount() > 1) goto L13;
    L11:
        this.mLeftEdge.finish();
        this.mRightEdge.finish();
    L18:
        if (r4 == false) goto L21;
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L21:
        return;
    L13:
        if (this.mLeftEdge.isFinished() == true) goto L16;
        int r6 = r8.save();
        int r7 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r9 = getWidth();
        r8.rotate(270.0f);
        r8.translate((-r7) + getPaddingTop(), this.mFirstOffset * r9);
        this.mLeftEdge.setSize(r7, r9);
        r4 = this.mLeftEdge.draw(r8);
        r8.restoreToCount(r6);
    L16:
        if (this.mRightEdge.isFinished() == true) goto L18;
        int r10 = r8.save();
        int r11 = getWidth();
        int r12 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        r8.rotate(90.0f);
        r8.translate(-getPaddingTop(), (-(this.mLastOffset + 1.0f)) * r11);
        this.mRightEdge.setSize(r12, r11);
        r4 = r4 | this.mRightEdge.draw(r8);
        r8.restoreToCount(r10);
        goto L18
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r3 = this.mMarginDrawable;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isStateful() == false) goto L9;
        r3.setState(getDrawableState());
        return;
    }

    public void endFakeDrag() {
        if (this.mFakeDragging == false) goto L10;
        if (this.mAdapter == null) goto L7;
        VelocityTracker r3 = this.mVelocityTracker;
        r3.computeCurrentVelocity(1000, this.mMaximumVelocity);
        int r4 = (int) r3.getXVelocity(this.mActivePointerId);
        this.mPopulatePending = true;
        int r5 = getClientWidth();
        int r6 = getScrollX();
        ItemInfo r7 = infoForCurrentScrollPosition();
        setCurrentItemInternal(determineTargetPage(r7.position, ((r6 / r5) - r7.offset) / r7.widthFactor, r4, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, r4);
    L7:
        endDrag();
        this.mFakeDragging = false;
        return;
    L10:
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public boolean executeKeyEvent(@NonNull KeyEvent r4) {
        if (r4.getAction() != 0) goto L31;
        int r3 = r4.getKeyCode();
        if (r3 == 21) goto L26;
        if (r3 == 22) goto L20;
        if (r3 == 61) goto L12;
        return false;
    L12:
        if (r4.hasNoModifiers() == false) goto L16;
        return arrowScroll(2);
    L16:
        if (r4.hasModifiers(1) == true) goto L18;
        return false;
    L18:
        return arrowScroll(1);
    L20:
        if (r4.hasModifiers(2) == false) goto L24;
        return pageRight();
    L24:
        return arrowScroll(66);
    L26:
        if (r4.hasModifiers(2) == false) goto L30;
        return pageLeft();
    L30:
        return arrowScroll(17);
    L31:
        return false;
    }

    public void fakeDragBy(float r11) {
        if (this.mFakeDragging == false) goto L22;
        if (this.mAdapter != null) goto L7;
        return;
    L7:
        this.mLastMotionX += r11;
        float r3 = getScrollX() - r11;
        float r12 = getClientWidth();
        float r4 = this.mFirstOffset * r12;
        float r5 = this.mLastOffset * r12;
        ItemInfo r6 = this.mItems.get(0);
        ArrayList<ItemInfo> r7 = this.mItems;
        ItemInfo r8 = r7.get(r7.size() - 1);
        if (r6.position == 0) goto L11;
        r4 = r6.offset * r12;
    L11:
        if (r8.position == (this.mAdapter.getCount() - 1)) goto L14;
        r5 = r8.offset * r12;
    L14:
        if (r3 >= r4) goto L17;
        r3 = r4;
    L19:
        int r9 = (int) r3;
        this.mLastMotionX += r3 - r9;
        scrollTo(r9, getScrollY());
        pageScrolled(r9);
        MotionEvent r13 = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
        this.mVelocityTracker.addMovement(r13);
        r13.recycle();
        return;
    L17:
        if (r3 <= r5) goto L19;
        r3 = r5;
        goto L19
    L22:
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public PagerAdapter getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int r3, int r4) {
        if (this.mDrawingOrder != 2) goto L6;
        r4 = (r3 - 1) - r4;
    L6:
        return ((LayoutParams) this.mDrawingOrderedChildren.get(r4).getLayoutParams()).childIndex;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    ItemInfo infoForAnyChild(View r3) {
    L2:
        Object r4 = r3.getParent();
        if (r4 == this) goto L12;
        if (r4 == null) goto L9;
        if ((r4 instanceof View) == false) goto L16;
        r3 = (View) r4;
        goto L2
    L16:
        return null;
    L9:
        return null;
    L12:
        return infoForChild(r3);
    }

    ItemInfo infoForChild(View r5) {
        int r3 = 0;
    L4:
        if (r3 >= this.mItems.size()) goto L9;
        ItemInfo r4 = this.mItems.get(r3);
        if (this.mAdapter.isViewFromObject(r5, r4.object) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return null;
    }

    ItemInfo infoForPosition(int r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.mItems.size()) goto L9;
        ItemInfo r5 = this.mItems.get(r3);
        if (r5.position == r4) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return null;
    }

    void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context r3 = getContext();
        this.mScroller = new Scroller(r3, sInterpolator);
        ViewConfiguration r4 = ViewConfiguration.get(r3);
        float r5 = r3.getResources().getDisplayMetrics().density;
        this.mTouchSlop = r4.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * r5);
        this.mMaximumVelocity = r4.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(r3);
        this.mRightEdge = new EdgeEffect(r3);
        this.mFlingDistance = (int) (25.0f * r5);
        this.mCloseEnough = (int) (2.0f * r5);
        this.mDefaultGutterSize = (int) (r5 * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new MyAccessibilityDelegate(this));
        if (ViewCompat.getImportantForAccessibility(this) != 0) goto L5;
        ViewCompat.setImportantForAccessibility(this, 1);
    L5:
        ViewCompat.setOnApplyWindowInsetsListener(this, new AnonymousClass4(this));
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller r3 = this.mScroller;
        if (r3 != null) goto L5;
    L7:
        super.onDetachedFromWindow();
        return;
    L5:
        if (r3.isFinished() == true) goto L7;
        this.mScroller.abortAnimation();
        goto L7
    }

    @Override // android.view.View
    protected void onDraw(Canvas r18) {
        super.onDraw(r18);
        if (this.mPageMargin > 0) goto L5;
        return;
    L5:
        if (this.mMarginDrawable != null) goto L7;
        return;
    L7:
        if (this.mItems.size() > 0) goto L9;
        return;
    L9:
        if (this.mAdapter == null) goto L34;
        int r3 = getScrollX();
        int r4 = getWidth();
        float r5 = r4;
        float r6 = this.mPageMargin / r5;
        int r7 = 0;
        ItemInfo r8 = this.mItems.get(0);
        float r9 = r8.offset;
        int r10 = this.mItems.size();
        int r11 = r8.position;
        int r12 = this.mItems.get(r10 - 1).position;
    L11:
        if (r11 >= r12) goto L35;
    L12:
        int r13 = r8.position;
        if (r11 <= r13) goto L16;
        if (r7 >= r10) goto L16;
        r7 = r7 + 1;
        r8 = this.mItems.get(r7);
    L16:
        if (r11 != r13) goto L18;
        float r14 = r8.offset;
        float r15 = r8.widthFactor;
        float r16 = (r14 + r15) * r5;
        r9 = (r14 + r15) + r6;
    L20:
        if ((this.mPageMargin + r16) <= r3) goto L24;
        this.mMarginDrawable.setBounds(Math.round(r16), this.mTopPageBounds, Math.round(this.mPageMargin + r16), this.mBottomPageBounds);
        this.mMarginDrawable.draw(r18);
    L24:
        if (r16 > (r3 + r4)) goto L36;
        r11 = r11 + 1;
        r3 = r3;
        goto L11
    L36:
        return;
    L18:
        float r17 = this.mAdapter.getPageWidth(r11);
        r16 = (r9 + r17) * r5;
        r9 = r9 + (r17 + r6);
        goto L20
    L35:
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r14) {
        int r3 = r14.getAction() & 255;
        if (r3 != 3) goto L5;
    L60:
        resetTouch();
        return false;
    L5:
        if (r3 == 1) goto L60;
        if (r3 == 0) goto L15;
        if (this.mIsBeingDragged == false) goto L12;
        return true;
    L12:
        if (this.mIsUnableToDrag == false) goto L15;
        return false;
    L15:
        if (r3 == 0) goto L49;
        if (r3 != 2) goto L18;
        int r4 = this.mActivePointerId;
        if (r4 == (-1)) goto L56;
        int r5 = r14.findPointerIndex(r4);
        float r8 = r14.getX(r5);
        float r6 = r8 - this.mLastMotionX;
        float r9 = Math.abs(r6);
        float r10 = r14.getY(r5);
        float r11 = Math.abs(r10 - this.mInitialMotionY);
        if (r6 != 0.0f) goto L27;
    L32:
        int r7 = this.mTouchSlop;
        if (r9 <= r7) goto L42;
        if ((r9 * 0.5f) <= r11) goto L42;
        this.mIsBeingDragged = true;
        requestParentDisallowInterceptTouchEvent(true);
        setScrollState(1);
        float r12 = this.mInitialMotionX;
        float r13 = this.mTouchSlop;
        if (r6 <= 0.0f) goto L39;
        float r15 = r12 + r13;
    L40:
        this.mLastMotionX = r15;
        this.mLastMotionY = r10;
        setScrollingCacheEnabled(true);
    L45:
        if (this.mIsBeingDragged == false) goto L56;
        if (performDrag(r8) == false) goto L56;
        ViewCompat.postInvalidateOnAnimation(this);
        goto L56
    L39:
        r15 = r12 - r13;
    L42:
        if (r11 <= r7) goto L45;
        this.mIsUnableToDrag = true;
        goto L45
    L27:
        if (isGutterDrag(this.mLastMotionX, r6) == true) goto L32;
        if (canScroll(this, false, (int) r6, (int) r8, (int) r10) == false) goto L32;
        this.mLastMotionX = r8;
        this.mLastMotionY = r10;
        this.mIsUnableToDrag = true;
        return false;
    L56:
        if (this.mVelocityTracker != null) goto L58;
        this.mVelocityTracker = VelocityTracker.obtain();
    L58:
        this.mVelocityTracker.addMovement(r14);
        return this.mIsBeingDragged;
    L18:
        if (r3 != 6) goto L56;
        onSecondaryPointerUp(r14);
        goto L56
    L49:
        float r16 = r14.getX();
        this.mInitialMotionX = r16;
        this.mLastMotionX = r16;
        float r17 = r14.getY();
        this.mInitialMotionY = r17;
        this.mLastMotionY = r17;
        this.mActivePointerId = r14.getPointerId(0);
        this.mIsUnableToDrag = false;
        this.mIsScrollStarted = true;
        this.mScroller.computeScrollOffset();
        if (this.mScrollState == 2) goto L52;
    L54:
        completeScroll(false);
        this.mIsBeingDragged = false;
        goto L56
    L52:
        if (Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) goto L54;
        this.mScroller.abortAnimation();
        this.mPopulatePending = false;
        populate();
        this.mIsBeingDragged = true;
        requestParentDisallowInterceptTouchEvent(true);
        setScrollState(1);
        goto L56
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        int r3 = getChildCount();
        int r4 = r22 - r20;
        int r5 = r23 - r21;
        int r6 = getPaddingLeft();
        int r7 = getPaddingTop();
        int r8 = getPaddingRight();
        int r9 = getPaddingBottom();
        int r10 = getScrollX();
        int r11 = 0;
        int r12 = 0;
    L4:
        if (r11 >= r3) goto L33;
        View r13 = getChildAt(r11);
        if (r13.getVisibility() == 8) goto L32;
        LayoutParams r14 = (LayoutParams) r13.getLayoutParams();
        if (r14.isDecor == false) goto L32;
        int r15 = r14.gravity;
        int r16 = r15 & 7;
        int r17 = r15 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        if (r16 != 1) goto L12;
        int r18 = Math.max((r4 - r13.getMeasuredWidth()) / 2, r6);
    L17:
        int r110 = r18;
        int r111 = r6;
        r6 = r110;
    L21:
        if (r17 != 16) goto L23;
        int r112 = Math.max((r5 - r13.getMeasuredHeight()) / 2, r7);
    L28:
        int r113 = r112;
        int r114 = r7;
        r7 = r113;
    L31:
        int r24 = r6 + r10;
        r13.layout(r24, r7, r13.getMeasuredWidth() + r24, r7 + r13.getMeasuredHeight());
        r12 = r12 + 1;
        r7 = r114;
        r6 = r111;
        goto L32
    L23:
        if (r17 != 48) goto L25;
        r114 = r13.getMeasuredHeight() + r7;
        goto L31
    L25:
        if (r17 == 80) goto L27;
        r114 = r7;
        goto L31
    L27:
        r112 = (r5 - r9) - r13.getMeasuredHeight();
        r9 = r9 + r13.getMeasuredHeight();
        goto L28
    L12:
        if (r16 != 3) goto L14;
        r111 = r13.getMeasuredWidth() + r6;
        goto L21
    L14:
        if (r16 == 5) goto L16;
        r111 = r6;
        goto L21
    L16:
        r18 = (r4 - r8) - r13.getMeasuredWidth();
        r8 = r8 + r13.getMeasuredWidth();
    L32:
        r11 = r11 + 1;
        goto L4
    L33:
        int r25 = (r4 - r6) - r8;
        int r26 = 0;
    L34:
        if (r26 >= r3) goto L46;
        View r27 = getChildAt(r26);
        if (r27.getVisibility() == 8) goto L45;
        LayoutParams r28 = (LayoutParams) r27.getLayoutParams();
        if (r28.isDecor == true) goto L45;
        ItemInfo r115 = infoForChild(r27);
        if (r115 == null) goto L45;
        float r116 = r25;
        int r117 = ((int) (r115.offset * r116)) + r6;
        if (r28.needsMeasure == false) goto L44;
        r28.needsMeasure = false;
        r27.measure(View.MeasureSpec.makeMeasureSpec((int) (r116 * r28.widthFactor), 1073741824), View.MeasureSpec.makeMeasureSpec((r5 - r7) - r9, 1073741824));
    L44:
        r27.layout(r117, r7, r27.getMeasuredWidth() + r117, r27.getMeasuredHeight() + r7);
    L45:
        r26 = r26 + 1;
        goto L34
    L46:
        this.mTopPageBounds = r7;
        this.mBottomPageBounds = r5 - r9;
        this.mDecorChildCount = r12;
        if (this.mFirstLayout == false) goto L49;
        boolean r118 = false;
        scrollToItem(this.mCurItem, false, 0, false);
    L50:
        this.mFirstLayout = r118;
        return;
    L49:
        r118 = false;
        goto L50
    }

    @Override // android.view.View
    protected void onMeasure(int r14, int r15) {
        int r3 = 0;
        setMeasuredDimension(View.getDefaultSize(0, r14), View.getDefaultSize(0, r15));
        int r16 = getMeasuredWidth();
        this.mGutterSize = Math.min(r16 / 10, this.mDefaultGutterSize);
        int r17 = (r16 - getPaddingLeft()) - getPaddingRight();
        int r18 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r4 = getChildCount();
        int r5 = 0;
    L3:
        boolean r6 = true;
        int r7 = 1073741824;
        if (r5 >= r4) goto L48;
        View r8 = getChildAt(r5);
        if (r8.getVisibility() == 8) goto L47;
        LayoutParams r9 = (LayoutParams) r8.getLayoutParams();
        if (r9 == null) goto L47;
        if (r9.isDecor == false) goto L47;
        int r10 = r9.gravity;
        int r11 = r10 & 7;
        int r12 = r10 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        if (r12 != 48) goto L14;
    L17:
        boolean r13 = true;
    L19:
        if (r11 != 3) goto L21;
    L24:
        int r19 = Integer.MIN_VALUE;
        if (r13 == false) goto L27;
        int r20 = Integer.MIN_VALUE;
        r19 = 1073741824;
    L30:
        int r110 = ((ViewGroup.LayoutParams) r9).width;
        if (r110 == (-2)) goto L35;
        if (r110 == (-1)) goto L34;
    L33:
        r19 = 1073741824;
    L36:
        int r21 = ((ViewGroup.LayoutParams) r9).height;
        if (r21 == (-2)) goto L41;
        if (r21 != (-1)) goto L42;
        r21 = r18;
    L42:
        r8.measure(View.MeasureSpec.makeMeasureSpec(r110, r19), View.MeasureSpec.makeMeasureSpec(r21, r7));
        if (r13 == false) goto L45;
        r18 = r18 - r8.getMeasuredHeight();
        goto L47
    L45:
        if (r6 == false) goto L47;
        r17 = r17 - r8.getMeasuredWidth();
        goto L47
    L41:
        r21 = r18;
        r7 = r20;
        goto L42
    L34:
        r110 = r17;
        goto L33
    L35:
        r110 = r17;
        goto L36
    L27:
        if (r6 == false) goto L29;
        r20 = 1073741824;
        goto L30
    L29:
        r20 = Integer.MIN_VALUE;
        goto L30
    L21:
        if (r11 == 5) goto L24;
        r6 = false;
        goto L24
    L14:
        if (r12 == 80) goto L17;
        r13 = false;
    L47:
        r5 = r5 + 1;
        goto L3
    L48:
        this.mChildWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(r17, 1073741824);
        this.mChildHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(r18, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int r111 = getChildCount();
    L49:
        if (r3 >= r111) goto L58;
        View r22 = getChildAt(r3);
        if (r22.getVisibility() == 8) goto L57;
        LayoutParams r23 = (LayoutParams) r22.getLayoutParams();
        if (r23 != null) goto L55;
    L56:
        r22.measure(View.MeasureSpec.makeMeasureSpec((int) (r17 * r23.widthFactor), 1073741824), this.mChildHeightMeasureSpec);
        goto L57
    L55:
        if (r23.isDecor == false) goto L56;
    L57:
        r3 = r3 + 1;
        goto L49
    }

    @CallSuper
    protected void onPageScrolled(int r13, float r14, int r15) {
        int r3 = 0;
        if (this.mDecorChildCount <= 0) goto L25;
        int r4 = getScrollX();
        int r5 = getPaddingLeft();
        int r6 = getPaddingRight();
        int r7 = getWidth();
        int r8 = getChildCount();
        int r9 = 0;
    L5:
        if (r9 >= r8) goto L25;
        View r10 = getChildAt(r9);
        LayoutParams r11 = (LayoutParams) r10.getLayoutParams();
        if (r11.isDecor == false) goto L24;
        int r12 = r11.gravity & 7;
        if (r12 != 1) goto L12;
        int r16 = Math.max((r7 - r10.getMeasuredWidth()) / 2, r5);
    L17:
        int r17 = r16;
        int r18 = r5;
        r5 = r17;
    L20:
        int r19 = (r5 + r4) - r10.getLeft();
        if (r19 == 0) goto L23;
        r10.offsetLeftAndRight(r19);
    L23:
        r5 = r18;
        goto L24
    L12:
        if (r12 != 3) goto L14;
        r18 = r10.getWidth() + r5;
        goto L20
    L14:
        if (r12 == 5) goto L16;
        r18 = r5;
        goto L20
    L16:
        r16 = (r7 - r6) - r10.getMeasuredWidth();
        r6 = r6 + r10.getMeasuredWidth();
    L24:
        r9 = r9 + 1;
    L25:
        dispatchOnPageScrolled(r13, r14, r15);
        if (this.mPageTransformer == null) goto L34;
        int r110 = getScrollX();
        int r111 = getChildCount();
    L28:
        if (r3 >= r111) goto L34;
        View r112 = getChildAt(r3);
        if (((LayoutParams) r112.getLayoutParams()).isDecor == true) goto L33;
        this.mPageTransformer.transformPage(r112, (r112.getLeft() - r110) / getClientWidth());
    L33:
        r3 = r3 + 1;
    L34:
        this.mCalledSuper = true;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int r9, Rect r10) {
        int r3 = getChildCount();
        if ((r9 & 2) == 0) goto L5;
        int r4 = r3;
        int r5 = 0;
        int r6 = 1;
    L6:
        if (r5 == r4) goto L17;
        View r7 = getChildAt(r5);
        if (r7.getVisibility() != 0) goto L16;
        ItemInfo r8 = infoForChild(r7);
        if (r8 == null) goto L16;
        if (r8.position != this.mCurItem) goto L16;
        if (r7.requestFocus(r9, r10) == false) goto L16;
        return true;
    L16:
        r5 = r5 + r6;
        goto L6
    L17:
        return false;
    L5:
        r5 = r3 - 1;
        r4 = -1;
        r6 = -1;
        goto L6
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r4) {
        if ((r4 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r4);
        return;
    L6:
        SavedState r5 = (SavedState) r4;
        super.onRestoreInstanceState(r5.getSuperState());
        PagerAdapter r3 = this.mAdapter;
        if (r3 == null) goto L10;
        r3.restoreState(r5.adapterState, r5.loader);
        setCurrentItemInternal(r5.position, false, true);
        return;
    L10:
        this.mRestoredCurItem = r5.position;
        this.mRestoredAdapterState = r5.adapterState;
        this.mRestoredClassLoader = r5.loader;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        r3.position = this.mCurItem;
        PagerAdapter r4 = this.mAdapter;
        if (r4 == null) goto L5;
        r3.adapterState = r4.saveState();
    L5:
        return r3;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        if (r3 == r5) goto L6;
        int r7 = this.mPageMargin;
        recomputeScrollPosition(r3, r5, r7, r7);
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r8) {
        if (this.mFakeDragging == false) goto L5;
        return true;
    L5:
        boolean r3 = false;
        if (r8.getAction() == 0) goto L8;
    L10:
        PagerAdapter r4 = this.mAdapter;
        if (r4 != null) goto L13;
    L61:
        return false;
    L13:
        if (r4.getCount() == 0) goto L61;
        if (this.mVelocityTracker != null) goto L18;
        this.mVelocityTracker = VelocityTracker.obtain();
    L18:
        this.mVelocityTracker.addMovement(r8);
        int r5 = r8.getAction() & 255;
        if (r5 == 0) goto L57;
        if (r5 == 1) goto L55;
        if (r5 == 2) goto L36;
        if (r5 == 3) goto L33;
        if (r5 != 5) goto L28;
        int r6 = r8.getActionIndex();
        this.mLastMotionX = r8.getX(r6);
        this.mActivePointerId = r8.getPointerId(r6);
    L58:
        if (r3 == false) goto L60;
        ViewCompat.postInvalidateOnAnimation(this);
    L60:
        return true;
    L28:
        if (r5 != 6) goto L58;
        onSecondaryPointerUp(r8);
        this.mLastMotionX = r8.getX(r8.findPointerIndex(this.mActivePointerId));
        goto L58
    L33:
        if (this.mIsBeingDragged == false) goto L58;
        scrollToItem(this.mCurItem, true, 0, false);
        r3 = resetTouch();
        goto L58
    L36:
        if (this.mIsBeingDragged == true) goto L52;
        int r7 = r8.findPointerIndex(this.mActivePointerId);
        if (r7 != (-1)) goto L40;
        r3 = resetTouch();
        goto L58
    L40:
        float r9 = r8.getX(r7);
        float r10 = Math.abs(r9 - this.mLastMotionX);
        float r11 = r8.getY(r7);
        float r12 = Math.abs(r11 - this.mLastMotionY);
        if (r10 <= this.mTouchSlop) goto L52;
        if (r10 <= r12) goto L52;
        this.mIsBeingDragged = true;
        requestParentDisallowInterceptTouchEvent(true);
        float r13 = this.mInitialMotionX;
        if ((r9 - r13) <= 0.0f) goto L47;
        float r14 = r13 + this.mTouchSlop;
    L48:
        this.mLastMotionX = r14;
        this.mLastMotionY = r11;
        setScrollState(1);
        setScrollingCacheEnabled(true);
        ViewParent r15 = getParent();
        if (r15 == null) goto L52;
        r15.requestDisallowInterceptTouchEvent(true);
        goto L52
    L47:
        r14 = r13 - this.mTouchSlop;
    L52:
        if (this.mIsBeingDragged == false) goto L58;
        r3 = performDrag(r8.getX(r8.findPointerIndex(this.mActivePointerId)));
        goto L58
    L55:
        if (this.mIsBeingDragged == false) goto L58;
        VelocityTracker r16 = this.mVelocityTracker;
        r16.computeCurrentVelocity(1000, this.mMaximumVelocity);
        int r17 = (int) r16.getXVelocity(this.mActivePointerId);
        this.mPopulatePending = true;
        int r18 = getClientWidth();
        int r19 = getScrollX();
        ItemInfo r20 = infoForCurrentScrollPosition();
        float r21 = r18;
        setCurrentItemInternal(determineTargetPage(r20.position, ((r19 / r21) - r20.offset) / (r20.widthFactor + (this.mPageMargin / r21)), r17, (int) (r8.getX(r8.findPointerIndex(this.mActivePointerId)) - this.mInitialMotionX)), true, true, r17);
        r3 = resetTouch();
        goto L58
    L57:
        this.mScroller.abortAnimation();
        this.mPopulatePending = false;
        populate();
        float r22 = r8.getX();
        this.mInitialMotionX = r22;
        this.mLastMotionX = r22;
        float r23 = r8.getY();
        this.mInitialMotionY = r23;
        this.mLastMotionY = r23;
        this.mActivePointerId = r8.getPointerId(0);
        goto L58
    L8:
        if (r8.getEdgeFlags() == 0) goto L10;
        return false;
    }

    boolean pageLeft() {
        int r3 = this.mCurItem;
        if (r3 <= 0) goto L6;
        setCurrentItem(r3 - 1, true);
        return true;
    L6:
        return false;
    }

    boolean pageRight() {
        PagerAdapter r3 = this.mAdapter;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (this.mCurItem >= (r3.getCount() - 1)) goto L10;
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    L10:
        return false;
    }

    void populate() {
        populate(this.mCurItem);
    }

    public void removeOnAdapterChangeListener(@NonNull OnAdapterChangeListener r3) {
        List<OnAdapterChangeListener> r4 = this.mAdapterChangeListeners;
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    public void removeOnPageChangeListener(@NonNull OnPageChangeListener r3) {
        List<OnPageChangeListener> r4 = this.mOnPageChangeListeners;
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r3) {
        if (this.mInLayout == false) goto L6;
        removeViewInLayout(r3);
        return;
    L6:
        super.removeView(r3);
    }

    public void setAdapter(@Nullable PagerAdapter r8) {
        PagerAdapter r3 = this.mAdapter;
        int r4 = 0;
        if (r3 == null) goto L9;
        r3.setViewPagerObserver(null);
        this.mAdapter.startUpdate(this);
        int r5 = 0;
    L6:
        if (r5 >= this.mItems.size()) goto L8;
        ItemInfo r6 = this.mItems.get(r5);
        this.mAdapter.destroyItem(this, r6.position, r6.object);
        r5 = r5 + 1;
        goto L6
    L8:
        this.mAdapter.finishUpdate(this);
        this.mItems.clear();
        removeNonDecorViews();
        this.mCurItem = 0;
        scrollTo(0, 0);
    L9:
        PagerAdapter r7 = this.mAdapter;
        this.mAdapter = r8;
        this.mExpectedAdapterCount = 0;
        if (r8 != null) goto L12;
    L20:
        List<OnAdapterChangeListener> r9 = this.mAdapterChangeListeners;
        if (r9 != null) goto L23;
        return;
    L23:
        if (r9.isEmpty() == true) goto L30;
        int r10 = this.mAdapterChangeListeners.size();
    L25:
        if (r4 >= r10) goto L31;
        this.mAdapterChangeListeners.get(r4).onAdapterChanged(this, r7, r8);
        r4 = r4 + 1;
        goto L25
    L31:
        return;
    L30:
        return;
    L12:
        if (this.mObserver != null) goto L14;
        this.mObserver = new PagerObserver(this);
    L14:
        this.mAdapter.setViewPagerObserver(this.mObserver);
        this.mPopulatePending = false;
        boolean r11 = this.mFirstLayout;
        this.mFirstLayout = true;
        this.mExpectedAdapterCount = this.mAdapter.getCount();
        if (this.mRestoredCurItem < 0) goto L17;
        this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
        setCurrentItemInternal(this.mRestoredCurItem, false, true);
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        goto L20
    L17:
        if (r11 == true) goto L19;
        populate();
        goto L20
    L19:
        requestLayout();
        goto L20
    }

    public void setCurrentItem(int r3) {
        this.mPopulatePending = false;
        setCurrentItemInternal(r3, !this.mFirstLayout, false);
    }

    void setCurrentItemInternal(int r3, boolean r4, boolean r5) {
        setCurrentItemInternal(r3, r4, r5, 0);
    }

    OnPageChangeListener setInternalPageChangeListener(OnPageChangeListener r3) {
        OnPageChangeListener r4 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = r3;
        return r4;
    }

    public void setOffscreenPageLimit(int r4) {
        if (r4 >= 1) goto L6;
        Log.w(TAG, "Requested offscreen page limit " + r4 + " too small; defaulting to 1");
        r4 = 1;
    L6:
        if (r4 == this.mOffscreenPageLimit) goto L9;
        this.mOffscreenPageLimit = r4;
        populate();
        return;
    }

    @Deprecated
    public void setOnPageChangeListener(OnPageChangeListener r3) {
        this.mOnPageChangeListener = r3;
    }

    public void setPageMargin(int r3) {
        int r4 = this.mPageMargin;
        this.mPageMargin = r3;
        int r5 = getWidth();
        recomputeScrollPosition(r5, r5, r3, r4);
        requestLayout();
    }

    public void setPageMarginDrawable(@Nullable Drawable r3) {
        this.mMarginDrawable = r3;
        if (r3 == null) goto L5;
        refreshDrawableState();
    L5:
        if (r3 != null) goto L7;
        boolean r4 = true;
    L8:
        setWillNotDraw(r4);
        invalidate();
        return;
    L7:
        r4 = false;
        goto L8
    }

    public void setPageTransformer(boolean r3, @Nullable PageTransformer r4) {
        setPageTransformer(r3, r4, 2);
    }

    void setScrollState(int r3) {
        if (this.mScrollState != r3) goto L5;
        return;
    L5:
        this.mScrollState = r3;
        if (this.mPageTransformer == null) goto L11;
        if (r3 == 0) goto L9;
        boolean r4 = true;
    L10:
        enableLayers(r4);
        goto L11
    L9:
        r4 = false;
    L11:
        dispatchOnScrollStateChanged(r3);
    }

    void smoothScrollTo(int r3, int r4) {
        smoothScrollTo(r3, r4, 0);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable r3) {
        if (super.verifyDrawable(r3) == false) goto L5;
        return true;
    L5:
        if (r3 == this.mMarginDrawable) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    void populate(int r18) {
        int r3 = this.mCurItem;
        if (r3 == r18) goto L5;
        ItemInfo r4 = infoForPosition(r3);
        this.mCurItem = r18;
    L7:
        if (this.mAdapter != null) goto L11;
        sortChildDrawingOrder();
        return;
    L11:
        if (this.mPopulatePending == false) goto L15;
        sortChildDrawingOrder();
        return;
    L15:
        if (getWindowToken() == null) goto L182;
        this.mAdapter.startUpdate(this);
        int r5 = this.mOffscreenPageLimit;
        int r6 = Math.max(0, this.mCurItem - r5);
        int r7 = this.mAdapter.getCount();
        int r8 = Math.min(r7 - 1, this.mCurItem + r5);
        if (r7 != this.mExpectedAdapterCount) goto L139;
        int r9 = 0;
    L21:
        if (r9 >= this.mItems.size()) goto L27;
        ItemInfo r10 = this.mItems.get(r9);
        int r11 = r10.position;
        int r12 = this.mCurItem;
        if (r11 >= r12) goto L24;
        r9 = r9 + 1;
        goto L21
    L24:
        if (r11 != r12) goto L27;
    L28:
        if (r10 != null) goto L32;
        if (r7 <= 0) goto L32;
        r10 = addNewItem(this.mCurItem, r9);
    L32:
        if (r10 == null) goto L103;
        int r13 = r9 - 1;
        if (r13 < 0) goto L36;
        ItemInfo r14 = this.mItems.get(r13);
    L37:
        int r15 = getClientWidth();
        if (r15 > 0) goto L40;
        float r16 = 0.0f;
    L41:
        int r17 = this.mCurItem - 1;
        float r19 = 0.0f;
    L42:
        if (r17 < 0) goto L67;
        if (r19 < r16) goto L57;
        if (r17 >= r6) goto L57;
        if (r14 == null) goto L67;
        if (r17 != r14.position) goto L66;
        if (r14.scrolling == true) goto L66;
        this.mItems.remove(r13);
        this.mAdapter.destroyItem(this, r17, r14.object);
        r13 = r13 - 1;
        r9 = r9 - 1;
        if (r13 < 0) goto L55;
        ItemInfo r20 = this.mItems.get(r13);
    L56:
        r14 = r20;
    L55:
        r20 = null;
    L66:
        r17 = r17 - 1;
    L57:
        if (r14 != null) goto L59;
    L63:
        r19 = r19 + addNewItem(r17, r13 + 1).widthFactor;
        r9 = r9 + 1;
        if (r13 < 0) goto L55;
        r20 = this.mItems.get(r13);
        goto L56
    L59:
        if (r17 != r14.position) goto L63;
        r19 = r19 + r14.widthFactor;
        r13 = r13 - 1;
        if (r13 < 0) goto L55;
        r20 = this.mItems.get(r13);
    L67:
        float r21 = r10.widthFactor;
        int r22 = r9 + 1;
        if (r21 < 2.0f) goto L70;
    L102:
        calculatePageOffsets(r10, r9, r4);
        this.mAdapter.setPrimaryItem(this, this.mCurItem, r10.object);
        goto L103
    L70:
        if (r22 >= this.mItems.size()) goto L72;
        ItemInfo r23 = this.mItems.get(r22);
    L73:
        if (r15 > 0) goto L75;
        float r110 = 0.0f;
    L76:
        int r111 = this.mCurItem;
    L77:
        r111 = r111 + 1;
        if (r111 >= r7) goto L102;
        if (r21 < r110) goto L92;
        if (r111 <= r8) goto L92;
        if (r23 == null) goto L102;
        if (r111 != r23.position) goto L77;
        if (r23.scrolling == true) goto L77;
        this.mItems.remove(r22);
        this.mAdapter.destroyItem(this, r111, r23.object);
        if (r22 < this.mItems.size()) goto L90;
    L91:
        r23 = null;
        goto L77
    L90:
        r23 = this.mItems.get(r22);
    L92:
        if (r23 == null) goto L98;
        if (r111 != r23.position) goto L98;
        r21 = r21 + r23.widthFactor;
        r22 = r22 + 1;
        if (r22 >= this.mItems.size()) goto L91;
        r23 = this.mItems.get(r22);
    L98:
        ItemInfo r24 = addNewItem(r111, r22);
        r22 = r22 + 1;
        r21 = r21 + r24.widthFactor;
        if (r22 >= this.mItems.size()) goto L91;
        r23 = this.mItems.get(r22);
        goto L77
    L75:
        r110 = (getPaddingRight() / r15) + 2.0f;
        goto L76
    L72:
        r23 = null;
        goto L73
    L40:
        r16 = (2.0f - r10.widthFactor) + (getPaddingLeft() / r15);
        goto L41
    L36:
        r14 = null;
    L103:
        this.mAdapter.finishUpdate(this);
        int r25 = getChildCount();
        int r26 = 0;
    L104:
        if (r26 >= r25) goto L113;
        View r27 = getChildAt(r26);
        LayoutParams r28 = (LayoutParams) r27.getLayoutParams();
        r28.childIndex = r26;
        if (r28.isDecor == true) goto L112;
        if (r28.widthFactor != 0.0f) goto L112;
        ItemInfo r29 = infoForChild(r27);
        if (r29 == null) goto L112;
        r28.widthFactor = r29.widthFactor;
        r28.position = r29.position;
    L112:
        r26 = r26 + 1;
        goto L104
    L113:
        sortChildDrawingOrder();
        if (hasFocus() == false) goto L133;
        View r30 = findFocus();
        if (r30 == null) goto L118;
        ItemInfo r31 = infoForAnyChild(r30);
    L119:
        if (r31 != null) goto L121;
    L122:
        int r32 = 0;
    L124:
        if (r32 >= getChildCount()) goto L184;
        View r33 = getChildAt(r32);
        ItemInfo r34 = infoForChild(r33);
        if (r34 == null) goto L132;
        if (r34.position != this.mCurItem) goto L132;
        if (r33.requestFocus(2) == false) goto L132;
        return;
    L132:
        r32 = r32 + 1;
        goto L124
    L184:
        return;
    L121:
        if (r31.position != this.mCurItem) goto L122;
        return;
    L118:
        r31 = null;
        goto L119
    L133:
        return;
    L27:
        r10 = null;
        goto L28
    L139:
        String r35 = getResources().getResourceName(getId());     // Catch: Resources.NotFoundException -> L136
    L138:
        throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.mExpectedAdapterCount + ", found: " + r7 + " Pager id: " + r35 + " Pager class: " + getClass() + " Problematic adapter: " + this.mAdapter.getClass());
    L136:
        r35 = Integer.toHexString(getId());
        goto L138
    L182:
        return;
    L5:
        r4 = null;
        goto L7
    }

    void setCurrentItemInternal(int r5, boolean r6, boolean r7, int r8) {
        PagerAdapter r3 = this.mAdapter;
        boolean r4 = false;
        if (r3 != null) goto L5;
    L40:
        setScrollingCacheEnabled(false);
        return;
    L5:
        if (r3.getCount() <= 0) goto L40;
        if (r7 == true) goto L15;
        if (this.mCurItem != r5) goto L15;
        if (this.mItems.size() == 0) goto L15;
        setScrollingCacheEnabled(false);
        return;
    L15:
        if (r5 >= 0) goto L18;
        r5 = 0;
    L20:
        int r9 = this.mOffscreenPageLimit;
        int r10 = this.mCurItem;
        if (r5 <= (r10 + r9)) goto L23;
    L24:
        int r11 = 0;
    L26:
        if (r11 >= this.mItems.size()) goto L29;
        this.mItems.get(r11).scrolling = true;
        r11 = r11 + 1;
    L29:
        if (this.mCurItem == r5) goto L32;
        r4 = true;
    L32:
        if (this.mFirstLayout == false) goto L38;
        this.mCurItem = r5;
        if (r4 == false) goto L36;
        dispatchOnPageSelected(r5);
    L36:
        requestLayout();
        return;
    L38:
        populate(r5);
        scrollToItem(r5, r6, r8, r4);
        return;
    L23:
        if (r5 >= (r10 - r9)) goto L29;
    L18:
        if (r5 < this.mAdapter.getCount()) goto L20;
        r5 = this.mAdapter.getCount() - 1;
        goto L20
    }

    public void setPageTransformer(boolean r5, @Nullable PageTransformer r6, int r7) {
        int r3 = 1;
        if (r6 == null) goto L5;
        boolean r4 = true;
    L7:
        if (this.mPageTransformer == null) goto L9;
        boolean r8 = true;
    L10:
        if (r4 == r8) goto L12;
        boolean r9 = true;
    L13:
        this.mPageTransformer = r6;
        setChildrenDrawingOrderEnabled(r4);
        if (r4 == false) goto L18;
        if (r5 == false) goto L17;
        r3 = 2;
    L17:
        this.mDrawingOrder = r3;
        this.mPageTransformerLayerType = r7;
    L19:
        if (r9 == false) goto L22;
        populate();
        return;
    L22:
        return;
    L18:
        this.mDrawingOrder = 0;
        goto L19
    L12:
        r9 = false;
        goto L13
    L9:
        r8 = false;
        goto L10
    L5:
        r4 = false;
        goto L7
    }

    void smoothScrollTo(int r9, int r10, int r11) {
        if (getChildCount() != 0) goto L6;
        setScrollingCacheEnabled(false);
        return;
    L6:
        Scroller r3 = this.mScroller;
        if (r3 != null) goto L9;
    L16:
        int r4 = getScrollX();
    L15:
        int r5 = r4;
        int r6 = getScrollY();
        int r7 = r9 - r5;
        int r8 = r10 - r6;
        if (r7 != 0) goto L22;
        if (r8 != 0) goto L22;
        completeScroll(false);
        populate();
        setScrollState(0);
        return;
    L22:
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int r12 = getClientWidth();
        int r13 = r12 / 2;
        float r14 = r12;
        float r15 = r13;
        float r16 = r15 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(r7) * 1.0f) / r14)) * r15);
        int r17 = Math.abs(r11);
        if (r17 <= 0) goto L25;
        int r18 = Math.round(Math.abs(r16 / r17) * 1000.0f) * 4;
    L26:
        int r19 = Math.min(r18, 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(r5, r6, r7, r8, r19);
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L25:
        r18 = (int) (((Math.abs(r7) / ((r14 * this.mAdapter.getPageWidth(this.mCurItem)) + this.mPageMargin)) + 1.0f) * 100.0f);
        goto L26
    L9:
        if (r3.isFinished() == true) goto L16;
        if (this.mIsScrollStarted == false) goto L13;
        r4 = this.mScroller.getCurrX();
    L14:
        this.mScroller.abortAnimation();
        setScrollingCacheEnabled(false);
        goto L15
    L13:
        r4 = this.mScroller.getStartX();
        goto L14
    }

    public void setCurrentItem(int r3, boolean r4) {
        this.mPopulatePending = false;
        setCurrentItemInternal(r3, r4, false);
    }

    public void setPageMarginDrawable(@DrawableRes int r3) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), r3));
    }

    public ViewPager(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new AnonymousClass3(this);
        this.mScrollState = 0;
        initViewPager();
    }
}
