package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    @Nullable
    private AnimatorSet currentAnimation;

    public ExpandableTransformationBehavior() {
    }

    static /* synthetic */ AnimatorSet access$002(ExpandableTransformationBehavior r3, AnimatorSet r4) {
        r3.currentAnimation = r4;
        return r4;
    }

    @NonNull
    protected abstract AnimatorSet onCreateExpandedStateChangeAnimation(View r3, View r4, boolean r5, boolean r6);

    @Override // com.google.android.material.transformation.ExpandableBehavior
    @CallSuper
    protected boolean onExpandedStateChange(View r4, View r5, boolean r6, boolean r7) {
        AnimatorSet r3 = this.currentAnimation;
        if (r3 == null) goto L5;
        boolean r8 = true;
    L6:
        if (r8 == false) goto L8;
        r3.cancel();
    L8:
        AnimatorSet r9 = onCreateExpandedStateChangeAnimation(r4, r5, r6, r8);
        this.currentAnimation = r9;
        r9.addListener(new AnonymousClass1(this));
        this.currentAnimation.start();
        if (r7 == true) goto L11;
        this.currentAnimation.end();
    L11:
        return true;
    L5:
        r8 = false;
        goto L6
    }

    public ExpandableTransformationBehavior(Context r3, AttributeSet r4) {
        super(r3, r4);
    }
}
