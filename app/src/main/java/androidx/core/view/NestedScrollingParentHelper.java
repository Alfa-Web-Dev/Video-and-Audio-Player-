package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollingParentHelper {
    private int mNestedScrollAxesNonTouch;
    private int mNestedScrollAxesTouch;

    public NestedScrollingParentHelper(@NonNull ViewGroup r3) {
    }

    public int getNestedScrollAxes() {
        return this.mNestedScrollAxesTouch | this.mNestedScrollAxesNonTouch;
    }

    public void onNestedScrollAccepted(@NonNull View r3, @NonNull View r4, int r5) {
        onNestedScrollAccepted(r3, r4, r5, 0);
    }

    public void onStopNestedScroll(@NonNull View r3) {
        onStopNestedScroll(r3, 0);
    }

    public void onNestedScrollAccepted(@NonNull View r3, @NonNull View r4, int r5, int r6) {
        if (r6 != 1) goto L6;
        this.mNestedScrollAxesNonTouch = r5;
        return;
    L6:
        this.mNestedScrollAxesTouch = r5;
    }

    public void onStopNestedScroll(@NonNull View r3, int r4) {
        if (r4 != 1) goto L6;
        this.mNestedScrollAxesNonTouch = 0;
        return;
    L6:
        this.mNestedScrollAxesTouch = 0;
    }
}
