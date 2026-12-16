package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nih extends sh {
    private float jdl;
    private qam sh;
    private float wc;

    private class qam {
        private View nf;
        final /* synthetic */ nih qam;

        public qam(nih r3, View r4) {
            this.qam = r3;
            this.nf = r4;
        }

        public void qam(int r5) {
            if (ViewHierarchyConstants.DIMENSION_TOP_KEY.equals(this.qam.nf.qam()) == true) goto L5;
            ViewGroup.LayoutParams r3 = this.nf.getLayoutParams();
            r3.height = r5;
            this.nf.setLayoutParams(r3);
            this.nf.requestLayout();
            return;
        L5:
            if ((this.qam.lej instanceof ViewGroup) == false) goto L10;
            int r4 = 0;
        L8:
            if (r4 >= ((ViewGroup) this.qam.lej).getChildCount()) goto L10;
            ((ViewGroup) this.qam.lej).getChildAt(r4).setTranslationY(r5 - nih.nf(this.qam));
            r4 = r4 + 1;
        L10:
            nih r6 = this.qam;
            r6.lej.setTranslationY(nih.nf(r6) - r5);
        }
    }

    public nih(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        super(r3, r4);
    }

    static /* synthetic */ float nf(nih r3) {
        return r3.jdl;
    }

    static /* synthetic */ qam qam(nih r3) {
        return r3.sh;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qam.sh
    List<ObjectAnimator> qam() {
        View r3 = this.lej;
        if ((r3 instanceof ImageView) == true) goto L5;
    L7:
        this.lej.setAlpha(0.0f);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.lej, "alpha", new float[]{0.0f, 1.0f}).setDuration((int) (this.nf.nih() * 1000.0d));
        this.sh = new qam(this, this.lej);
        final int r5 = this.lej.getLayoutParams().height;
        this.jdl = r5;
        this.wc = this.lej.getLayoutParams().width;
        if ("left".equals(this.nf.qam()) == false) goto L10;
    L13:
        int r6 = (int) this.wc;
        String r7 = "width";
    L14:
        ObjectAnimator r8 = ObjectAnimator.ofInt(this.sh, r7, new int[]{0, r6}).setDuration((int) (this.nf.nih() * 1000.0d));
        ArrayList r9 = new ArrayList();
        r9.add(qam(r4));
        r9.add(qam(r8));
        ((ObjectAnimator) r9.get(0)).addListener(new AnonymousClass1(this, r5));
        return r9;
    L10:
        if ("right".equals(this.nf.qam()) == true) goto L13;
        r7 = "height";
        r6 = r5;
        goto L14
    L5:
        if ((r3.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jdl) == false) goto L7;
        this.lej = (View) this.lej.getParent();
        goto L7
    }
}
