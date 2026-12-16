package com.bytedance.sdk.component.adexpress.wc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes2.dex */
public class jgs extends RelativeLayout {
    private int dvi;
    private TextView jdl;
    private ImageView lej;
    private ImageView nf;
    private String nih;
    private AnimatorSet no;
    private ImageView qam;
    private AnimatorSet qgq;
    private TextView sh;
    private AnimatorSet wc;
    private AnimatorSet xi;

    public jgs(Context r3) {
        super(r3);
        this.wc = new AnimatorSet();
        this.no = new AnimatorSet();
        this.qgq = new AnimatorSet();
        this.xi = new AnimatorSet();
        this.dvi = 100;
        qam(r3);
    }

    static /* synthetic */ ImageView nf(jgs r3) {
        return r3.lej;
    }

    static /* synthetic */ AnimatorSet qam(jgs r3) {
        return r3.wc;
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.wc;
    }

    public void lej() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.qam, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.qam, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.qam, "translationY", new float[]{0.0f, com.bytedance.sdk.component.adexpress.sh.no.qam(getContext(), -this.dvi)});
        r5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator r7 = ValueAnimator.ofInt(new int[]{0, (int) com.bytedance.sdk.component.adexpress.sh.no.qam(getContext(), this.dvi)});
        r7.addUpdateListener(new AnonymousClass2(this));
        r7.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator r14 = ObjectAnimator.ofFloat(this.lej, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this.lej, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.nf, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.nf, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r9 = ObjectAnimator.ofFloat(this.nf, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r11 = ObjectAnimator.ofFloat(this.nf, "scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator r12 = ObjectAnimator.ofFloat(this.nf, "translationY", new float[]{0.0f, com.bytedance.sdk.component.adexpress.sh.no.qam(getContext(), -this.dvi)});
        r12.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.no.setDuration(50);
        this.xi.setDuration(1500);
        this.qgq.setDuration(50);
        this.no.playTogether(new Animator[]{r4, r6, r8});
        this.qgq.playTogether(new Animator[]{r3, r10, r9, r11, r14});
        this.xi.playTogether(new Animator[]{r5, r7, r12});
        this.wc.playSequentially(new Animator[]{this.qgq, this.xi, this.no});
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nf();
    }

    public void setGuideText(String r3) {
        TextView r4 = this.sh;
        if (r4 == null) goto L6;
        r4.setText(r3);
        return;
    }

    public void setSlideText(String r3) {
        if (this.jdl != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        this.jdl.setText("");
        return;
    L8:
        this.jdl.setText(r3);
    }

    public void nf() {
        AnimatorSet r3 = this.wc;     // Catch: Exception -> L5
        if (r3 == null) goto L7;
        r3.cancel();     // Catch: Exception -> L5
    L7:
        AnimatorSet r4 = this.qgq;     // Catch: Exception -> L5
        if (r4 == null) goto L10;
        r4.cancel();     // Catch: Exception -> L5
    L10:
        AnimatorSet r5 = this.no;     // Catch: Exception -> L5
        if (r5 == null) goto L13;
        r5.cancel();     // Catch: Exception -> L5
    L13:
        AnimatorSet r6 = this.xi;     // Catch: Exception -> L5
        if (r6 == null) goto L21;
        r6.cancel();     // Catch: Exception -> L5
        return;
    L21:
        return;
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+zoRN0kk=", "aOIkkQaJefGJT8A=", "WO8jlgawWsuJTtJonDCuIVbvOZoR", 178);
        e.getMessage();
    }

    protected void qam(Context r5) {
        if (r5 != null) goto L5;
        r5 = com.bytedance.sdk.component.adexpress.sh.qam();
    L5:
        if (CampaignEx.CLICKMODE_ON.equals(this.nih) == false) goto L7;
        addView(com.bytedance.sdk.component.adexpress.lej.qam.wc(r5));
        this.dvi = (int) (((double) this.dvi) * 1.25d);
    L8:
        this.qam = (ImageView) findViewById(2097610734);
        this.nf = (ImageView) findViewById(2097610735);
        this.sh = (TextView) findViewById(2097610730);
        this.lej = (ImageView) findViewById(2097610733);
        this.jdl = (TextView) findViewById(2097610731);
        return;
    L7:
        addView(com.bytedance.sdk.component.adexpress.lej.qam.jdl(r5));
        goto L8
    }

    public jgs(Context r3, String r4) {
        super(r3);
        this.wc = new AnimatorSet();
        this.no = new AnimatorSet();
        this.qgq = new AnimatorSet();
        this.xi = new AnimatorSet();
        this.dvi = 100;
        setClipChildren(false);
        this.nih = r4;
        qam(r3);
    }

    public void qam() {
        lej();
        this.wc.start();
        this.wc.addListener(new AnonymousClass1(this));
    }
}
