package com.bytedance.sdk.component.adexpress.wc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class qgq extends jgs {
    private int jdl;
    private ImageView lej;
    private ImageView nf;
    private TextView qam;
    private ImageView sh;
    private AnimatorSet wc;

    public qgq(Context r3) {
        super(r3);
        this.wc = new AnimatorSet();
        nf(r3);
    }

    private void nf(Context r3) {
        addView(com.bytedance.sdk.component.adexpress.lej.qam.nf(r3));
        this.nf = (ImageView) findViewById(2097610751);
        this.lej = (ImageView) findViewById(2097610750);
        this.sh = (ImageView) findViewById(2097610749);
        this.qam = (TextView) findViewById(2097610748);
    }

    private void sh() {
        ObjectAnimator r3 = ObjectAnimator.ofInt(this, "alphaColor", new int[]{0, 60});
        r3.setInterpolator(new LinearInterpolator());
        r3.setDuration(2000);
        r3.setRepeatCount(-1);
        r3.start();
    }

    public float getAlphaColor() {
        return this.jdl;
    }

    @Override // com.bytedance.sdk.component.adexpress.wc.jgs
    protected void qam(Context r3) {
    }

    public void setAlphaColor(int r5) {
        if (r5 >= 0) goto L4;
        return;
    L4:
        if (r5 > 60) goto L8;
        int r3 = r5 + 195;
        ImageView r4 = this.sh;
        int r6 = Color.rgb(r3, r3, r3);
        PorterDuff.Mode r7 = PorterDuff.Mode.SRC_IN;
        r4.setColorFilter(r6, r7);
        int r8 = ((r5 + 20) % 60) + 195;
        this.lej.setColorFilter(Color.rgb(r8, r8, r8), r7);
        int r9 = ((r5 + 40) % 60) + 195;
        this.nf.setColorFilter(Color.rgb(r9, r9, r9), r7);
        return;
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
        this.wc.cancel();
    }
}
