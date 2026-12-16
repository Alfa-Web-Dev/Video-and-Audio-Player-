package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class qgq extends sh {
    public qgq(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    @SuppressLint({"ObjectAnimatorBinding"})
    List<ObjectAnimator> qam() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.lej, "rippleValue", new float[]{0.0f, 1.0f}).setDuration((int) (this.nf.nih() * 1000.0d));
        ((ViewGroup) this.lej.getParent()).setClipChildren(false);
        ((ViewGroup) this.lej.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.lej.getParent().getParent().getParent()).setClipChildren(false);
        this.lej.setTag(2097610712, this.nf.qgq());
        ArrayList r4 = new ArrayList();
        r4.add(qam(r3));
        return r4;
    }
}
