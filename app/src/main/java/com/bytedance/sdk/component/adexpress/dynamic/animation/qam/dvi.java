package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class dvi extends sh {
    public dvi(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
        ViewGroup r5 = (ViewGroup) r3.getParent();
        if (r5 == null) goto L14;
        r5.setClipChildren(false);
        r5.setClipToPadding(false);
        ViewGroup r6 = (ViewGroup) r5.getParent();
        if (r6 != null) goto L7;
        return;
    L7:
        if ((r6 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jdl) == false) goto L16;
        r6.setClipChildren(false);
        r6.setClipToPadding(false);
        ViewGroup r7 = (ViewGroup) r6.getParent();
        if (r7 != null) goto L11;
        return;
    L11:
        if ((r7 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jdl) == false) goto L18;
        r7.setClipChildren(false);
        r7.setClipToPadding(false);
        return;
    L18:
        return;
    L16:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    List<ObjectAnimator> qam() {
        float r3 = (float) this.nf.dvi();
        float r4 = (float) this.nf.oe();
        String r5 = this.nf.rmk();
        float r6 = 1.0f;
        if ("reverse".equals(r5) == false) goto L5;
    L8:
        float r7 = 1.0f;
    L9:
        this.lej.setTag(2097610710, this.nf.nf());
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this.lej, "scaleX", new float[]{r3, r6}).setDuration((int) (this.nf.nih() * 1000.0d));
        ObjectAnimator r9 = ObjectAnimator.ofFloat(this.lej, "scaleY", new float[]{r4, r7}).setDuration((int) (this.nf.nih() * 1000.0d));
        ArrayList r10 = new ArrayList();
        r10.add(qam(r8));
        r10.add(qam(r9));
        return r10;
    L5:
        if ("alternate-reverse".equals(r5) == true) goto L8;
        r7 = r4;
        r4 = 1.0f;
        r6 = r3;
        r3 = 1.0f;
        goto L9
    }
}
