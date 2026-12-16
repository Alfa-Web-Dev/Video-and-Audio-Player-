package com.bytedance.sdk.component.adexpress.wc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class qi extends FrameLayout {
    private boolean jdl;
    private ev lej;
    private ImageView nf;
    private Context qam;
    private AnimatorSet sh;
    private TextView wc;

    public qi(@NonNull Context r3) {
        super(r3);
        this.jdl = true;
        this.qam = r3;
        this.sh = new AnimatorSet();
        lej();
        sh();
        post(new AnonymousClass1(this));
    }

    static /* synthetic */ ImageView lej(qi r3) {
        return r3.nf;
    }

    static /* synthetic */ ev nf(qi r3) {
        return r3.lej;
    }

    static /* synthetic */ Context qam(qi r3) {
        return r3.qam;
    }

    static /* synthetic */ boolean sh(qi r3) {
        return r3.jdl;
    }

    public void setGuideText(String r3) {
        this.wc.setVisibility(0);
        this.wc.setText(r3);
    }

    public void setGuideTextColor(int r3) {
        this.wc.setTextColor(r3);
    }

    private void lej() {
        this.lej = new ev(this.qam);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 50.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 50.0f));
        r3.gravity = 8388659;
        r3.topMargin = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 40.0f);
        int r4 = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 20.0f);
        r3.leftMargin = r4;
        r3.setMarginStart(r4);
        r3.setMarginEnd(r3.rightMargin);
        addView(this.lej, r3);
        this.nf = new ImageView(this.qam);
        ViewGroup.LayoutParams r5 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 78.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 78.0f));
        this.nf.setImageResource(com.bytedance.sdk.component.utils.ev.sh(this.qam, "tt_splash_hand"));
        addView(this.nf, r5);
        TextView r6 = new TextView(this.qam);
        this.wc = r6;
        r6.setTextColor(-1);
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(-2, -2);
        r7.gravity = 81;
        r7.bottomMargin = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 10.0f);
        addView(this.wc, r7);
        this.wc.setVisibility(8);
    }

    static /* synthetic */ boolean qam(qi r3, boolean r4) {
        r3.jdl = r4;
        return r4;
    }

    private void sh() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.nf, "scaleX", new float[]{1.0f, 1.0f, 1.0f, 0.9f});
        r3.setDuration(600);
        r3.setRepeatMode(2);
        r3.setRepeatCount(-1);
        r3.addListener(new AnonymousClass2(this));
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.nf, "scaleY", new float[]{1.0f, 1.0f, 1.0f, 0.9f});
        r4.setDuration(600);
        r4.setRepeatMode(2);
        r4.setRepeatCount(-1);
        this.sh.playTogether(new Animator[]{r3, r4});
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
