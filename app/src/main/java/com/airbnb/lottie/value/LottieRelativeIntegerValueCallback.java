package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LottieRelativeIntegerValueCallback extends LottieValueCallback<Integer> {
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public /* bridge */ /* synthetic */ Object a(LottieFrameInfo r3) {
        return e(r3);
    }

    public Integer d(LottieFrameInfo r3) {
        Object r4 = this.f23338c;
        if (r4 == null) goto L7;
        return (Integer) r4;
    L7:
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    public Integer e(LottieFrameInfo r4) {
        return Integer.valueOf(MiscUtils.j(((Integer) r4.g()).intValue(), ((Integer) r4.b()).intValue(), r4.c()) + d(r4).intValue());
    }
}
