package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends sh {
    public qam(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    List<ObjectAnimator> qam() {
        float r3 = this.nf.qz() / 100.0f;
        float r4 = this.nf.bb() / 100.0f;
        if ("reverse".equals(this.nf.rmk()) == true) goto L5;
    L7:
        this.lej.setAlpha(r3);
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.lej, "alpha", new float[]{r3, r4}).setDuration((int) (this.nf.nih() * 1000.0d));
        ArrayList r6 = new ArrayList();
        r6.add(qam(r5));
        return r6;
    L5:
        if (this.nf.cd() > 0.0d) goto L7;
        r4 = r3;
        r3 = r4;
        goto L7
    }
}
