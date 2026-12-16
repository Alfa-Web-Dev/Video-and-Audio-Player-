package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LottieInterpolatedIntegerValue extends LottieInterpolatedValue<Integer> {
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue, com.airbnb.lottie.value.LottieValueCallback
    public /* bridge */ /* synthetic */ Object a(LottieFrameInfo r3) {
        return super.a(r3);
    }

    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* bridge */ /* synthetic */ Object d(Object r3, Object r4, float r5) {
        return e((Integer) r3, (Integer) r4, r5);
    }

    Integer e(Integer r3, Integer r4, float r5) {
        return Integer.valueOf(MiscUtils.j(r3.intValue(), r4.intValue(), r5));
    }
}
