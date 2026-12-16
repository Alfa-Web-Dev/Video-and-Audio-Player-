package androidx.core.view;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollingParent2 extends NestedScrollingParent {
    void onNestedPreScroll(@NonNull View r3, int r4, int r5, @NonNull int[] r6, int r7);

    void onNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7, int r8);

    void onNestedScrollAccepted(@NonNull View r3, @NonNull View r4, int r5, int r6);

    boolean onStartNestedScroll(@NonNull View r3, @NonNull View r4, int r5, int r6);

    void onStopNestedScroll(@NonNull View r3, int r4);
}
