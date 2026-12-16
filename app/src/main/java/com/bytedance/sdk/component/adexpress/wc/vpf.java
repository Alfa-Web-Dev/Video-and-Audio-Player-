package com.bytedance.sdk.component.adexpress.wc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class vpf extends FrameLayout {
    private TextView jdl;
    private ImageView lej;
    private ImageView nf;
    private AnimatorSet no;
    private Context qam;
    private AnimatorSet qgq;
    private ImageView sh;
    private AnimatorSet wc;
    private AnimatorSet xi;

    public vpf(@NonNull Context r3) {
        super(r3);
        this.wc = new AnimatorSet();
        this.no = new AnimatorSet();
        this.qgq = new AnimatorSet();
        this.xi = new AnimatorSet();
        this.qam = r3;
        lej();
    }

    static /* synthetic */ AnimatorSet jdl(vpf r3) {
        return r3.wc;
    }

    static /* synthetic */ Context lej(vpf r3) {
        return r3.qam;
    }

    static /* synthetic */ ImageView nf(vpf r3) {
        return r3.lej;
    }

    static /* synthetic */ ImageView qam(vpf r3) {
        return r3.nf;
    }

    static /* synthetic */ ImageView sh(vpf r3) {
        return r3.sh;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
    }

    public void setGuideText(String r3) {
        this.jdl.setText(r3);
    }

    private void lej() {
        ImageView r3 = new ImageView(this.qam);
        this.sh = r3;
        r3.setBackgroundResource(com.bytedance.sdk.component.utils.ev.sh(this.qam, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(0, -2);
        r4.gravity = 48;
        r4.leftMargin = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 30.0f);
        addView(this.sh, r4);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView r5 = new ImageView(this.qam);
        this.lej = r5;
        r5.setImageResource(com.bytedance.sdk.component.utils.ev.sh(this.qam, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 50.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 50.0f));
        r6.gravity = 48;
        r6.leftMargin = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 30.0f);
        addView(this.lej, r6);
        ImageView r7 = new ImageView(this.qam);
        this.nf = r7;
        r7.setImageResource(com.bytedance.sdk.component.utils.ev.sh(this.qam, "tt_splash_hand2"));
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 80.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 80.0f));
        r8.gravity = 48;
        r8.leftMargin = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 30.0f);
        addView(this.nf, r8);
        TextView r9 = new TextView(this.qam);
        this.jdl = r9;
        r9.setTextColor(-1);
        this.jdl.setSingleLine();
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(-2, -2);
        r10.gravity = 80;
        addView(this.jdl, r10);
        post(new AnonymousClass1(this));
    }

    private void sh() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.nf, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.lej, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.lej, "scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.sh, "alpha", new float[]{0.0f, 1.0f});
        this.qgq.setDuration(300);
        this.qgq.playTogether(new Animator[]{r3, r4, r5, r6});
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this.nf, "translationX", new float[]{0.0f, com.bytedance.sdk.component.adexpress.sh.no.qam(getContext(), 90.0f)});
        r7.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator r8 = ValueAnimator.ofInt(new int[]{0, (int) com.bytedance.sdk.component.adexpress.sh.no.qam(getContext(), 90.0f)});
        r8.addUpdateListener(new AnonymousClass2(this));
        r8.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator r9 = ObjectAnimator.ofFloat(this.lej, "translationX", new float[]{0.0f, com.bytedance.sdk.component.adexpress.sh.no.qam(getContext(), 90.0f)});
        r9.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.xi.setDuration(1500);
        this.xi.playTogether(new Animator[]{r7, r8, r9});
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.nf, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r11 = ObjectAnimator.ofFloat(this.sh, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r12 = ObjectAnimator.ofFloat(this.lej, "alpha", new float[]{1.0f, 0.0f});
        this.no.setDuration(50);
        this.no.playTogether(new Animator[]{r10, r11, r12});
        this.wc.playSequentially(new Animator[]{this.qgq, this.xi, this.no});
    }

    public void nf() {
        AnimatorSet r3 = this.wc;     // Catch: Throwable -> L5
        if (r3 == null) goto L7;
        r3.cancel();     // Catch: Throwable -> L5
    L7:
        AnimatorSet r4 = this.qgq;     // Catch: Throwable -> L5
        if (r4 == null) goto L10;
        r4.cancel();     // Catch: Throwable -> L5
    L10:
        AnimatorSet r5 = this.xi;     // Catch: Throwable -> L5
        if (r5 == null) goto L13;
        r5.cancel();     // Catch: Throwable -> L5
    L13:
        AnimatorSet r6 = this.no;     // Catch: Throwable -> L5
        if (r6 == null) goto L21;
        r6.cancel();     // Catch: Throwable -> L5
        return;
    L21:
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+zoRN0kk=", "aOIkkQaOYMCIXuFUiQY=", "WO8jlgawSMmJR9ZJhR6u", 189);
    }

    public void qam() {
        sh();
        this.wc.start();
        this.wc.addListener(new AnonymousClass3(this));
    }
}
