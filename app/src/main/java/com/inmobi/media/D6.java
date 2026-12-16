package com.inmobi.media;

import android.content.res.ColorStateList;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class D6 {
    public static final void a(ProgressBar r3, Fg r4, float r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "progressConfig");
        r3.setProgressTintList(ColorStateList.valueOf(AbstractC3401z3.a(r4.f46559c)));
        r3.setProgressBackgroundTintList(ColorStateList.valueOf(AbstractC3401z3.a(r4.f46560d)));
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, (int) (r4.f46561e * r5));
        r6.addRule(12);
        r3.setLayoutParams(r6);
    }
}
