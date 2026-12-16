package com.airbnb.lottie.configurations.reducemotion;

import android.content.Context;
import com.airbnb.lottie.utils.Utils;

/* JADX INFO: loaded from: classes2.dex */
public class SystemReducedMotionOption implements ReducedMotionOption {
    public SystemReducedMotionOption() {
    }

    @Override // com.airbnb.lottie.configurations.reducemotion.ReducedMotionOption
    public ReducedMotionMode a(Context r3) {
        if (r3 == null) goto L9;
        if (Utils.f(r3) != 0.0f) goto L9;
        return ReducedMotionMode.f22755b;
    L9:
        return ReducedMotionMode.f22754a;
    }
}
