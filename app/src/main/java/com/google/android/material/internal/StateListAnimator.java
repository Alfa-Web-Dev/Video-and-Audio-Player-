package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class StateListAnimator {
    private final Animator.AnimatorListener animationListener;

    @Nullable
    private Tuple lastMatch;

    @Nullable
    ValueAnimator runningAnimator;
    private final ArrayList<Tuple> tuples;

    static class Tuple {
        final ValueAnimator animator;
        final int[] specs;

        Tuple(int[] r3, ValueAnimator r4) {
            this.specs = r3;
            this.animator = r4;
        }
    }

    public StateListAnimator() {
        this.tuples = new ArrayList();
        this.lastMatch = null;
        this.runningAnimator = null;
        this.animationListener = new AnonymousClass1(this);
    }

    private void cancel() {
        ValueAnimator r3 = this.runningAnimator;
        if (r3 == null) goto L6;
        r3.cancel();
        this.runningAnimator = null;
        return;
    }

    private void start(@NonNull Tuple r3) {
        ValueAnimator r4 = r3.animator;
        this.runningAnimator = r4;
        r4.start();
    }

    public void addState(int[] r3, ValueAnimator r4) {
        Tuple r5 = new Tuple(r3, r4);
        r4.addListener(this.animationListener);
        this.tuples.add(r5);
    }

    public void jumpToCurrentState() {
        ValueAnimator r3 = this.runningAnimator;
        if (r3 == null) goto L6;
        r3.end();
        this.runningAnimator = null;
        return;
    }

    public void setState(int[] r5) {
        int r3 = this.tuples.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        Tuple r6 = this.tuples.get(r4);
        if (StateSet.stateSetMatches(r6.specs, r5) == true) goto L9;
        r4 = r4 + 1;
    L9:
        Tuple r7 = this.lastMatch;
        if (r6 == r7) goto L21;
        if (r7 == null) goto L14;
        cancel();
    L14:
        this.lastMatch = r6;
        if (r6 == null) goto L20;
        start(r6);
        return;
    L20:
        return;
    L21:
        return;
    L8:
        r6 = null;
        goto L9
    }
}
