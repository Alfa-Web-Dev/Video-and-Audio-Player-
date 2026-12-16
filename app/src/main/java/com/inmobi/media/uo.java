package com.inmobi.media;

import android.view.WindowInsets;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class uo {
    public uo() {
    }

    public boolean a() {
        return true;
    }

    public void a(Df r3, wo r4) {
        Intrinsics.h(r3, "orientation");
        Intrinsics.h(r4, "finalInsets");
    }

    public void a(WindowInsets r3) {
        Intrinsics.h(r3, "insets");
    }
}
