package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class TooltipCompatHandler implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static final long HOVER_HIDE_TIMEOUT_MS = 15000;
    private static final long HOVER_HIDE_TIMEOUT_SHORT_MS = 3000;
    private static final long LONG_CLICK_HIDE_TIMEOUT_MS = 2500;
    private static final String TAG = "TooltipCompatHandler";
    private static TooltipCompatHandler sActiveHandler;
    private static TooltipCompatHandler sPendingHandler;
    private final View mAnchor;
    private int mAnchorX;
    private int mAnchorY;
    private boolean mForceNextChangeSignificant;
    private boolean mFromTouch;
    private final Runnable mHideRunnable;
    private final int mHoverSlop;
    private TooltipPopup mPopup;
    private final Runnable mShowRunnable;
    private final CharSequence mTooltipText;

    private TooltipCompatHandler(View r3, CharSequence r4) {
        this.mShowRunnable = new w(this);
        this.mHideRunnable = new x(this);
        this.mAnchor = r3;
        this.mTooltipText = r4;
        this.mHoverSlop = ViewConfigurationCompat.getScaledHoverSlop(ViewConfiguration.get(r3.getContext()));
        forceNextChangeSignificant();
        r3.setOnLongClickListener(this);
        r3.setOnHoverListener(this);
    }

    public static /* synthetic */ void a(TooltipCompatHandler r3) {
        r3.show(false);
    }

    private void cancelPendingShow() {
        this.mAnchor.removeCallbacks(this.mShowRunnable);
    }

    private void forceNextChangeSignificant() {
        this.mForceNextChangeSignificant = true;
    }

    private void scheduleShow() {
        this.mAnchor.postDelayed(this.mShowRunnable, ViewConfiguration.getLongPressTimeout());
    }

    private static void setPendingHandler(TooltipCompatHandler r3) {
        TooltipCompatHandler r4 = sPendingHandler;
        if (r4 == null) goto L5;
        r4.cancelPendingShow();
    L5:
        sPendingHandler = r3;
        if (r3 == null) goto L9;
        r3.scheduleShow();
        return;
    }

    public static void setTooltipText(View r3, CharSequence r4) {
        TooltipCompatHandler r5 = sPendingHandler;
        if (r5 == null) goto L8;
        if (r5.mAnchor != r3) goto L8;
        setPendingHandler(null);
    L8:
        if (TextUtils.isEmpty(r4) == false) goto L16;
        TooltipCompatHandler r6 = sActiveHandler;
        if (r6 != null) goto L12;
    L14:
        r3.setOnLongClickListener(null);
        r3.setLongClickable(false);
        r3.setOnHoverListener(null);
        return;
    L12:
        if (r6.mAnchor != r3) goto L14;
        r6.hide();
        goto L14
    L16:
        new TooltipCompatHandler(r3, r4);
    }

    private boolean updateAnchorPos(MotionEvent r5) {
        int r3 = (int) r5.getX();
        int r6 = (int) r5.getY();
        if (this.mForceNextChangeSignificant == false) goto L5;
    L10:
        this.mAnchorX = r3;
        this.mAnchorY = r6;
        this.mForceNextChangeSignificant = false;
        return true;
    L5:
        if (Math.abs(r3 - this.mAnchorX) > this.mHoverSlop) goto L10;
        if (Math.abs(r6 - this.mAnchorY) > this.mHoverSlop) goto L10;
        return false;
    }

    void hide() {
        if (sActiveHandler != this) goto L9;
        sActiveHandler = null;
        TooltipPopup r3 = this.mPopup;
        if (r3 == null) goto L7;
        r3.hide();
        this.mPopup = null;
        forceNextChangeSignificant();
        this.mAnchor.removeOnAttachStateChangeListener(this);
        goto L9
    L7:
        Log.e(TAG, "sActiveHandler.mPopup == null");
    L9:
        if (sPendingHandler != this) goto L11;
        setPendingHandler(null);
    L11:
        this.mAnchor.removeCallbacks(this.mHideRunnable);
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View r3, MotionEvent r4) {
        if (this.mPopup != null) goto L5;
    L7:
        AccessibilityManager r5 = (AccessibilityManager) this.mAnchor.getContext().getSystemService("accessibility");
        if (r5.isEnabled() == true) goto L10;
    L12:
        int r6 = r4.getAction();
        if (r6 == 7) goto L19;
        if (r6 != 10) goto L25;
        forceNextChangeSignificant();
        hide();
    L25:
        return false;
    L19:
        if (this.mAnchor.isEnabled() == false) goto L25;
        if (this.mPopup != null) goto L25;
        if (updateAnchorPos(r4) == false) goto L25;
        setPendingHandler(this);
        goto L25
    L10:
        if (r5.isTouchExplorationEnabled() == false) goto L12;
        return false;
    L5:
        if (this.mFromTouch == false) goto L7;
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View r3) {
        this.mAnchorX = r3.getWidth() / 2;
        this.mAnchorY = r3.getHeight() / 2;
        show(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View r3) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View r3) {
        hide();
    }

    void show(boolean r8) {
        if (this.mAnchor.isAttachedToWindow() == true) goto L5;
        return;
    L5:
        setPendingHandler(null);
        TooltipCompatHandler r3 = sActiveHandler;
        if (r3 == null) goto L8;
        r3.hide();
    L8:
        sActiveHandler = this;
        this.mFromTouch = r8;
        TooltipPopup r4 = new TooltipPopup(this.mAnchor.getContext());
        this.mPopup = r4;
        r4.show(this.mAnchor, this.mAnchorX, this.mAnchorY, this.mFromTouch, this.mTooltipText);
        this.mAnchor.addOnAttachStateChangeListener(this);
        if (this.mFromTouch == false) goto L12;
        long r5 = LONG_CLICK_HIDE_TIMEOUT_MS;
    L16:
        this.mAnchor.removeCallbacks(this.mHideRunnable);
        this.mAnchor.postDelayed(this.mHideRunnable, r5);
        return;
    L12:
        if ((ViewCompat.getWindowSystemUiVisibility(this.mAnchor) & 1) != 1) goto L15;
        long r6 = ViewConfiguration.getLongPressTimeout();
        long r7 = 3000;
    L14:
        r5 = r7 - r6;
        goto L16
    L15:
        r6 = ViewConfiguration.getLongPressTimeout();
        r7 = 15000;
        goto L14
    }
}
