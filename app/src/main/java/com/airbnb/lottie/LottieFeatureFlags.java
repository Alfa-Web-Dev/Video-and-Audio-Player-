package com.airbnb.lottie;

import android.os.Build;
import com.airbnb.lottie.utils.Logger;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
class LottieFeatureFlags {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashSet f22474a;

    LottieFeatureFlags() {
        this.f22474a = new HashSet();
    }

    public boolean a(LottieFeatureFlag r3, boolean r4) {
        if (r4 == false) goto L10;
        if (Build.VERSION.SDK_INT >= r3.f22473a) goto L8;
        Logger.c(String.format("%s is not supported pre SDK %d", new Object[]{r3.name(), Integer.valueOf(r3.f22473a)}));
        return false;
    L8:
        return this.f22474a.add(r3);
    L10:
        return this.f22474a.remove(r3);
    }

    public boolean b(LottieFeatureFlag r3) {
        return this.f22474a.contains(r3);
    }
}
