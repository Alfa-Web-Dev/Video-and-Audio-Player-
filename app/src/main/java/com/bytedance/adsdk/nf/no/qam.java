package com.bytedance.adsdk.nf.no;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.nf.no;

/* JADX INFO: loaded from: classes2.dex */
public class qam<T> {
    private int cd;
    private float dvi;
    public final Interpolator jdl;
    public final Interpolator lej;
    private int mug;
    public T nf;
    private final no nih;
    public Float no;
    private float oe;
    public final T qam;
    public PointF qgq;
    private float qi;
    private float rmk;
    public final Interpolator sh;
    public final float wc;
    public PointF xi;

    public qam(no r3, T r4, T r5, Interpolator r6, float r7, Float r8) {
        this.dvi = -3987645.8f;
        this.oe = -3987645.8f;
        this.mug = 784923401;
        this.cd = 784923401;
        this.qi = Float.MIN_VALUE;
        this.rmk = Float.MIN_VALUE;
        this.qgq = null;
        this.xi = null;
        this.nih = r3;
        this.qam = r4;
        this.nf = r5;
        this.lej = r6;
        this.sh = null;
        this.jdl = null;
        this.wc = r7;
        this.no = r8;
    }

    public boolean jdl() {
        if (this.lej == null) goto L5;
        return false;
    L5:
        if (this.sh == null) goto L7;
        return false;
    L7:
        if (this.jdl != null) goto L13;
        return true;
    L13:
        return false;
    }

    public float lej() {
        no r3 = this.nih;
        if (r3 != null) goto L7;
        return 0.0f;
    L7:
        if (this.qi != Float.MIN_VALUE) goto L10;
        this.qi = (this.wc - r3.wc()) / this.nih.xp();
    L10:
        return this.qi;
    }

    public float no() {
        if (this.oe != (-3987645.8f)) goto L6;
        this.oe = ((Float) this.nf).floatValue();
    L6:
        return this.oe;
    }

    public qam<T> qam(T r3, T r4) {
        return new qam(r3, r4);
    }

    public int qgq() {
        if (this.mug != 784923401) goto L6;
        this.mug = ((Integer) this.qam).intValue();
    L6:
        return this.mug;
    }

    public float sh() {
        if (this.nih != null) goto L6;
        return 1.0f;
    L6:
        if (this.rmk != Float.MIN_VALUE) goto L12;
        if (this.no != null) goto L10;
        this.rmk = 1.0f;
        goto L12
    L10:
        this.rmk = lej() + ((this.no.floatValue() - this.wc) / this.nih.xp());
    L12:
        return this.rmk;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.qam + ", endValue=" + this.nf + ", startFrame=" + this.wc + ", endFrame=" + this.no + ", interpolator=" + this.lej + '}';
    }

    public float wc() {
        if (this.dvi != (-3987645.8f)) goto L6;
        this.dvi = ((Float) this.qam).floatValue();
    L6:
        return this.dvi;
    }

    public int xi() {
        if (this.cd != 784923401) goto L6;
        this.cd = ((Integer) this.nf).intValue();
    L6:
        return this.cd;
    }

    public boolean qam(float r3) {
        if (r3 >= lej()) goto L5;
        return false;
    L5:
        if (r3 >= sh()) goto L10;
        return true;
    L10:
        return false;
    }

    public qam(no r3, T r4, T r5, Interpolator r6, Interpolator r7, float r8, Float r9) {
        this.dvi = -3987645.8f;
        this.oe = -3987645.8f;
        this.mug = 784923401;
        this.cd = 784923401;
        this.qi = Float.MIN_VALUE;
        this.rmk = Float.MIN_VALUE;
        this.qgq = null;
        this.xi = null;
        this.nih = r3;
        this.qam = r4;
        this.nf = r5;
        this.lej = null;
        this.sh = r6;
        this.jdl = r7;
        this.wc = r8;
        this.no = r9;
    }

    protected qam(no r3, T r4, T r5, Interpolator r6, Interpolator r7, Interpolator r8, float r9, Float r10) {
        this.dvi = -3987645.8f;
        this.oe = -3987645.8f;
        this.mug = 784923401;
        this.cd = 784923401;
        this.qi = Float.MIN_VALUE;
        this.rmk = Float.MIN_VALUE;
        this.qgq = null;
        this.xi = null;
        this.nih = r3;
        this.qam = r4;
        this.nf = r5;
        this.lej = r6;
        this.sh = r7;
        this.jdl = r8;
        this.wc = r9;
        this.no = r10;
    }

    public qam(T r3) {
        this.dvi = -3987645.8f;
        this.oe = -3987645.8f;
        this.mug = 784923401;
        this.cd = 784923401;
        this.qi = Float.MIN_VALUE;
        this.rmk = Float.MIN_VALUE;
        this.qgq = null;
        this.xi = null;
        this.nih = null;
        this.qam = r3;
        this.nf = r3;
        this.lej = null;
        this.sh = null;
        this.jdl = null;
        this.wc = Float.MIN_VALUE;
        this.no = Float.valueOf(Float.MAX_VALUE);
    }

    private qam(T r3, T r4) {
        this.dvi = -3987645.8f;
        this.oe = -3987645.8f;
        this.mug = 784923401;
        this.cd = 784923401;
        this.qi = Float.MIN_VALUE;
        this.rmk = Float.MIN_VALUE;
        this.qgq = null;
        this.xi = null;
        this.nih = null;
        this.qam = r3;
        this.nf = r4;
        this.lej = null;
        this.sh = null;
        this.jdl = null;
        this.wc = Float.MIN_VALUE;
        this.no = Float.valueOf(Float.MAX_VALUE);
    }
}
