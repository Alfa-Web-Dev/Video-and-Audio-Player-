package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LottieInterpolatedFloatValue extends LottieInterpolatedValue<Float> {
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue, com.airbnb.lottie.value.LottieValueCallback
    public /* bridge */ /* synthetic */ Object a(LottieFrameInfo r3) {
        return super.a(r3);
    }

    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* bridge */ /* synthetic */ Object d(Object r3, Object r4, float r5) {
        return e((Float) r3, (Float) r4, r5);
    }

    Float e(Float r3, Float r4, float r5) {
        return Float.valueOf(MiscUtils.i(r3.floatValue(), r4.floatValue(), r5));
    }
}
