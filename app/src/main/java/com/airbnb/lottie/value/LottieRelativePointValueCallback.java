package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LottieRelativePointValueCallback extends LottieValueCallback<PointF> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f23335d;

    @Override // com.airbnb.lottie.value.LottieValueCallback
    public /* bridge */ /* synthetic */ Object a(LottieFrameInfo r3) {
        return e(r3);
    }

    public PointF d(LottieFrameInfo r3) {
        Object r4 = this.f23338c;
        if (r4 == null) goto L7;
        return (PointF) r4;
    L7:
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    public final PointF e(LottieFrameInfo r6) {
        this.f23335d.set(MiscUtils.i(((PointF) r6.g()).x, ((PointF) r6.b()).x, r6.c()), MiscUtils.i(((PointF) r6.g()).y, ((PointF) r6.b()).y, r6.c()));
        PointF r7 = d(r6);
        this.f23335d.offset(r7.x, r7.y);
        return this.f23335d;
    }
}
