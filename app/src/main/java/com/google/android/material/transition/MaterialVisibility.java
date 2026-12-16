package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.TransitionValues;
import androidx.transition.Visibility;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.transition.VisibilityAnimatorProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {
    private final List<VisibilityAnimatorProvider> additionalAnimatorProviders;
    private final P primaryAnimatorProvider;

    @Nullable
    private VisibilityAnimatorProvider secondaryAnimatorProvider;

    protected MaterialVisibility(P r3, @Nullable VisibilityAnimatorProvider r4) {
        this.additionalAnimatorProviders = new ArrayList();
        this.primaryAnimatorProvider = r3;
        this.secondaryAnimatorProvider = r4;
    }

    private static void addAnimatorIfNeeded(List<Animator> r3, @Nullable VisibilityAnimatorProvider r4, ViewGroup r5, View r6, boolean r7) {
        if (r4 == null) goto L11;
        if (r7 == false) goto L6;
        Animator r8 = r4.createAppear(r5, r6);
    L7:
        if (r8 == null) goto L10;
        r3.add(r8);
        return;
    L10:
        return;
    L6:
        r8 = r4.createDisappear(r5, r6);
        goto L7
    }

    private Animator createAnimator(@NonNull ViewGroup r5, @NonNull View r6, boolean r7) {
        AnimatorSet r3 = new AnimatorSet();
        ArrayList r4 = new ArrayList();
        addAnimatorIfNeeded(r4, this.primaryAnimatorProvider, r5, r6, r7);
        addAnimatorIfNeeded(r4, this.secondaryAnimatorProvider, r5, r6, r7);
        Iterator<VisibilityAnimatorProvider> r8 = this.additionalAnimatorProviders.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        addAnimatorIfNeeded(r4, r8.next(), r5, r6, r7);
        goto L4
    L6:
        maybeApplyThemeValues(r5.getContext(), r7);
        AnimatorSetCompat.playTogether(r3, r4);
        return r3;
    }

    private void maybeApplyThemeValues(@NonNull Context r3, boolean r4) {
        TransitionUtils.maybeApplyThemeDuration(this, r3, getDurationThemeAttrResId(r4));
        TransitionUtils.maybeApplyThemeInterpolator(this, r3, getEasingThemeAttrResId(r4), getDefaultEasingInterpolator(r4));
    }

    public void addAdditionalAnimatorProvider(@NonNull VisibilityAnimatorProvider r3) {
        this.additionalAnimatorProviders.add(r3);
    }

    public void clearAdditionalAnimatorProvider() {
        this.additionalAnimatorProviders.clear();
    }

    @NonNull
    TimeInterpolator getDefaultEasingInterpolator(boolean r3) {
        return AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
    }

    @AttrRes
    int getDurationThemeAttrResId(boolean r3) {
        return 0;
    }

    @AttrRes
    int getEasingThemeAttrResId(boolean r3) {
        return 0;
    }

    @NonNull
    public P getPrimaryAnimatorProvider() {
        return this.primaryAnimatorProvider;
    }

    @Nullable
    public VisibilityAnimatorProvider getSecondaryAnimatorProvider() {
        return this.secondaryAnimatorProvider;
    }

    @Override // androidx.transition.Transition
    public boolean isSeekingSupported() {
        return true;
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup r3, View r4, TransitionValues r5, TransitionValues r6) {
        return createAnimator(r3, r4, true);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup r3, View r4, TransitionValues r5, TransitionValues r6) {
        return createAnimator(r3, r4, false);
    }

    public boolean removeAdditionalAnimatorProvider(@NonNull VisibilityAnimatorProvider r3) {
        return this.additionalAnimatorProviders.remove(r3);
    }

    public void setSecondaryAnimatorProvider(@Nullable VisibilityAnimatorProvider r3) {
        this.secondaryAnimatorProvider = r3;
    }
}
