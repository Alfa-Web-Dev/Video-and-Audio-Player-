package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class vpf {
    private boolean dvi;
    private float jdl;
    private boolean lej;
    private final boolean nf;
    private final View.OnTouchListener nih;
    private int no;
    private final qam qam;
    private boolean qgq;
    private float sh;
    private int wc;
    private boolean xi;

    public interface qam {
        boolean as();

        void qam(View r3, boolean r4);
    }

    public vpf(qam r3) {
        this.nf = false;
        this.lej = false;
        this.qgq = true;
        this.xi = false;
        this.nih = new AnonymousClass1(this);
        this.qam = r3;
    }

    static /* synthetic */ boolean jdl(vpf r3) {
        return r3.qgq;
    }

    static /* synthetic */ int lej(vpf r3) {
        return r3.wc;
    }

    static /* synthetic */ float nf(vpf r3, float r4) {
        r3.jdl = r4;
        return r4;
    }

    static /* synthetic */ float qam(vpf r3, float r4) {
        r3.sh = r4;
        return r4;
    }

    static /* synthetic */ int sh(vpf r3) {
        return r3.no;
    }

    static /* synthetic */ boolean lej(vpf r3, boolean r4) {
        r3.xi = r4;
        return r4;
    }

    static /* synthetic */ int nf(vpf r3, int r4) {
        r3.no = r4;
        return r4;
    }

    static /* synthetic */ int qam(vpf r3, int r4) {
        r3.wc = r4;
        return r4;
    }

    static /* synthetic */ boolean nf(vpf r3) {
        return r3.lej;
    }

    static /* synthetic */ qam qam(vpf r3) {
        return r3.qam;
    }

    static /* synthetic */ boolean nf(vpf r3, boolean r4) {
        r3.qgq = r4;
        return r4;
    }

    static /* synthetic */ boolean qam(vpf r3, MotionEvent r4) {
        return r3.qam(r4);
    }

    static /* synthetic */ boolean qam(vpf r3, boolean r4) {
        r3.dvi = r4;
        return r4;
    }

    public void qam(View r3) {
        if (r3 == null) goto L5;
        r3.setOnTouchListener(this.nih);
        return;
    }

    public void qam(boolean r3) {
        this.lej = r3;
    }

    private boolean qam(MotionEvent r7) {
        if (r7.getActionMasked() != 0) goto L16;
        int r3 = yfq.sh(com.bytedance.sdk.openadsdk.core.xp.qam().getApplicationContext());
        int r4 = yfq.wc(com.bytedance.sdk.openadsdk.core.xp.qam().getApplicationContext());
        float r5 = r7.getRawX();
        float r8 = r7.getRawY();
        float r6 = r3;
        if (r5 > (r6 * 0.01f)) goto L7;
        return true;
    L7:
        if (r5 >= (r6 * 0.99f)) goto L17;
        float r9 = r4;
        if (r8 > (0.01f * r9)) goto L11;
        return true;
    L11:
        if (r8 >= (r9 * 0.99f)) goto L19;
        return false;
    L19:
        return true;
    L17:
        return true;
    L16:
        return false;
    }
}
