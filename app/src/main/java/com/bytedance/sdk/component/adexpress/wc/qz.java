package com.bytedance.sdk.component.adexpress.wc;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qz extends LinearLayout {
    private int dvi;
    private TextView jdl;
    private ImageView lej;
    private TextView nf;
    private int nih;
    private qam no;
    private JSONObject oe;
    private TextView qam;
    private LinearLayout qgq;
    private com.bytedance.sdk.component.utils.sks sh;
    private TextView wc;
    private int xi;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.wc.qz$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ qz qam;

        AnonymousClass1(qz r3) {
            this.qam = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (qz.qam(this.qam) == null) goto L6;
            final RotateAnimation r3 = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
            r3.setInterpolator(new nf(null));
            r3.setDuration(1000);
            r3.setAnimationListener(new AnimationAnimationListenerC00591(this, r3));
            qz.qam(this.qam).startAnimation(r3);
            return;
        }
    }

    private static class nf implements Interpolator {
        private nf() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r3) {
            if (r3 > 0.25f) goto L7;
            return (r3 * (-2.0f)) + 0.5f;
        L7:
            if (r3 > 0.5f) goto L11;
            return (r3 * 4.0f) - 1.0f;
        L11:
            if (r3 > 0.75f) goto L15;
            return (r3 * (-4.0f)) + 3.0f;
        L15:
            return (r3 * 2.0f) - 1.5f;
        }

        /* synthetic */ nf(AnonymousClass1 r3) {
            this();
        }
    }

    public interface qam {
    }

    public qz(@NonNull Context r3, View r4, int r5, int r6, int r7, JSONObject r8) {
        super(r3);
        this.xi = r5;
        this.nih = r6;
        this.dvi = r7;
        this.oe = r8;
        qam(r3, r4);
    }

    static /* synthetic */ ImageView qam(qz r3) {
        return r3.lej;
    }

    public LinearLayout getShakeLayout() {
        return this.qgq;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown() == true) goto L5;
        return;
    L5:
        if (this.sh != null) goto L7;
        this.sh = new com.bytedance.sdk.component.utils.sks(getContext().getApplicationContext(), 1);
    L7:
        new AnonymousClass2(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
    }

    public void setOnShakeViewListener(qam r3) {
        this.no = r3;
    }

    public void setShakeText(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        this.jdl.setVisibility(8);
        this.wc.setVisibility(8);
        return;
    L6:
        this.jdl.setText(r3);
    }

    protected void qam(Context r3, View r4) {
        addView(r4);
        this.qgq = (LinearLayout) findViewById(2097610727);
        this.lej = (ImageView) findViewById(2097610725);
        this.qam = (TextView) findViewById(2097610724);
        this.nf = (TextView) findViewById(2097610726);
        this.jdl = (TextView) findViewById(2097610723);
        this.wc = (TextView) findViewById(2097610728);
        GradientDrawable r5 = new GradientDrawable();
        r5.setShape(1);
        r5.setColor(Color.parseColor("#57000000"));
        this.qgq.setBackground(r5);
    }

    public void qam() {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this, "alpha", new float[]{0.0f, 1.0f});
        r3.setDuration(300);
        r3.start();
        postDelayed(new AnonymousClass1(this), 500);
    }
}
