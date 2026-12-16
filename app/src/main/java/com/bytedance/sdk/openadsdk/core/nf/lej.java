package com.bytedance.sdk.openadsdk.core.nf;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import com.bytedance.sdk.openadsdk.core.xp;

/* JADX INFO: loaded from: classes3.dex */
public abstract class lej implements View.OnClickListener, View.OnTouchListener {
    protected static int xg = 8;
    protected float as;
    protected float ev;
    protected View fko;
    protected long gow;
    protected int hvj;
    private long jdl;
    protected float jgs;
    public SparseArray<qam> kk;
    private float lej;
    private float nf;
    private int no;
    private float qam;
    private float sh;
    protected long sks;
    protected boolean ssv;
    protected int szh;
    protected float vpf;
    private int wc;
    protected int xb;

    public static class qam {
        public double lej;
        public double nf;
        public int qam;
        public long sh;

        public qam(int r3, double r4, double r5, long r6) {
            this.qam = r3;
            this.nf = r4;
            this.lej = r5;
            this.sh = r6;
        }
    }

    static {
        if (xp.qam() == null) goto L6;
        xg = xp.nf();
        return;
    }

    public lej() {
        this.vpf = -1.0f;
        this.jgs = -1.0f;
        this.ev = -1.0f;
        this.as = -1.0f;
        this.sks = -1;
        this.gow = -1;
        this.szh = -1;
        this.xb = BackupConstant.UNFINISHED_FAIL_CODE;
        this.hvj = -1;
        this.ssv = true;
        this.kk = new SparseArray();
        this.qam = 0.0f;
        this.nf = 0.0f;
        this.lej = 0.0f;
        this.sh = 0.0f;
        this.jdl = 0;
        this.wc = 0;
        this.no = 0;
    }

    private boolean qam(View r7, Point r8) {
        if ((r7 instanceof ViewGroup) == false) goto L25;
        ViewGroup r3 = (ViewGroup) r7;
        int r4 = 0;
    L6:
        if (r4 >= r3.getChildCount()) goto L25;
        View r5 = r3.getChildAt(r4);
        if (nf.lej(r5) == true) goto L9;
        if (qam(r5, r8) == true) goto L23;
        r4 = r4 + 1;
        goto L6
    L23:
        return true;
    L9:
        int[] r6 = new int[2];
        r5.getLocationOnScreen(r6);
        if (r7.isShown() == false) goto L20;
        int r9 = r8.x;
        int r10 = r6[0];
        if (r9 < r10) goto L20;
        if (r9 > (r10 + r5.getWidth())) goto L20;
        int r11 = r8.y;
        int r12 = r6[1];
        if (r11 < r12) goto L20;
        if (r11 > (r12 + r5.getHeight())) goto L20;
        return true;
    L20:
        return false;
    L25:
        return false;
    }

    public boolean no() {
        return this.ssv;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r10) {
        if (com.bytedance.sdk.openadsdk.core.settings.no.qam() == true) goto L5;
        return;
    L5:
        qam(r10, this.ssv);
        qam(r10, this.vpf, this.jgs, this.ev, this.as, this.kk, this.ssv);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r11, MotionEvent r12) {
        this.xb = r12.getDeviceId();
        this.szh = r12.getToolType(0);
        this.hvj = r12.getSource();
        int r3 = r12.getActionMasked();
        int r4 = 1;
        if (r3 == 0) goto L37;
        int r5 = 3;
        if (r3 != 1) goto L7;
        this.ev = r12.getRawX();
        this.as = r12.getRawY();
        this.gow = System.currentTimeMillis();
        if (Math.abs(this.ev - this.wc) < xg) goto L28;
    L29:
        this.ssv = false;
    L30:
        Point r6 = new Point((int) this.ev, (int) this.as);
        if (r11 != null) goto L33;
    L10:
        r4 = r5;
    L38:
        this.kk.put(r12.getActionMasked(), new qam(r4, r12.getSize(), r12.getPressure(), System.currentTimeMillis()));
        return false;
    L33:
        if (nf.lej(r11) == true) goto L10;
        if (qam((View) r11.getParent(), r6) == false) goto L10;
        return true;
    L28:
        if (Math.abs(this.as - this.no) < xg) goto L30;
    L7:
        if (r3 == 2) goto L12;
        if (r3 == 3) goto L11;
        r5 = -1;
        goto L10
    L11:
        r5 = 4;
        goto L10
    L12:
        this.lej += Math.abs(r12.getX() - this.qam);
        this.sh += Math.abs(r12.getY() - this.nf);
        this.qam = r12.getX();
        this.nf = r12.getY();
        if ((System.currentTimeMillis() - this.jdl) <= 200) goto L19;
        float r7 = this.lej;
        int r8 = xg;
        if (r7 <= r8) goto L17;
    L20:
        this.ev = r12.getRawX();
        this.as = r12.getRawY();
        if (Math.abs(this.ev - this.wc) < xg) goto L23;
    L24:
        this.ssv = false;
        goto L38
    L23:
        if (Math.abs(this.as - this.no) < xg) goto L38;
    L17:
        if (this.sh > r8) goto L20;
    L19:
        r4 = 2;
        goto L20
    L37:
        this.wc = (int) r12.getRawX();
        this.no = (int) r12.getRawY();
        this.vpf = r12.getRawX();
        this.jgs = r12.getRawY();
        this.sks = System.currentTimeMillis();
        this.szh = r12.getToolType(0);
        this.xb = r12.getDeviceId();
        this.hvj = r12.getSource();
        this.lej = 0.0f;
        this.sh = 0.0f;
        this.jdl = System.currentTimeMillis();
        this.ssv = true;
        this.fko = r11;
        com.bytedance.sdk.openadsdk.core.dvi.lej.qam(r12);
        this.qam = r12.getX();
        this.nf = r12.getY();
        r4 = 0;
        goto L38
    }

    protected abstract void qam(View r3, float r4, float r5, float r6, float r7, SparseArray<qam> r8, boolean r9);

    protected abstract void qam(View r3, boolean r4);
}
