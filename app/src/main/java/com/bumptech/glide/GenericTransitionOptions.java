package com.bumptech.glide;

import com.bumptech.glide.request.transition.ViewPropertyTransition;

/* JADX INFO: loaded from: classes2.dex */
public final class GenericTransitionOptions<TranscodeType> extends TransitionOptions<GenericTransitionOptions<TranscodeType>, TranscodeType> {
    public GenericTransitionOptions() {
    }

    public static GenericTransitionOptions i(int r3) {
        return (GenericTransitionOptions) new GenericTransitionOptions().f(r3);
    }

    public static GenericTransitionOptions j(ViewPropertyTransition.Animator r3) {
        return (GenericTransitionOptions) new GenericTransitionOptions().h(r3);
    }

    @Override // com.bumptech.glide.TransitionOptions
    public boolean equals(Object r3) {
        if ((r3 instanceof GenericTransitionOptions) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.TransitionOptions
    public int hashCode() {
        return super.hashCode();
    }
}
