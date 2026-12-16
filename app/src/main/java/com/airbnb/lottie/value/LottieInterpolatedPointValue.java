package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LottieInterpolatedPointValue extends LottieInterpolatedValue<PointF> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final PointF f23331g;

    @Override // com.airbnb.lottie.value.LottieInterpolatedValue, com.airbnb.lottie.value.LottieValueCallback
    public /* bridge */ /* synthetic */ Object a(LottieFrameInfo r3) {
        return super.a(r3);
    }

    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* bridge */ /* synthetic */ Object d(Object r3, Object r4, float r5) {
        return e((PointF) r3, (PointF) r4, r5);
    }

    PointF e(PointF r4, PointF r5, float r6) {
        this.f23331g.set(MiscUtils.i(r4.x, r5.x, r6), MiscUtils.i(r4.y, r5.y, r6));
        return this.f23331g;
    }
}
