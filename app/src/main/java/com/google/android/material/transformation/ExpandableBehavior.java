package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.expandable.ExpandableWidget;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {
    private static final int STATE_COLLAPSED = 2;
    private static final int STATE_EXPANDED = 1;
    private static final int STATE_UNINITIALIZED = 0;
    private int currentState;

    public ExpandableBehavior() {
        this.currentState = 0;
    }

    static /* synthetic */ int access$000(ExpandableBehavior r3) {
        return r3.currentState;
    }

    private boolean didStateChange(boolean r4) {
        if (r4 == false) goto L12;
        int r5 = this.currentState;
        if (r5 != 0) goto L7;
    L10:
        return true;
    L7:
        if (r5 == 2) goto L10;
        return false;
    L12:
        if (this.currentState != 1) goto L14;
        return true;
    L14:
        return false;
    }

    @Nullable
    public static <T extends ExpandableBehavior> T from(@NonNull View r3, @NonNull Class<T> r4) {
        ViewGroup.LayoutParams r5 = r3.getLayoutParams();
        if ((r5 instanceof CoordinatorLayout.LayoutParams) == false) goto L11;
        CoordinatorLayout.Behavior r6 = ((CoordinatorLayout.LayoutParams) r5).getBehavior();
        if ((r6 instanceof ExpandableBehavior) == false) goto L9;
        return r4.cast(r6);
    L9:
        throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
    L11:
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected ExpandableWidget findExpandableWidget(@NonNull CoordinatorLayout r6, @NonNull View r7) {
        List<View> r3 = r6.getDependencies(r7);
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        View r8 = r3.get(r5);
        if (layoutDependsOn(r6, r7, r8) == true) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        return (ExpandableWidget) r8;
    L9:
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean layoutDependsOn(CoordinatorLayout r3, View r4, View r5);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    public boolean onDependentViewChanged(CoordinatorLayout r3, View r4, View r5) {
        ExpandableWidget r6 = (ExpandableWidget) r5;
        if (didStateChange(r6.isExpanded()) == true) goto L5;
        return false;
    L5:
        if (r6.isExpanded() == false) goto L7;
        int r7 = 1;
    L8:
        this.currentState = r7;
        return onExpandedStateChange((View) r6, r4, r6.isExpanded(), true);
    L7:
        r7 = 2;
        goto L8
    }

    protected abstract boolean onExpandedStateChange(View r3, View r4, boolean r5, boolean r6);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    public boolean onLayoutChild(@NonNull CoordinatorLayout r3, @NonNull final View r4, int r5) {
        if (ViewCompat.isLaidOut(r4) == true) goto L15;
        final ExpandableWidget r6 = findExpandableWidget(r3, r4);
        if (r6 != null) goto L7;
        return false;
    L7:
        if (didStateChange(r6.isExpanded()) == true) goto L9;
        return false;
    L9:
        if (r6.isExpanded() == false) goto L11;
        final int r7 = 1;
    L12:
        this.currentState = r7;
        r4.getViewTreeObserver().addOnPreDrawListener(new AnonymousClass1(this, r4, r7, r6));
        return false;
    L11:
        r7 = 2;
        goto L12
    L15:
        return false;
    }

    public ExpandableBehavior(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.currentState = 0;
    }
}
