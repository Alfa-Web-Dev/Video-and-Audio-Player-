package androidx.core.view;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollingParent {
    int getNestedScrollAxes();

    boolean onNestedFling(@NonNull View r3, float r4, float r5, boolean r6);

    boolean onNestedPreFling(@NonNull View r3, float r4, float r5);

    void onNestedPreScroll(@NonNull View r3, int r4, int r5, @NonNull int[] r6);

    void onNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7);

    void onNestedScrollAccepted(@NonNull View r3, @NonNull View r4, int r5);

    boolean onStartNestedScroll(@NonNull View r3, @NonNull View r4, int r5);

    void onStopNestedScroll(@NonNull View r3);
}
