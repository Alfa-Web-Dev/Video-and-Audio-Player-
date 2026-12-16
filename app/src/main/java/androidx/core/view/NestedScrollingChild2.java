package androidx.core.view;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollingChild2 extends NestedScrollingChild {
    boolean dispatchNestedPreScroll(int r3, int r4, @Nullable int[] r5, @Nullable int[] r6, int r7);

    boolean dispatchNestedScroll(int r3, int r4, int r5, int r6, @Nullable int[] r7, int r8);

    boolean hasNestedScrollingParent(int r3);

    boolean startNestedScroll(int r3, int r4);

    void stopNestedScroll(int r3);
}
