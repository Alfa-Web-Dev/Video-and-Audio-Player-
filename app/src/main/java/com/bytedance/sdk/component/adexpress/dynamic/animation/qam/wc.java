package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class wc extends sh {
    public wc(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    List<ObjectAnimator> qam() {
        float r3 = this.lej.getLayoutParams().width;
        this.lej.setTranslationX(r3);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.lej, "translationX", new float[]{r3, 0.0f}).setDuration((int) (this.nf.nih() * 1000.0d));
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.lej, "alpha", new float[]{0.0f, 1.0f}).setDuration((int) (this.nf.nih() * 1000.0d));
        ArrayList r6 = new ArrayList();
        r6.add(qam(r4));
        r6.add(qam(r5));
        return r6;
    }
}
