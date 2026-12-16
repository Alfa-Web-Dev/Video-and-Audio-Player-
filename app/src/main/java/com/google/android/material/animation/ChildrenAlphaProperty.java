package com.google.android.material.animation;

import android.util.Property;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class ChildrenAlphaProperty extends Property<ViewGroup, Float> {
    public static final Property<ViewGroup, Float> CHILDREN_ALPHA = null;

    static {
        CHILDREN_ALPHA = new ChildrenAlphaProperty("childrenAlpha");
    }

    private ChildrenAlphaProperty(String r3) {
        super(Float.class, r3);
    }

    @Override // android.util.Property
    @NonNull
    public /* bridge */ /* synthetic */ Float get(@NonNull ViewGroup r3) {
        return get2(r3);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(@NonNull ViewGroup r3, @NonNull Float r4) {
        set2(r3, r4);
    }

    @NonNull
    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public Float get2(@NonNull ViewGroup r3) {
        Float r4 = (Float) r3.getTag(R.id.mtrl_internal_children_alpha_tag);
        if (r4 == null) goto L6;
        return r4;
    L6:
        return Float.valueOf(1.0f);
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public void set2(@NonNull ViewGroup r4, @NonNull Float r5) {
        float r3 = r5.floatValue();
        r4.setTag(R.id.mtrl_internal_children_alpha_tag, r5);
        int r6 = r4.getChildCount();
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L5;
        r4.getChildAt(r7).setAlpha(r3);
        r7 = r7 + 1;
        goto L3
    }
}
