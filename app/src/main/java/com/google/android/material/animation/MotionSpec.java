package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MotionSpec {
    private static final String TAG = "MotionSpec";
    private final SimpleArrayMap<String, PropertyValuesHolder[]> propertyValues;
    private final SimpleArrayMap<String, MotionTiming> timings;

    public MotionSpec() {
        this.timings = new SimpleArrayMap();
        this.propertyValues = new SimpleArrayMap();
    }

    private static void addInfoFromAnimator(@NonNull MotionSpec r3, Animator r4) {
        if ((r4 instanceof ObjectAnimator) == false) goto L7;
        ObjectAnimator r5 = (ObjectAnimator) r4;
        r3.setPropertyValues(r5.getPropertyName(), r5.getValues());
        r3.setTiming(r5.getPropertyName(), MotionTiming.createFromAnimator(r5));
        return;
    L7:
        throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + r4);
    }

    @NonNull
    private PropertyValuesHolder[] clonePropertyValuesHolder(@NonNull PropertyValuesHolder[] r4) {
        PropertyValuesHolder[] r3 = new PropertyValuesHolder[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = r4[r5].clone();
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }

    @Nullable
    public static MotionSpec createFromAttribute(@NonNull Context r3, @NonNull TypedArray r4, @StyleableRes int r5) {
        if (r4.hasValue(r5) == false) goto L8;
        int r6 = r4.getResourceId(r5, 0);
        if (r6 != 0) goto L7;
        return null;
    L7:
        return createFromResource(r3, r6);
    L8:
        return null;
    }

    @Nullable
    public static MotionSpec createFromResource(@NonNull Context r3, @AnimatorRes int r4) {
        Animator r5 = AnimatorInflater.loadAnimator(r3, r4);     // Catch: Exception -> L7
        if ((r5 instanceof AnimatorSet) == true) goto L6;
        if (r5 == null) goto L12;
        ArrayList r6 = new ArrayList();     // Catch: Exception -> L7
        r6.add(r5);     // Catch: Exception -> L7
        return createSpecFromAnimators(r6);
    L12:
        return null;
    L6:
        return createSpecFromAnimators(((AnimatorSet) r5).getChildAnimations());
    L7:
        e = move-exception;
        Log.w(TAG, "Can't load animation resource ID #0x" + Integer.toHexString(r4), e);
        return null;
    }

    @NonNull
    private static MotionSpec createSpecFromAnimators(@NonNull List<Animator> r4) {
        MotionSpec r3 = new MotionSpec();
        int r5 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        addInfoFromAnimator(r3, r4.get(r6));
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof MotionSpec) == true) goto L10;
        return false;
    L10:
        return this.timings.equals(((MotionSpec) r3).timings);
    }

    @NonNull
    public <T> ObjectAnimator getAnimator(@NonNull String r3, @NonNull T r4, @NonNull Property<T, ?> r5) {
        ObjectAnimator r6 = ObjectAnimator.ofPropertyValuesHolder(r4, getPropertyValues(r3));
        r6.setProperty(r5);
        getTiming(r3).apply(r6);
        return r6;
    }

    @NonNull
    public PropertyValuesHolder[] getPropertyValues(String r3) {
        if (hasPropertyValues(r3) == false) goto L7;
        return clonePropertyValuesHolder(this.propertyValues.get(r3));
    L7:
        throw new IllegalArgumentException();
    }

    public MotionTiming getTiming(String r3) {
        if (hasTiming(r3) == false) goto L7;
        return this.timings.get(r3);
    L7:
        throw new IllegalArgumentException();
    }

    public long getTotalDuration() {
        int r3 = this.timings.size();
        long r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        MotionTiming r6 = this.timings.valueAt(r5);
        r4 = Math.max(r4, r6.getDelay() + r6.getDuration());
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    public boolean hasPropertyValues(String r3) {
        if (this.propertyValues.get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean hasTiming(String r3) {
        if (this.timings.get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        return this.timings.hashCode();
    }

    public void setPropertyValues(String r3, PropertyValuesHolder[] r4) {
        this.propertyValues.put(r3, r4);
    }

    public void setTiming(String r3, @Nullable MotionTiming r4) {
        this.timings.put(r3, r4);
    }

    @NonNull
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.timings + "}\n";
    }
}
