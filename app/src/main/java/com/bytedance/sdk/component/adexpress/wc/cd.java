package com.bytedance.sdk.component.adexpress.wc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class cd extends FrameLayout {
    private boolean jdl;
    private ev lej;
    private ImageView nf;
    private Context qam;
    private AnimatorSet sh;

    public cd(@NonNull Context r3) {
        super(r3);
        this.jdl = true;
        this.qam = r3;
        this.sh = new AnimatorSet();
        lej();
        sh();
        post(new AnonymousClass1(this));
    }

    static /* synthetic */ boolean lej(cd r3) {
        return r3.jdl;
    }

    static /* synthetic */ ev nf(cd r3) {
        return r3.lej;
    }

    static /* synthetic */ ImageView qam(cd r3) {
        return r3.nf;
    }

    private void sh() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.nf, "scaleX", new float[]{1.0f, 0.9f});
        r3.setDuration(800);
        r3.setRepeatMode(2);
        r3.setRepeatCount(-1);
        r3.setInterpolator(new AccelerateDecelerateInterpolator());
        r3.addListener(new AnonymousClass2(this));
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.nf, "scaleY", new float[]{1.0f, 0.9f});
        r5.setDuration(800);
        r5.setRepeatMode(2);
        r5.setRepeatCount(-1);
        r5.setInterpolator(new AccelerateDecelerateInterpolator());
        this.sh.playTogether(new Animator[]{r3, r5});
    }

    private void lej() {
        this.lej = new ev(this.qam);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 40.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 40.0f));
        r3.gravity = 8388627;
        addView(this.lej, r3);
        this.nf = new ImageView(this.qam);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 62.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 62.0f));
        r4.gravity = 16;
        this.nf.setImageResource(com.bytedance.sdk.component.utils.ev.sh(this.qam, "tt_splash_hand"));
        addView(this.nf, r4);
    }

    static /* synthetic */ boolean qam(cd r3, boolean r4) {
        r3.jdl = r4;
        return r4;
    }

    public void nf() {
        AnimatorSet r3 = this.sh;
        if (r3 == null) goto L5;
        r3.cancel();
    L5:
        ev r4 = this.lej;
        if (r4 == null) goto L8;
        r4.nf();
    L8:
        ImageView r5 = this.nf;
        if (r5 == null) goto L12;
        r5.clearAnimation();
        return;
    }

    public void qam() {
        this.sh.start();
    }
}
