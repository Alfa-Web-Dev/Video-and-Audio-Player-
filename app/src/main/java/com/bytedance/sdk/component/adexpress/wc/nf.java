package com.bytedance.sdk.component.adexpress.wc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.Key;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends FrameLayout {
    private View jdl;
    private boolean lej;
    private ObjectAnimator nf;
    private Context nih;
    private ImageView no;
    private AnimatorSet qam;
    private int qgq;
    private View sh;
    private View wc;
    private int xi;

    public nf(Context r3, int r4, int r5) {
        super(r3);
        this.lej = false;
        this.qam = new AnimatorSet();
        this.qgq = r4;
        this.xi = r5;
        this.nih = r3;
        lej();
        sh();
    }

    static /* synthetic */ AnimatorSet lej(nf r3) {
        return r3.qam;
    }

    static /* synthetic */ ObjectAnimator nf(nf r3) {
        return r3.nf;
    }

    static /* synthetic */ boolean qam(nf r3) {
        return r3.lej;
    }

    private void sh() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.sh, "scaleX", new float[]{1.0f, 2.0f, 1.0f});
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.sh, "scaleY", new float[]{1.0f, 2.0f, 1.0f});
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.jdl, "scaleX", new float[]{1.0f, 2.5f, 1.0f});
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.jdl, "scaleY", new float[]{1.0f, 2.5f, 1.0f});
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this.wc, "scaleX", new float[]{1.0f, 1.5f, 1.0f});
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this.wc, "scaleY", new float[]{1.0f, 1.5f, 1.0f});
        ObjectAnimator r9 = ObjectAnimator.ofFloat(this.no, Key.ROTATION, new float[]{0.0f, -20.0f, 0.0f});
        this.nf = r9;
        r9.setDuration(1000);
        this.qam.setDuration(1500);
        this.qam.setInterpolator(new AccelerateDecelerateInterpolator());
        this.qam.play(r3).with(r4).with(r5).with(r6).with(r7).with(r8);
        this.qam.addListener(new AnonymousClass1(this));
    }

    private void lej() {
        View r3 = new View(this.nih);
        this.sh = r3;
        r3.setBackground(qam("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams((int) (((double) this.qgq) * 0.45d), (int) (((double) this.xi) * 0.45d));
        r4.gravity = 17;
        this.sh.setLayoutParams(r4);
        addView(this.sh);
        View r5 = new View(this.nih);
        this.jdl = r5;
        r5.setBackground(qam("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams((int) (((double) this.qgq) * 0.25d), (int) (((double) this.xi) * 0.25d));
        r6.gravity = 17;
        this.jdl.setLayoutParams(r6);
        addView(this.jdl);
        View r7 = new View(this.nih);
        this.wc = r7;
        r7.setBackground(qam("#807BBEFF", "#FF7BBEFF"));
        int r8 = this.qgq;
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams((int) (((double) r8) * 0.25d), (int) (((double) r8) * 0.25d));
        r9.gravity = 17;
        this.wc.setLayoutParams(r9);
        addView(this.wc);
        ImageView r10 = new ImageView(this.nih);
        this.no = r10;
        r10.setImageResource(com.bytedance.sdk.component.utils.ev.sh(getContext(), "tt_blue_hand"));
        this.no.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams((int) (((double) this.qgq) * 0.62d), (int) (((double) this.xi) * 0.53d));
        r11.gravity = 17;
        r11.topMargin = (r11.width / 2) - 5;
        r11.leftMargin = (r11.height / 2) - 5;
        this.no.setLayoutParams(r11);
        addView(this.no);
    }

    static /* synthetic */ boolean qam(nf r3, boolean r4) {
        r3.lej = r4;
        return r4;
    }

    public void nf() {
        this.lej = true;
        ObjectAnimator r3 = this.nf;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.qam == null) goto L9;
        r3.cancel();
        this.qam.cancel();
        return;
    }

    private GradientDrawable qam(String r3, String r4) {
        GradientDrawable r5 = new GradientDrawable();
        r5.setShape(1);
        r5.setColor(Color.parseColor(r3));
        r5.setStroke(1, Color.parseColor(r4));
        return r5;
    }

    public void qam() {
        this.lej = false;
        ObjectAnimator r3 = this.nf;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.qam == null) goto L9;
        r3.start();
        this.qam.start();
        return;
    }
}
