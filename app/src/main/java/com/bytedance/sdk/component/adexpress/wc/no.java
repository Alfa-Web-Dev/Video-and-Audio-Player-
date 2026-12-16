package com.bytedance.sdk.component.adexpress.wc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class no extends jgs {
    private AnimatorSet lej;
    private View nf;
    private TextView qam;

    public no(Context r3) {
        super(r3);
        this.lej = new AnimatorSet();
        nf(r3);
    }

    private void nf(Context r3) {
        View r4 = com.bytedance.sdk.component.adexpress.lej.qam.qam(r3);
        this.nf = r4;
        addView(r4);
        setClipChildren(false);
        this.qam = (TextView) findViewById(2097610748);
    }

    private void sh() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.nf, "translationY", new float[]{0.0f, com.bytedance.sdk.component.adexpress.sh.no.qam(getContext(), -3.0f)});
        r3.setInterpolator(new CycleInterpolator(1.0f));
        r3.setDuration(1000);
        r3.setRepeatCount(-1);
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this.nf, "alpha", new float[]{1.0f, 0.8f});
        r8.setDuration(1000);
        r8.setInterpolator(new CycleInterpolator(1.0f));
        r8.setRepeatCount(-1);
        this.lej.playTogether(new Animator[]{r3, r8});
        this.lej.setDuration(1000);
        this.lej.start();
    }

    @Override // com.bytedance.sdk.component.adexpress.wc.jgs
    protected void qam(Context r3) {
    }

    public void setButtonText(String r3) {
        if (this.qam != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        this.qam.setText(r3);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.wc.jgs
    public void qam() {
        sh();
    }

    @Override // com.bytedance.sdk.component.adexpress.wc.jgs
    public void nf() {
        this.lej.cancel();
    }
}
