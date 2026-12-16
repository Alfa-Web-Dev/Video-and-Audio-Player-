package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class dvi extends FrameLayout {
    private final oe lej;
    private final ImageView nf;
    private final TextView qam;
    private final RotateAnimation sh;

    public dvi(@NonNull Context r8) {
        super(r8);
        addView(com.bytedance.sdk.component.adexpress.lej.qam.sh(r8));
        this.qam = (TextView) findViewById(2097610742);
        this.nf = (ImageView) findViewById(2097610745);
        this.lej = (oe) findViewById(2097610744);
        RotateAnimation r3 = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.sh = r3;
        r3.setDuration(300);
        r3.setRepeatMode(2);
        r3.setRepeatCount(1);
        r3.setInterpolator(new LinearInterpolator());
    }

    private Runnable getHaloAnimation() {
        return new AnonymousClass1(this);
    }

    static /* synthetic */ oe lej(dvi r3) {
        return r3.lej;
    }

    static /* synthetic */ ImageView nf(dvi r3) {
        return r3.nf;
    }

    static /* synthetic */ RotateAnimation qam(dvi r3) {
        return r3.sh;
    }

    static /* synthetic */ Runnable sh(dvi r3) {
        return r3.getHaloAnimation();
    }

    public void setText(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        r3 = "Slide or click to jump to the details page or third-party application";
    L5:
        TextView r4 = this.qam;
        if (r4 == null) goto L9;
        r4.setText(r3);
        return;
    }

    public void nf() {
        this.sh.cancel();
    }

    public void qam() {
        postDelayed(getHaloAnimation(), 300);
    }
}
