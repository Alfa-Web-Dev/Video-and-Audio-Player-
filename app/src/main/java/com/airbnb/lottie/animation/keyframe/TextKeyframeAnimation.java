package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TextKeyframeAnimation extends KeyframeAnimation<DocumentData> {
    public TextKeyframeAnimation(List r3) {
        super(r3);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return r(r3, r4);
    }

    DocumentData r(Keyframe r9, float r10) {
        LottieValueCallback r3 = this.f22684e;
        if (r3 == null) goto L16;
        float r4 = r9.f23314g;
        Float r5 = r9.f23315h;
        if (r5 != null) goto L7;
        float r6 = Float.MAX_VALUE;
    L8:
        Object r7 = r9.f23309b;
        DocumentData r8 = (DocumentData) r7;
        Object r11 = r9.f23310c;
        if (r11 != null) goto L12;
        DocumentData r12 = (DocumentData) r7;
    L11:
        DocumentData r13 = r12;
        return (DocumentData) r3.b(r4, r6, r8, r13, r10, d(), f());
    L12:
        r12 = (DocumentData) r11;
        goto L11
    L7:
        r6 = r5.floatValue();
        goto L8
    L16:
        if (r10 != 1.0f) goto L23;
        Object r14 = r9.f23310c;
        if (r14 == null) goto L23;
        return (DocumentData) r14;
    L23:
        return (DocumentData) r9.f23309b;
    }

    public void s(final LottieValueCallback r4) {
        final LottieFrameInfo r3 = new LottieFrameInfo();
        final DocumentData r5 = new DocumentData();
        super.o(new AnonymousClass1(this, r3, r4, r5));
    }
}
