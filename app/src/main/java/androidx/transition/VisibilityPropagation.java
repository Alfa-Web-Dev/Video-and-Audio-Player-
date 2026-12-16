package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class VisibilityPropagation extends TransitionPropagation {
    private static final String PROPNAME_VIEW_CENTER = "android:visibilityPropagation:center";
    private static final String PROPNAME_VISIBILITY = "android:visibilityPropagation:visibility";
    private static final String[] VISIBILITY_PROPAGATION_VALUES = null;

    static {
        VISIBILITY_PROPAGATION_VALUES = new String[]{PROPNAME_VISIBILITY, PROPNAME_VIEW_CENTER};
    }

    public VisibilityPropagation() {
    }

    private static int getViewCoordinate(@Nullable TransitionValues r3, int r4) {
        if (r3 != null) goto L5;
        return -1;
    L5:
        int[] r5 = (int[]) r3.values.get(PROPNAME_VIEW_CENTER);
        if (r5 != null) goto L9;
        return -1;
    L9:
        return r5[r4];
    }

    @Override // androidx.transition.TransitionPropagation
    public void captureValues(@NonNull TransitionValues r7) {
        View r3 = r7.view;
        Integer r4 = (Integer) r7.values.get("android:visibility:visibility");
        if (r4 != null) goto L5;
        r4 = Integer.valueOf(r3.getVisibility());
    L5:
        r7.values.put(PROPNAME_VISIBILITY, r4);
        int[] r5 = {r4, 0};
        r3.getLocationOnScreen(r5);
        int r6 = r5[0] + Math.round(r3.getTranslationX());
        r5[0] = r6 + (r3.getWidth() / 2);
        int r8 = r5[1] + Math.round(r3.getTranslationY());
        r5[1] = r8;
        r5[1] = r8 + (r3.getHeight() / 2);
        r7.values.put(PROPNAME_VIEW_CENTER, r5);
    }

    @Override // androidx.transition.TransitionPropagation
    @Nullable
    public String[] getPropagationProperties() {
        return VISIBILITY_PROPAGATION_VALUES;
    }

    public int getViewVisibility(@Nullable TransitionValues r3) {
        if (r3 != null) goto L5;
        return 8;
    L5:
        Integer r4 = (Integer) r3.values.get(PROPNAME_VISIBILITY);
        if (r4 != null) goto L9;
        return 8;
    L9:
        return r4.intValue();
    }

    public int getViewX(@Nullable TransitionValues r3) {
        return getViewCoordinate(r3, 0);
    }

    public int getViewY(@Nullable TransitionValues r3) {
        return getViewCoordinate(r3, 1);
    }
}
