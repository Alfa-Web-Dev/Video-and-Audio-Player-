package com.inmobi.media;

import android.graphics.Color;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3401z3 {
    public static final int a(int[] r4) {
        Intrinsics.h(r4, "<this>");
        if (r4.length == 4) goto L7;
        return ViewCompat.MEASURED_STATE_MASK;
    L7:
        return Color.argb(r4[0], r4[1], r4[2], r4[3]);
    }
}
