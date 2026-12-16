package com.bytedance.adsdk.nf.wc;

import android.view.Choreographer;
import com.bytedance.adsdk.nf.no;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends qam implements Choreographer.FrameCallback {
    private boolean dvi;
    private float jdl;
    private boolean lej;
    private float nf;
    private no nih;
    private int no;
    protected boolean qam;
    private float qgq;
    private long sh;
    private float wc;
    private float xi;

    public lej() {
        this.nf = 1.0f;
        this.lej = false;
        this.sh = 0;
        this.jdl = 0.0f;
        this.wc = 0.0f;
        this.no = 0;
        this.qgq = -2.1474836E9f;
        this.xi = 2.1474836E9f;
        this.qam = false;
        this.dvi = false;
    }

    private float bb() {
        no r3 = this.nih;
        if (r3 != null) goto L7;
        return Float.MAX_VALUE;
    L7:
        return (1.0E9f / r3.oe()) / Math.abs(this.nf);
    }

    private void jgs() {
        if (this.nih == null) goto L12;
        float r3 = this.wc;
        if (r3 < this.qgq) goto L11;
        if (r3 > this.xi) goto L11;
        return;
    L11:
        throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", new Object[]{Float.valueOf(this.qgq), Float.valueOf(this.xi), Float.valueOf(this.wc)}));
    }

    private boolean vpf() {
        if (nih() >= 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        nf();
        qz();
    }

    public void cd() {
        this.qam = true;
        xp();
        this.sh = 0;
        if (vpf() == false) goto L8;
        if (no() != qi()) goto L8;
        qam(rmk());
    L12:
        jdl();
        return;
    L8:
        if (vpf() == true) goto L12;
        if (no() != rmk()) goto L12;
        qam(qi());
        goto L12
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r7) {
        xp();
        if (this.nih != null) goto L5;
        return;
    L5:
        if (isRunning() == false) goto L44;
        com.bytedance.adsdk.nf.jdl.qam("LottieValueAnimator#doFrame");
        long r3 = this.sh;
        long r4 = 0;
        if (r3 == 0) goto L11;
        r4 = r7 - r3;
    L11:
        float r5 = r4 / bb();
        float r6 = this.jdl;
        if (vpf() == false) goto L14;
        r5 = -r5;
    L14:
        float r8 = r6 + r5;
        boolean r9 = jdl.lej(r8, qi(), rmk());
        float r10 = this.jdl;
        float r11 = jdl.nf(r8, qi(), rmk());
        this.jdl = r11;
        if (this.dvi == false) goto L17;
        r11 = (float) Math.floor(r11);
    L17:
        this.wc = r11;
        this.sh = r7;
        if (this.dvi == true) goto L20;
    L21:
        lej();
    L22:
        if (r9 == false) goto L24;
    L41:
        jgs();
        com.bytedance.adsdk.nf.jdl.nf("LottieValueAnimator#doFrame");
        return;
    L24:
        if (getRepeatCount() != (-1)) goto L26;
    L32:
        qam();
        this.no++;
        if (getRepeatMode() != 2) goto L36;
        this.lej = !this.lej;
        xi();
    L40:
        this.sh = r7;
        goto L41
    L36:
        if (vpf() == false) goto L38;
        float r12 = rmk();
    L39:
        this.jdl = r12;
        this.wc = r12;
        goto L40
    L38:
        r12 = qi();
        goto L39
    L26:
        if (this.no < getRepeatCount()) goto L32;
        if (this.nf >= 0.0f) goto L30;
        float r13 = qi();
    L31:
        this.jdl = r13;
        this.wc = r13;
        qz();
        nf(vpf());
        goto L41
    L30:
        r13 = rmk();
        goto L31
    L20:
        if (this.jdl == r10) goto L22;
    }

    public void dvi() {
        this.qam = true;
        qam(vpf());
        if (vpf() == false) goto L5;
        float r3 = rmk();
    L6:
        qam((int) r3);
        this.sh = 0;
        this.no = 0;
        xp();
        return;
    L5:
        r3 = qi();
        goto L6
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        if (this.nih != null) goto L7;
        return 0.0f;
    L7:
        if (vpf() == false) goto L11;
        float r3 = rmk() - this.wc;
        float r4 = rmk();
        float r5 = qi();
    L10:
        return r3 / (r4 - r5);
    L11:
        r3 = this.wc - qi();
        r4 = rmk();
        r5 = qi();
        goto L10
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(wc());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        no r3 = this.nih;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return (long) r3.jdl();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.qam;
    }

    public void lej(boolean r3) {
        this.dvi = r3;
    }

    public void mug() {
        qz();
        sh();
    }

    public void nf(float r3) {
        qam(this.qgq, r3);
    }

    public float nih() {
        return this.nf;
    }

    public float no() {
        return this.wc;
    }

    public void oe() {
        qz();
        nf(vpf());
    }

    public void qam(no r3) {
        if (this.nih != null) goto L5;
        boolean r4 = true;
    L6:
        this.nih = r3;
        if (r4 == false) goto L9;
        qam(Math.max(this.qgq, r3.wc()), Math.min(this.xi, r3.no()));
    L10:
        float r5 = this.wc;
        this.wc = 0.0f;
        this.jdl = 0.0f;
        qam((int) r5);
        lej();
        return;
    L9:
        qam((int) r3.wc(), (int) r3.no());
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    public void qgq() {
        this.nih = null;
        this.qgq = -2.1474836E9f;
        this.xi = 2.1474836E9f;
    }

    public float qi() {
        no r3 = this.nih;
        if (r3 != null) goto L6;
        return 0.0f;
    L6:
        float r4 = this.qgq;
        if (r4 == (-2.1474836E9f)) goto L9;
        return r4;
    L9:
        return r3.wc();
    }

    protected void qz() {
        sh(true);
    }

    public float rmk() {
        no r3 = this.nih;
        if (r3 != null) goto L6;
        return 0.0f;
    L6:
        float r4 = this.xi;
        if (r4 == 2.1474836E9f) goto L9;
        return r4;
    L9:
        return r3.no();
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int r3) {
        super.setRepeatMode(r3);
        if (r3 != 2) goto L5;
        return;
    L5:
        if (this.lej == false) goto L9;
        this.lej = false;
        xi();
        return;
    }

    protected void sh(boolean r3) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (r3 == false) goto L6;
        this.qam = false;
        return;
    }

    public float wc() {
        no r3 = this.nih;
        if (r3 != null) goto L7;
        return 0.0f;
    L7:
        return (this.wc - r3.wc()) / (this.nih.no() - this.nih.wc());
    }

    public void xi() {
        lej(-nih());
    }

    protected void xp() {
        if (isRunning() == false) goto L6;
        sh(false);
        Choreographer.getInstance().postFrameCallback(this);
        return;
    }

    public void lej(float r3) {
        this.nf = r3;
    }

    @Override // com.bytedance.adsdk.nf.wc.qam
    void nf() {
        super.nf();
        nf(vpf());
    }

    public void qam(float r3) {
        if (this.jdl != r3) goto L5;
        return;
    L5:
        float r4 = jdl.nf(r3, qi(), rmk());
        this.jdl = r4;
        if (this.dvi == false) goto L8;
        r4 = (float) Math.floor(r4);
    L8:
        this.wc = r4;
        this.sh = 0;
        lej();
    }

    public void qam(int r3) {
        qam(r3, (int) this.xi);
    }

    public void qam(float r3, float r4) {
        if (r3 > r4) goto L21;
        no r5 = this.nih;
        if (r5 != null) goto L7;
        float r6 = -3.4028235E38f;
    L8:
        no r7 = this.nih;
        if (r7 != null) goto L11;
        float r8 = Float.MAX_VALUE;
    L12:
        float r9 = jdl.nf(r3, r6, r8);
        float r10 = jdl.nf(r4, r6, r8);
        if (r9 == this.qgq) goto L15;
    L18:
        this.qgq = r9;
        this.xi = r10;
        qam((int) jdl.nf(this.wc, r9, r10));
        return;
    L15:
        if (r10 != this.xi) goto L18;
        return;
    L11:
        r8 = r7.no();
        goto L12
    L7:
        r6 = r5.wc();
        goto L8
    L21:
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", new Object[]{Float.valueOf(r3), Float.valueOf(r4)}));
    }
}
