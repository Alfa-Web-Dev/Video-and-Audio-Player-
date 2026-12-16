package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class oe extends sh {
    public oe(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    @SuppressLint({"ObjectAnimatorBinding"})
    List<ObjectAnimator> qam() {
        this.lej.setTag(2097610711, Integer.valueOf(this.nf.sh()));
        View r3 = this.lej;
        if (r3 != null) goto L5;
    L7:
        int r4 = 0;
        int r5 = 1;
    L8:
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.lej, "shineValue", new float[]{r4, r5}).setDuration((int) (this.nf.nih() * 1000.0d));
        ArrayList r7 = new ArrayList();
        r7.add(qam(r6));
        return r7;
    L5:
        if (com.bytedance.sdk.component.adexpress.sh.nf.qam(r3.getContext()) == false) goto L7;
        r5 = 0;
        r4 = 1;
        goto L8
    }
}
