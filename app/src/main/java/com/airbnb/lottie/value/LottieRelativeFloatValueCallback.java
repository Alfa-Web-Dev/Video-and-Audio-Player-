package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LottieRelativeFloatValueCallback extends LottieValueCallback<Float> {
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public /* bridge */ /* synthetic */ Object a(LottieFrameInfo r3) {
        return e(r3);
    }

    public Float d(LottieFrameInfo r3) {
        Object r4 = this.f23338c;
        if (r4 == null) goto L7;
        return (Float) r4;
    L7:
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    public Float e(LottieFrameInfo r4) {
        return Float.valueOf(MiscUtils.i(((Float) r4.g()).floatValue(), ((Float) r4.b()).floatValue(), r4.c()) + d(r4).floatValue());
    }
}
