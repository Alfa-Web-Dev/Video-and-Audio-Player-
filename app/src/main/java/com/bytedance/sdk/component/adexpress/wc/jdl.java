package com.bytedance.sdk.component.adexpress.wc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class jdl extends FrameLayout {
    private AnimatorSet nf;
    private ImageView qam;

    public jdl(Context r3) {
        super(r3);
        lej();
        sh();
    }

    private void lej() {
        ImageView r3 = new ImageView(getContext());
        this.qam = r3;
        r3.setImageResource(com.bytedance.sdk.component.utils.ev.sh(getContext(), "tt_white_hand"));
        int r4 = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(getContext(), 20.0f);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(r4, r4);
        r5.gravity = 17;
        addView(this.qam, r5);
    }

    private void sh() {
        this.nf = new AnimatorSet();
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.qam, "scaleX", new float[]{1.0f, 1.5f, 1.0f, 1.0f, 1.0f});
        r3.setDuration(2000);
        r3.setRepeatMode(2);
        r3.setRepeatCount(-1);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.qam, "scaleY", new float[]{1.0f, 1.5f, 1.0f, 1.0f, 1.0f});
        r4.setDuration(2000);
        r4.setRepeatMode(2);
        r4.setRepeatCount(-1);
        this.nf.playTogether(new Animator[]{r3, r4});
    }

    public void nf() {
        AnimatorSet r3 = this.nf;
        if (r3 == null) goto L6;
        r3.cancel();
        return;
    }

    public void qam() {
        AnimatorSet r3 = this.nf;
        if (r3 == null) goto L6;
        r3.start();
        return;
    }
}
