package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class jdl extends sh {
    public jdl(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    private void lej(List<ObjectAnimator> r6) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.lej, "translationY", new float[]{0.0f, -com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), this.nf.vpf())}).setDuration((int) (this.nf.nih() * 1000.0d));
        r3.setInterpolator(new BounceInterpolator());
        r3.addListener(new AnonymousClass2(this));
        r6.add(qam(r3));
    }

    private void nf(List<ObjectAnimator> r6) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.lej, "translationY", new float[]{0.0f, -com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), this.nf.vpf())}).setDuration((int) (this.nf.nih() * 1000.0d));
        r3.setInterpolator(new BounceInterpolator());
        r3.addListener(new AnonymousClass1(this));
        r6.add(qam(r3));
    }

    private void sh(List<ObjectAnimator> r6) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.lej, "translationY", new float[]{0.0f, -com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), this.nf.vpf())}).setDuration((int) (this.nf.nih() * 1000.0d));
        r3.setInterpolator(new BounceInterpolator());
        r6.add(qam(r3));
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    List<ObjectAnimator> qam() {
        ArrayList r3 = new ArrayList();
        String r4 = this.nf.jgs();
        switch(r4.hashCode()) {
            case 3029889: goto L15;
            case 3387192: goto L13;
            case 483313230: goto L10;
            case 1356771568: goto L6;
            default: goto L18;
        };
    L13:
        r4.equals("none");
    L18:
        lej(r3);
        return r3;
    L6:
        if (r4.equals("backwards") == false) goto L18;
        nf(r3);
        return r3;
    L10:
        if (r4.equals("forwards") == false) goto L18;
        sh(r3);
        return r3;
    L15:
        if (r4.equals("both") == false) goto L18;
        qam(r3);
        return r3;
    }

    private void qam(List<ObjectAnimator> r8) {
        float r3 = -com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), this.nf.vpf());
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.lej, "translationY", new float[]{0.0f, r3}).setDuration(((int) (this.nf.nih() * 1000.0d)) / 2);
        r4.setInterpolator(new LinearInterpolator());
        r4.setRepeatMode(2);
        com.bytedance.sdk.component.adexpress.dynamic.sh.qam r5 = this.nf;
        r5.wc(r5.qi() * 2);
        r8.add(qam(r4));
    }
}
