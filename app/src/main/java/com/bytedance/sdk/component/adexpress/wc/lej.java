package com.bytedance.sdk.component.adexpress.wc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.xg;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends FrameLayout {
    private rmk jdl;
    private ImageView lej;
    private ImageView nf;
    private Context qam;
    private TextView sh;
    private AnimatorSet wc;

    public lej(@NonNull Context r3) {
        super(r3);
        this.wc = new AnimatorSet();
        this.qam = r3;
        jdl();
        wc();
    }

    private void jdl() {
        FrameLayout r3 = new FrameLayout(this.qam);
        this.jdl = new rmk(this.qam);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 95.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 95.0f));
        r4.gravity = 17;
        r3.addView(this.jdl, r4);
        this.nf = new ImageView(this.qam);
        int r5 = xg.qam(this.qam, 60.0f);
        GradientDrawable r6 = com.bytedance.sdk.component.adexpress.sh.qgq.qam(1, null, null, new int[]{r5, r5}, Integer.valueOf(xg.qam(this.qam, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF")));
        this.nf.setImageDrawable(r6);
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 75.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 75.0f));
        r7.gravity = 17;
        r3.addView(this.nf, r7);
        this.lej = new ImageView(this.qam);
        int r8 = xg.qam(this.qam, 50.0f);
        GradientDrawable r9 = com.bytedance.sdk.component.adexpress.sh.qgq.qam(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{r8, r8}, null, null);
        this.lej.setImageDrawable(r9);
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 63.0f), (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.qam, 63.0f));
        r10.gravity = 17;
        r3.addView(this.lej, r10);
        addView(r3);
        TextView r11 = new TextView(this.qam);
        this.sh = r11;
        r11.setTextColor(-1);
        this.sh.setMaxLines(1);
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-2, -2);
        r12.gravity = 81;
        addView(this.sh, r12);
    }

    private void wc() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.lej, "scaleX", new float[]{1.0f, 0.9f});
        r3.setRepeatCount(-1);
        r3.setInterpolator(new AccelerateDecelerateInterpolator());
        r3.setRepeatMode(2);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.lej, "scaleY", new float[]{1.0f, 0.9f});
        r4.setRepeatCount(-1);
        r4.setRepeatMode(2);
        r4.setInterpolator(new AccelerateDecelerateInterpolator());
        this.wc.setDuration(800);
        this.wc.playTogether(new Animator[]{r3, r4});
    }

    public void lej() {
        this.jdl.qam();
    }

    public void nf() {
        this.wc.cancel();
    }

    public void qam() {
        this.wc.start();
    }

    public void setGuideText(String r3) {
        this.sh.setText(r3);
    }

    public void sh() {
        this.jdl.nf();
        this.jdl.lej();
    }
}
