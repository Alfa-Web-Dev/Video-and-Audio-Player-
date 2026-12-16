package androidx.core.view;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollingChild {
    boolean dispatchNestedFling(float r3, float r4, boolean r5);

    boolean dispatchNestedPreFling(float r3, float r4);

    boolean dispatchNestedPreScroll(int r3, int r4, @Nullable int[] r5, @Nullable int[] r6);

    boolean dispatchNestedScroll(int r3, int r4, int r5, int r6, @Nullable int[] r7);

    boolean hasNestedScrollingParent();

    boolean isNestedScrollingEnabled();

    void setNestedScrollingEnabled(boolean r3);

    boolean startNestedScroll(int r3);

    void stopNestedScroll();
}
