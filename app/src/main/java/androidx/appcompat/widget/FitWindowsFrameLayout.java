package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class FitWindowsFrameLayout extends FrameLayout implements FitWindowsViewGroup {
    private FitWindowsViewGroup.OnFitSystemWindowsListener mListener;

    public FitWindowsFrameLayout(@NonNull Context r3) {
        super(r3);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect r3) {
        FitWindowsViewGroup.OnFitSystemWindowsListener r4 = this.mListener;
        if (r4 == null) goto L6;
        r4.onFitSystemWindows(r3);
    L6:
        return super.fitSystemWindows(r3);
    }

    @Override // androidx.appcompat.widget.FitWindowsViewGroup
    public void setOnFitSystemWindowsListener(FitWindowsViewGroup.OnFitSystemWindowsListener r3) {
        this.mListener = r3;
    }

    public FitWindowsFrameLayout(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }
}
