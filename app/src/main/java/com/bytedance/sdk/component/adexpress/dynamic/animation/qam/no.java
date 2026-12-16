package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class no extends sh {
    public no(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    @SuppressLint({"ObjectAnimatorBinding"})
    List<ObjectAnimator> qam() {
        this.lej.setTag(2097610709, Integer.valueOf(this.nf.lej()));
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.lej, "marqueeValue", new float[]{0.0f, 1.0f}).setDuration((int) (this.nf.nih() * 1000.0d));
        ArrayList r4 = new ArrayList();
        r4.add(qam(r3));
        return r4;
    }
}
