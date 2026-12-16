package com.bytedance.adsdk.nf.qam.nf;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qam<K, A> {
    private final lej<K> jdl;
    protected com.bytedance.adsdk.nf.no.nf<A> lej;
    protected float nf;
    private float no;
    final List<InterfaceC0035qam> qam;
    private float qgq;
    private boolean sh;
    private A wc;

    /* JADX INFO: renamed from: com.bytedance.adsdk.nf.qam.nf.qam$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class jdl<T> implements lej<T> {
        private float nf;
        private final com.bytedance.adsdk.nf.no.qam<T> qam;

        jdl(List<? extends com.bytedance.adsdk.nf.no.qam<T>> r3) {
            this.nf = -1.0f;
            this.qam = r3.get(0);
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public float lej() {
            return this.qam.lej();
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public com.bytedance.adsdk.nf.no.qam<T> nf() {
            return this.qam;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean qam() {
            return false;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public float sh() {
            return this.qam.sh();
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean nf(float r3) {
            if (this.nf != r3) goto L6;
            return true;
        L6:
            this.nf = r3;
            return false;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean qam(float r3) {
            if (this.qam.jdl() == true) goto L6;
            return true;
        L6:
            return false;
        }
    }

    private interface lej<T> {
        float lej();

        com.bytedance.adsdk.nf.no.qam<T> nf();

        boolean nf(float r3);

        boolean qam();

        boolean qam(float r3);

        float sh();
    }

    private static final class nf<T> implements lej<T> {
        private nf() {
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public float lej() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public com.bytedance.adsdk.nf.no.qam<T> nf() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean qam() {
            return true;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public float sh() {
            return 1.0f;
        }

        /* synthetic */ nf(AnonymousClass1 r3) {
            this();
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean nf(float r3) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean qam(float r3) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.nf.qam.nf.qam$qam, reason: collision with other inner class name */
    public interface InterfaceC0035qam {
        void qam();
    }

    private static final class sh<T> implements lej<T> {
        private com.bytedance.adsdk.nf.no.qam<T> lej;
        private com.bytedance.adsdk.nf.no.qam<T> nf;
        private final List<? extends com.bytedance.adsdk.nf.no.qam<T>> qam;
        private float sh;

        sh(List<? extends com.bytedance.adsdk.nf.no.qam<T>> r3) {
            this.lej = null;
            this.sh = -1.0f;
            this.qam = r3;
            this.nf = lej(0.0f);
        }

        private com.bytedance.adsdk.nf.no.qam<T> lej(float r4) {
            List<? extends com.bytedance.adsdk.nf.no.qam<T>> r3 = this.qam;
            com.bytedance.adsdk.nf.no.qam<T> r5 = r3.get(r3.size() - 1);
            if (r4 < r5.lej()) goto L5;
            return r5;
        L5:
            int r6 = this.qam.size() - 2;
        L6:
            if (r6 <= 0) goto L14;
            com.bytedance.adsdk.nf.no.qam<T> r7 = this.qam.get(r6);
            if (this.nf == r7) goto L12;
            if (r7.qam(r4) == false) goto L12;
            return r7;
        L12:
            r6 = r6 - 1;
            goto L6
        L14:
            return this.qam.get(0);
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public com.bytedance.adsdk.nf.no.qam<T> nf() {
            return this.nf;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean qam() {
            return false;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public float sh() {
            List<? extends com.bytedance.adsdk.nf.no.qam<T>> r3 = this.qam;
            return r3.get(r3.size() - 1).sh();
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean nf(float r3) {
            com.bytedance.adsdk.nf.no.qam<T> r4 = this.lej;
            com.bytedance.adsdk.nf.no.qam<T> r5 = this.nf;
            if (r4 == r5) goto L5;
        L8:
            this.lej = r5;
            this.sh = r3;
            return false;
        L5:
            if (this.sh != r3) goto L8;
            return true;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public boolean qam(float r3) {
            if (this.nf.qam(r3) == true) goto L5;
            this.nf = lej(r3);
            return true;
        L5:
            if (this.nf.jdl() == true) goto L7;
            return true;
        L7:
            return false;
        }

        @Override // com.bytedance.adsdk.nf.qam.nf.qam.lej
        public float lej() {
            return this.qam.get(0).lej();
        }
    }

    qam(List<? extends com.bytedance.adsdk.nf.no.qam<K>> r3) {
        this.qam = new ArrayList(1);
        this.sh = false;
        this.nf = 0.0f;
        this.wc = null;
        this.no = -1.0f;
        this.qgq = -1.0f;
        this.jdl = qam(r3);
    }

    private float xi() {
        if (this.no != (-1.0f)) goto L6;
        this.no = this.jdl.lej();
    L6:
        return this.no;
    }

    protected float jdl() {
        com.bytedance.adsdk.nf.no.qam<K> r3 = lej();
        if (r3 != null) goto L5;
        return 0.0f;
    L5:
        if (r3.jdl() == false) goto L8;
        return 0.0f;
    L8:
        return r3.lej.getInterpolation(sh());
    }

    protected com.bytedance.adsdk.nf.no.qam<K> lej() {
        com.bytedance.adsdk.nf.jdl.qam("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.nf.no.qam<K> r3 = this.jdl.nf();
        com.bytedance.adsdk.nf.jdl.nf("BaseKeyframeAnimation#getCurrentKeyframe");
        return r3;
    }

    public void nf() {
        int r3 = 0;
    L4:
        if (r3 >= this.qam.size()) goto L6;
        this.qam.get(r3).qam();
        r3 = r3 + 1;
        goto L4
    }

    public A no() {
        float r3 = sh();
        if (this.lej == null) goto L5;
    L8:
        com.bytedance.adsdk.nf.no.qam<K> r4 = lej();
        Interpolator r5 = r4.sh;
        if (r5 != null) goto L11;
    L13:
        A r6 = qam(r4, jdl());
    L14:
        this.wc = r6;
        return r6;
    L11:
        if (r4.jdl == null) goto L13;
        r6 = qam(r4, r3, r5.getInterpolation(r3), r4.jdl.getInterpolation(r3));
        goto L14
    L5:
        if (this.jdl.nf(r3) == false) goto L8;
        return this.wc;
    }

    abstract A qam(com.bytedance.adsdk.nf.no.qam<K> r3, float r4);

    public void qam() {
        this.sh = true;
    }

    public float qgq() {
        return this.nf;
    }

    float sh() {
        if (this.sh == false) goto L5;
        return 0.0f;
    L5:
        com.bytedance.adsdk.nf.no.qam<K> r3 = lej();
        if (r3.jdl() == false) goto L9;
        return 0.0f;
    L9:
        return (this.nf - r3.lej()) / (r3.sh() - r3.lej());
    }

    float wc() {
        if (this.qgq != (-1.0f)) goto L6;
        this.qgq = this.jdl.sh();
    L6:
        return this.qgq;
    }

    public void qam(InterfaceC0035qam r3) {
        this.qam.add(r3);
    }

    public void qam(float r3) {
        if (this.jdl.qam() == false) goto L6;
        return;
    L6:
        if (r3 >= xi()) goto L9;
        r3 = xi();
    L12:
        if (r3 == this.nf) goto L20;
        this.nf = r3;
        if (this.jdl.qam(r3) == false) goto L18;
        nf();
        return;
    L18:
        return;
    L20:
        return;
    L9:
        if (r3 <= wc()) goto L12;
        r3 = wc();
        goto L12
    }

    protected A qam(com.bytedance.adsdk.nf.no.qam<K> r3, float r4, float r5, float r6) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> lej<T> qam(List<? extends com.bytedance.adsdk.nf.no.qam<T>> r3) {
        if (r3.isEmpty() == false) goto L7;
        return new nf(null);
    L7:
        if (r3.size() != 1) goto L11;
        return new jdl(r3);
    L11:
        return new sh(r3);
    }
}
