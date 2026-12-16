package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import cz.msebera.android.httpclient.client.config.CookieSpecs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nih {
    private int jdl;
    private AnimatorSet lej;
    private qam nf;
    private String no;
    Paint qam;
    private View sh;
    private int wc;

    public nih(View r3, qam r4) {
        this.sh = r3;
        this.nf = r4;
        this.lej = new AnimatorSet();
        Paint r5 = new Paint();
        this.qam = r5;
        r5.setAntiAlias(true);
    }

    static /* synthetic */ View qam(nih r3) {
        return r3.sh;
    }

    public void nf() {
        AnimatorSet r3 = this.lej;
        if (r3 == null) goto L6;
        r3.cancel();
        return;
    }

    public void qam() {
        ArrayList r3 = new ArrayList();
        List<qam.C0038qam> r4 = this.nf.lej();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.size() <= 0) goto L97;
        Iterator<qam.C0038qam> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L78;
        qam.C0038qam r6 = r5.next();
        if (r6 == null) goto L9;
        ObjectAnimator r7 = new ObjectAnimator();
        r7.setDuration(r6.qam());
        if (TextUtils.equals(r6.jdl(), "translateX") == false) goto L16;
        r7.setPropertyName("translationX");
    L19:
        r7.setStartDelay(r6.sh());
        r7.setTarget(this.sh);
        byte r8 = 0;
        if (TextUtils.equals(r6.jdl(), "backgroundColor") == false) goto L22;
        r7.setIntValues(new int[]{(int) r6.wc(), (int) r6.no()});
        Log.d("UGenAnimation", "playAnimation: from = " + r6.wc() + "; to=" + r6.no());
    L23:
        int r9 = (int) this.nf.nf();
        if (r9 == 0) goto L26;
        r7.setRepeatCount(r9);
    L28:
        if (TextUtils.equals(r6.jdl(), "backgroundColor") == false) goto L30;
        r7.setEvaluator(new ArgbEvaluator());
    L30:
        String r10 = this.nf.wc();
        if (TextUtils.isEmpty(r10) == false) goto L34;
        r10 = r6.lej();
    L34:
        if (TextUtils.equals(r10, "reverse") == false) goto L36;
        r7.setRepeatMode(2);
    L38:
        if (r6.qgq() == null) goto L43;
        if (r6.qgq().length <= 0) goto L43;
        r7.setFloatValues(r6.qgq());
    L43:
        if (TextUtils.equals(r6.jdl(), "rotationX") == false) goto L46;
        this.sh.post(new AnonymousClass1(this));
    L46:
        if (TextUtils.equals(r6.jdl(), "ripple") == false) goto L48;
        this.no = r6.nih();
    L48:
        String r11 = r6.xi();
        r11.getClass();
        switch(r11.hashCode()) {
            case -1354466595: goto L68;
            case -1263948740: goto L64;
            case -1102672091: goto L60;
            case 475910905: goto L56;
            case 1312628413: goto L52;
            default: goto L50;
        };
    L50:
        r8 = -1;
    L70:
        switch(r8) {
            case 0: goto L75;
            case 1: goto L74;
            case 2: goto L73;
            case 3: goto L72;
            case 4: goto L73;
            default: goto L76;
        };
    L72:
        r7.setInterpolator(new AccelerateDecelerateInterpolator());
        goto L76
    L73:
        r7.setInterpolator(new LinearInterpolator());
        goto L76
    L74:
        r7.setInterpolator(new DecelerateInterpolator());
        goto L76
    L75:
        r7.setInterpolator(new AccelerateInterpolator());
    L76:
        r3.add(r7);
        goto L9
    L52:
        if (r11.equals(CookieSpecs.STANDARD) == false) goto L91;
        r8 = 4;
        goto L70
    L91:
        r8 = -1;
        goto L70
    L56:
        if (r11.equals("accelerateDecelerate") == false) goto L92;
        r8 = 3;
        goto L70
    L92:
        r8 = -1;
        goto L70
    L60:
        if (r11.equals("linear") == false) goto L93;
        r8 = 2;
        goto L70
    L93:
        r8 = -1;
        goto L70
    L64:
        if (r11.equals("decelerate") == false) goto L94;
        r8 = 1;
        goto L70
    L94:
        r8 = -1;
        goto L70
    L68:
        if (r11.equals("accelerate") == true) goto L70;
        r8 = -1;
        goto L70
    L36:
        r7.setRepeatMode(1);
        goto L38
    L26:
        r7.setRepeatCount((int) r6.nf());
        goto L28
    L22:
        r7.setFloatValues(new float[]{r6.wc(), r6.no()});
        goto L23
    L16:
        if (TextUtils.equals(r6.jdl(), "translateY") == false) goto L18;
        r7.setPropertyName("translationY");
        goto L19
    L18:
        r7.setPropertyName(r6.jdl());
        goto L19
    L78:
        if (this.nf.sh() == 0) goto L80;
        this.lej.setDuration(this.nf.sh());
    L80:
        this.lej.setStartDelay(this.nf.jdl());
        if (TextUtils.equals(this.nf.qam(), "sequentially") == false) goto L83;
        this.lej.playSequentially(r3);
    L84:
        this.lej.start();
        return;
    L83:
        this.lej.playTogether(r3);
        goto L84
    }

    public void qam(Canvas r5, IAnimation r6) {
    L8:
        th = move-exception;
        Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        return;
    L3:
        if (r6.getRipple() != 0.0f) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.no) == true) goto L15;
        this.qam.setColor(com.bytedance.adsdk.ugeno.qgq.qam.qam(this.no));     // Catch: Throwable -> L8
        this.qam.setAlpha(90);     // Catch: Throwable -> L8
        ((ViewGroup) this.sh.getParent()).setClipChildren(true);     // Catch: Throwable -> L8
        int r3 = this.jdl;     // Catch: Throwable -> L8
        int r4 = this.wc;     // Catch: Throwable -> L8
        r5.drawCircle(r3, r4, (Math.min(r3, r4) * 2) * r6.getRipple(), this.qam);     // Catch: Throwable -> L8
        return;
    }

    public void qam(int r3, int r4) {
        this.jdl = r3 / 2;
        this.wc = r4 / 2;
    }
}
