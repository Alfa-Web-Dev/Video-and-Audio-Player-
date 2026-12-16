package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class ForwardingListener implements View.OnTouchListener, View.OnAttachStateChangeListener {
    private int mActivePointerId;
    private Runnable mDisallowIntercept;
    private boolean mForwarding;
    private final int mLongPressTimeout;
    private final float mScaledTouchSlop;
    final View mSrc;
    private final int mTapTimeout;
    private final int[] mTmpLocation;
    private Runnable mTriggerLongPress;

    private class DisallowIntercept implements Runnable {
        final /* synthetic */ ForwardingListener this$0;

        DisallowIntercept(ForwardingListener r3) {
            this.this$0 = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent r3 = this.this$0.mSrc.getParent();
            if (r3 == null) goto L6;
            r3.requestDisallowInterceptTouchEvent(true);
            return;
        }
    }

    private class TriggerLongPress implements Runnable {
        final /* synthetic */ ForwardingListener this$0;

        TriggerLongPress(ForwardingListener r3) {
            this.this$0 = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.onLongPress();
        }
    }

    public ForwardingListener(View r3) {
        this.mTmpLocation = new int[2];
        this.mSrc = r3;
        r3.setLongClickable(true);
        r3.addOnAttachStateChangeListener(this);
        this.mScaledTouchSlop = ViewConfiguration.get(r3.getContext()).getScaledTouchSlop();
        int r4 = ViewConfiguration.getTapTimeout();
        this.mTapTimeout = r4;
        this.mLongPressTimeout = (r4 + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void clearCallbacks() {
        Runnable r3 = this.mTriggerLongPress;
        if (r3 == null) goto L5;
        this.mSrc.removeCallbacks(r3);
    L5:
        Runnable r4 = this.mDisallowIntercept;
        if (r4 == null) goto L9;
        this.mSrc.removeCallbacks(r4);
        return;
    }

    private boolean onTouchForwarded(MotionEvent r5) {
        View r3 = this.mSrc;
        ShowableListMenu r4 = getPopup();
        if (r4 != null) goto L5;
    L21:
        return false;
    L5:
        if (r4.isShowing() == false) goto L21;
        DropDownListView r6 = (DropDownListView) r4.getListView();
        if (r6 == null) goto L21;
        if (r6.isShown() == false) goto L21;
        MotionEvent r7 = MotionEvent.obtainNoHistory(r5);
        toGlobalMotionEvent(r3, r7);
        toLocalMotionEvent(r6, r7);
        boolean r8 = r6.onForwardedEvent(r7, this.mActivePointerId);
        r7.recycle();
        int r9 = r5.getActionMasked();
        if (r9 != 1) goto L15;
    L17:
        boolean r10 = false;
    L18:
        if (r8 == false) goto L21;
        if (r10 == false) goto L21;
        return true;
    L15:
        if (r9 == 3) goto L17;
        r10 = true;
        goto L18
    }

    private boolean onTouchObserved(MotionEvent r6) {
        View r3 = this.mSrc;
        if (r3.isEnabled() == true) goto L5;
        return false;
    L5:
        int r4 = r6.getActionMasked();
        if (r4 != 0) goto L8;
        this.mActivePointerId = r6.getPointerId(0);
        if (this.mDisallowIntercept != null) goto L24;
        this.mDisallowIntercept = new DisallowIntercept(this);
    L24:
        r3.postDelayed(this.mDisallowIntercept, this.mTapTimeout);
        if (this.mTriggerLongPress != null) goto L27;
        this.mTriggerLongPress = new TriggerLongPress(this);
    L27:
        r3.postDelayed(this.mTriggerLongPress, this.mLongPressTimeout);
    L28:
        return false;
    L8:
        if (r4 != 1) goto L10;
    L20:
        clearCallbacks();
        goto L28
    L10:
        if (r4 != 2) goto L12;
        int r5 = r6.findPointerIndex(this.mActivePointerId);
        if (r5 < 0) goto L28;
        if (pointInView(r3, r6.getX(r5), r6.getY(r5), this.mScaledTouchSlop) == true) goto L28;
        clearCallbacks();
        r3.getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    L12:
        if (r4 == 3) goto L20;
        goto L20
    }

    private static boolean pointInView(View r3, float r4, float r5, float r6) {
        float r7 = -r6;
        if (r4 >= r7) goto L5;
        return false;
    L5:
        if (r5 >= r7) goto L7;
        return false;
    L7:
        if (r4 < ((r3.getRight() - r3.getLeft()) + r6)) goto L9;
        return false;
    L9:
        if (r5 >= ((r3.getBottom() - r3.getTop()) + r6)) goto L16;
        return true;
    L16:
        return false;
    }

    private boolean toGlobalMotionEvent(View r3, MotionEvent r4) {
        int[] r5 = this.mTmpLocation;
        r3.getLocationOnScreen(r5);
        r4.offsetLocation(r5[0], r5[1]);
        return true;
    }

    private boolean toLocalMotionEvent(View r3, MotionEvent r4) {
        int[] r5 = this.mTmpLocation;
        r3.getLocationOnScreen(r5);
        r4.offsetLocation(-r5[0], -r5[1]);
        return true;
    }

    public abstract ShowableListMenu getPopup();

    protected boolean onForwardingStarted() {
        ShowableListMenu r3 = getPopup();
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.isShowing() == true) goto L10;
        r3.show();
        return true;
    L10:
        return true;
    }

    protected boolean onForwardingStopped() {
        ShowableListMenu r3 = getPopup();
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.isShowing() == false) goto L10;
        r3.dismiss();
        return true;
    L10:
        return true;
    }

    void onLongPress() {
        clearCallbacks();
        View r3 = this.mSrc;
        if (r3.isEnabled() == true) goto L5;
        return;
    L5:
        if (r3.isLongClickable() == false) goto L8;
        return;
    L8:
        if (onForwardingStarted() == false) goto L14;
        r3.getParent().requestDisallowInterceptTouchEvent(true);
        long r4 = SystemClock.uptimeMillis();
        MotionEvent r5 = MotionEvent.obtain(r4, r4, 3, 0.0f, 0.0f, 0);
        r3.onTouchEvent(r5);
        r5.recycle();
        this.mForwarding = true;
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r11, MotionEvent r12) {
        boolean r13 = this.mForwarding;
        if (r13 == false) goto L12;
        if (onTouchForwarded(r12) == false) goto L7;
    L10:
        boolean r14 = true;
    L19:
        this.mForwarding = r14;
        if (r14 == true) goto L24;
        if (r13 == true) goto L24;
        return false;
    L24:
        return true;
    L7:
        if (onForwardingStopped() == false) goto L10;
        r14 = false;
        goto L19
    L12:
        if (onTouchObserved(r12) == true) goto L14;
    L16:
        r14 = false;
    L17:
        if (r14 == false) goto L19;
        long r3 = SystemClock.uptimeMillis();
        MotionEvent r4 = MotionEvent.obtain(r3, r3, 3, 0.0f, 0.0f, 0);
        this.mSrc.onTouchEvent(r4);
        r4.recycle();
        goto L19
    L14:
        if (onForwardingStarted() == false) goto L16;
        r14 = true;
        goto L17
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View r3) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View r3) {
        this.mForwarding = false;
        this.mActivePointerId = -1;
        Runnable r4 = this.mDisallowIntercept;
        if (r4 == null) goto L6;
        this.mSrc.removeCallbacks(r4);
        return;
    }
}
