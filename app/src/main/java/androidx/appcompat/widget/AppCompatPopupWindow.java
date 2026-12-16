package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.core.widget.PopupWindowCompat;

/* JADX INFO: loaded from: classes.dex */
class AppCompatPopupWindow extends PopupWindow {
    private static final boolean COMPAT_OVERLAP_ANCHOR = false;
    private boolean mOverlapAnchor;

    static {
        COMPAT_OVERLAP_ANCHOR = false;
    }

    public AppCompatPopupWindow(@NonNull Context r3, @Nullable AttributeSet r4, @AttrRes int r5) {
        super(r3, r4, r5);
        init(r3, r4, r5, 0);
    }

    private void init(Context r3, AttributeSet r4, int r5, int r6) {
        TintTypedArray r7 = TintTypedArray.obtainStyledAttributes(r3, r4, R.styleable.PopupWindow, r5, r6);
        if (r7.hasValue(R.styleable.PopupWindow_overlapAnchor) == false) goto L5;
        setSupportOverlapAnchor(r7.getBoolean(R.styleable.PopupWindow_overlapAnchor, false));
    L5:
        setBackgroundDrawable(r7.getDrawable(R.styleable.PopupWindow_android_popupBackground));
        r7.recycle();
    }

    private void setSupportOverlapAnchor(boolean r3) {
        if (COMPAT_OVERLAP_ANCHOR == false) goto L6;
        this.mOverlapAnchor = r3;
        return;
    L6:
        PopupWindowCompat.setOverlapAnchor(this, r3);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View r3, int r4, int r5) {
        if (COMPAT_OVERLAP_ANCHOR == true) goto L5;
    L7:
        super.showAsDropDown(r3, r4, r5);
        return;
    L5:
        if (this.mOverlapAnchor == false) goto L7;
        r5 = r5 - r3.getHeight();
        goto L7
    }

    @Override // android.widget.PopupWindow
    public void update(View r7, int r8, int r9, int r10, int r11) {
        if (COMPAT_OVERLAP_ANCHOR == true) goto L5;
    L7:
        super.update(r7, r8, r9, r10, r11);
        return;
    L5:
        if (this.mOverlapAnchor == false) goto L7;
        r9 = r9 - r7.getHeight();
        goto L7
    }

    public AppCompatPopupWindow(@NonNull Context r3, @Nullable AttributeSet r4, @AttrRes int r5, @StyleRes int r6) {
        super(r3, r4, r5, r6);
        init(r3, r4, r5, r6);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View r3, int r4, int r5, int r6) {
        if (COMPAT_OVERLAP_ANCHOR == true) goto L5;
    L7:
        super.showAsDropDown(r3, r4, r5, r6);
        return;
    L5:
        if (this.mOverlapAnchor == false) goto L7;
        r5 = r5 - r3.getHeight();
        goto L7
    }
}
