package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class rmk extends sh {
    public rmk(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    List<ObjectAnimator> qam() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.lej, "translationX", new float[]{0.0f, com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), 20.0f), 0.0f, -com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), 20.0f), 0.0f}).setDuration((int) (this.nf.nih() * 1000.0d));
        ArrayList r4 = new ArrayList();
        r4.add(qam(r3));
        return r4;
    }
}
