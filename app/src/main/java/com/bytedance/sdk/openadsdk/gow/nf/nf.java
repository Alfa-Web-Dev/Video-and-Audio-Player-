package com.bytedance.sdk.openadsdk.gow.nf;

import android.view.View;
import androidx.core.view.InputDeviceCompat;
import com.bytedance.sdk.openadsdk.core.model.as;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public abstract class nf {
    private final AtomicBoolean jdl;
    protected final AtomicBoolean lej;
    protected as nf;
    private final int no;
    protected WeakReference<View> qam;
    private final Integer qgq;
    private final AtomicLong sh;
    private final jdl.qam wc;
    private volatile boolean xi;

    public nf(Integer r3, View r4, as r5, int r6, jdl.qam r7) {
        this.qgq = r3;
        this.no = r6;
        this.nf = r5;
        this.wc = r7;
        this.xi = false;
        qam(r4);
        this.lej = new AtomicBoolean(false);
        this.sh = new AtomicLong(-1);
        this.jdl = new AtomicBoolean(false);
    }

    public static nf qam(boolean r3, Integer r4, View r5, as r6, jdl.qam r7) {
        if (r3 == false) goto L6;
        return new qgq(r4, r5, r6, r7);
    L6:
        return new lej(r4, r5, r6, r7);
    }

    public Integer dvi() {
        return this.qgq;
    }

    protected qam jdl() {
        WeakReference<View> r3 = this.qam;
        if (r3 == null) goto L5;
        View r4 = r3.get();
        if (r4 != null) goto L11;
        return new qam(0, 0, 0.0f);
    L11:
        return new qam(r4.getWidth(), r4.getHeight(), r4.getAlpha());
    L5:
        return new qam(-1, -1, -1.0f);
    }

    protected abstract boolean lej();

    public void mug() {
        this.lej.set(false);
        qgq();
    }

    public int nf() {
        if (xi() == false) goto L5;
        return 1;
    L5:
        WeakReference<View> r3 = this.qam;
        if (r3 == null) goto L8;
        View r4 = r3.get();
    L10:
        if (r4 != null) goto L12;
    L25:
        return 3;
    L12:
        if (this.xi == true) goto L25;
        if (dvi().equals(r4.getTag(InputDeviceCompat.SOURCE_HDMI)) == true) goto L19;
        nih();
        jdl.nf(dvi());
        return 3;
    L19:
        if (dvi().equals(r4.getTag(InputDeviceCompat.SOURCE_HDMI)) == true) goto L21;
        return 2;
    L21:
        if (lej() == false) goto L26;
        return 1;
    L26:
        return 2;
    L8:
        r4 = null;
        goto L10
    }

    protected abstract void nf(int r3);

    public void nih() {
        this.xi = true;
        no.nf(this);
    }

    public void no() {
        if (xi() == false) goto L6;
        return;
    L6:
        if (this.lej.get() == true) goto L10;
        qgq();
        return;
    L10:
        if (this.sh.compareAndSet(-1, System.currentTimeMillis()) == false) goto L13;
        return;
    L13:
        if ((System.currentTimeMillis() - this.sh.get()) < this.no) goto L16;
        sh();
        return;
    }

    public boolean oe() {
        return this.lej.get();
    }

    public void qgq() {
        this.sh.set(-1);
    }

    protected void sh() {
        if (this.jdl.compareAndSet(false, true) == false) goto L6;
        sh.qam(this.nf, jdl(), this.wc);
        return;
    }

    public abstract int wc();

    public boolean xi() {
        return this.jdl.get();
    }

    public void qam() {
        if (this.lej.compareAndSet(false, true) == false) goto L6;
        no.qam(this);
        return;
    }

    public void qam(int r3) {
        if (r3 != 4) goto L7;
        qam();
        return;
    L7:
        if (r3 != 8) goto L11;
        mug();
        return;
    L11:
        if (r3 != 9) goto L14;
        sh();
        return;
    L14:
        nf(r3);
    }

    public void qam(View r3) {
        if (r3 == null) goto L4;
        r3.setTag(InputDeviceCompat.SOURCE_HDMI, dvi());
    L4:
        this.qam = new WeakReference(r3);
    }
}
