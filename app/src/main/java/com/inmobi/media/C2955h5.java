package com.inmobi.media;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.h5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2955h5 extends TextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f48388a;

    public C2955h5(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
        this.f48388a = 1.0f;
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    @Override // android.view.View
    public final void onMeasure(int r5, int r6) {
        int r3 = View.MeasureSpec.getSize(r5);
        int r4 = View.MeasureSpec.getSize(r6);
        if (r3 == 0) goto L14;
        if (r4 == 0) goto L14;
        float r7 = this.f48388a;
        if (r7 <= 0.0f) goto L14;
        int r8 = (int) (r3 / r7);
        if (r8 > r4) goto L12;
        setMeasuredDimension(r3, r8);
        return;
    L12:
        setMeasuredDimension((int) (r4 * r7), r4);
        return;
    L14:
        super.onMeasure(r5, r6);
    }

    public final void setAspectRatio(float r3) {
        if (this.f48388a > 0.0f) goto L5;
        return;
    L5:
        this.f48388a = r3;
        requestLayout();
    }
}
