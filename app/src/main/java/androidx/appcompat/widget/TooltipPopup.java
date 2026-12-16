package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class TooltipPopup {
    private static final String TAG = "TooltipPopup";
    private final View mContentView;
    private final Context mContext;
    private final WindowManager.LayoutParams mLayoutParams;
    private final TextView mMessageView;
    private final int[] mTmpAnchorPos;
    private final int[] mTmpAppPos;
    private final Rect mTmpDisplayFrame;

    TooltipPopup(@NonNull Context r5) {
        WindowManager.LayoutParams r3 = new WindowManager.LayoutParams();
        this.mLayoutParams = r3;
        this.mTmpDisplayFrame = new Rect();
        this.mTmpAnchorPos = new int[2];
        this.mTmpAppPos = new int[2];
        this.mContext = r5;
        View r4 = LayoutInflater.from(r5).inflate(R.layout.abc_tooltip, null);
        this.mContentView = r4;
        this.mMessageView = (TextView) r4.findViewById(R.id.message);
        r3.setTitle(getClass().getSimpleName());
        r3.packageName = r5.getPackageName();
        r3.type = 1002;
        r3.width = -2;
        r3.height = -2;
        r3.format = -3;
        r3.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        r3.flags = 24;
    }

    private void computePosition(View r9, int r10, int r11, boolean r12, WindowManager.LayoutParams r13) {
        r13.token = r9.getApplicationWindowToken();
        int r3 = this.mContext.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
        if (r9.getWidth() >= r3) goto L7;
        r10 = r9.getWidth() / 2;
    L7:
        if (r9.getHeight() < r3) goto L9;
        int r4 = this.mContext.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
        int r5 = r11 + r4;
        int r14 = r11 - r4;
    L10:
        r13.gravity = 49;
        Resources r6 = this.mContext.getResources();
        if (r12 == false) goto L13;
        int r7 = R.dimen.tooltip_y_offset_touch;
    L14:
        int r8 = r6.getDimensionPixelOffset(r7);
        View r15 = getAppRootView(r9);
        if (r15 != null) goto L18;
        Log.e(TAG, "Cannot find app view");
        return;
    L18:
        r15.getWindowVisibleDisplayFrame(this.mTmpDisplayFrame);
        Rect r16 = this.mTmpDisplayFrame;
        if (r16.left < 0) goto L21;
    L27:
        r15.getLocationOnScreen(this.mTmpAppPos);
        r9.getLocationOnScreen(this.mTmpAnchorPos);
        int[] r17 = this.mTmpAnchorPos;
        int r18 = r17[0];
        int[] r19 = this.mTmpAppPos;
        int r20 = r18 - r19[0];
        r17[0] = r20;
        r17[1] = r17[1] - r19[1];
        r13.x = (r20 + r10) - (r15.getWidth() / 2);
        int r21 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mContentView.measure(r21, r21);
        int r22 = this.mContentView.getMeasuredHeight();
        int r110 = this.mTmpAnchorPos[1];
        int r111 = ((r14 + r110) - r8) - r22;
        int r112 = (r110 + r5) + r8;
        if (r12 == false) goto L35;
        if (r111 < 0) goto L32;
        r13.y = r111;
        return;
    L32:
        r13.y = r112;
        return;
    L35:
        if ((r22 + r112) > this.mTmpDisplayFrame.height()) goto L38;
        r13.y = r112;
        return;
    L38:
        r13.y = r111;
        return;
    L21:
        if (r16.top >= 0) goto L27;
        Resources r23 = this.mContext.getResources();
        int r24 = r23.getIdentifier("status_bar_height", "dimen", "android");
        if (r24 == 0) goto L25;
        int r25 = r23.getDimensionPixelSize(r24);
    L26:
        DisplayMetrics r26 = r23.getDisplayMetrics();
        this.mTmpDisplayFrame.set(0, r25, r26.widthPixels, r26.heightPixels);
        goto L27
    L25:
        r25 = 0;
        goto L26
    L13:
        r7 = R.dimen.tooltip_y_offset_non_touch;
        goto L14
    L9:
        r5 = r9.getHeight();
        r14 = 0;
        goto L10
    }

    private static View getAppRootView(View r3) {
        View r4 = r3.getRootView();
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if ((r5 instanceof WindowManager.LayoutParams) == true) goto L5;
    L7:
        Context r6 = r3.getContext();
    L9:
        if ((r6 instanceof ContextWrapper) == false) goto L15;
        if ((r6 instanceof Activity) == true) goto L13;
        r6 = ((ContextWrapper) r6).getBaseContext();
        goto L9
    L13:
        return ((Activity) r6).getWindow().getDecorView();
    L15:
        return r4;
    L5:
        if (((WindowManager.LayoutParams) r5).type != 2) goto L7;
        goto L7
    }

    void hide() {
        if (isShowing() == true) goto L5;
        return;
    L5:
        ((WindowManager) this.mContext.getSystemService("window")).removeView(this.mContentView);
    }

    boolean isShowing() {
        if (this.mContentView.getParent() == null) goto L6;
        return true;
    L6:
        return false;
    }

    void show(View r8, int r9, int r10, boolean r11, CharSequence r12) {
        if (isShowing() == false) goto L5;
        hide();
    L5:
        this.mMessageView.setText(r12);
        computePosition(r8, r9, r10, r11, this.mLayoutParams);
        ((WindowManager) this.mContext.getSystemService("window")).addView(this.mContentView, this.mLayoutParams);
    }
}
