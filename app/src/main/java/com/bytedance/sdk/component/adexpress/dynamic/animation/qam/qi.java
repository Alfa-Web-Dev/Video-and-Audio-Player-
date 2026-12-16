package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class qi extends sh {
    public qi(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    List<ObjectAnimator> qam() {
        float r3 = com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), this.nf.wc());
        float r4 = com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), this.nf.no());
        float r5 = 0.0f;
        if ("reverse".equals(this.nf.rmk()) == false) goto L5;
        float r6 = r4;
        r4 = 0.0f;
        r5 = r3;
        r3 = 0.0f;
    L7:
        if (com.bytedance.sdk.component.adexpress.sh.nf.qam(this.lej.getContext()) == false) goto L9;
        r3 = -r3;
        r5 = -r5;
    L9:
        this.lej.setTranslationX(r3);
        this.lej.setTranslationY(r4);
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this.lej, "translationX", new float[]{r3, r5}).setDuration((int) (this.nf.nih() * 1000.0d));
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this.lej, "translationY", new float[]{r4, r6}).setDuration((int) (this.nf.nih() * 1000.0d));
        ArrayList r9 = new ArrayList();
        r9.add(qam(r7));
        r9.add(qam(r8));
        return r9;
    L5:
        r6 = 0.0f;
        goto L7
    }
}
