package com.bytedance.sdk.component.wc.nf.lej;

import android.content.Context;
import com.bytedance.sdk.component.wc.jgs;
import com.bytedance.sdk.component.wc.mug;
import com.bytedance.sdk.component.wc.oe;
import com.bytedance.sdk.component.wc.qz;
import com.bytedance.sdk.component.wc.vpf;
import com.bytedance.sdk.component.wc.xp;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class jdl implements mug {
    private qz jdl;
    private com.bytedance.sdk.component.wc.sh lej;
    private ExecutorService nf;
    private boolean nih;
    private com.bytedance.sdk.component.wc.nf no;
    private oe qam;
    private vpf qgq;
    private xp sh;
    private com.bytedance.sdk.component.wc.lej wc;
    private jgs xi;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wc.nf.lej.jdl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class qam {
        private qz jdl;
        private com.bytedance.sdk.component.wc.sh lej;
        private ExecutorService nf;
        private boolean nih;
        private com.bytedance.sdk.component.wc.nf no;
        private oe qam;
        private vpf qgq;
        private xp sh;
        private com.bytedance.sdk.component.wc.lej wc;
        private jgs xi;

        public qam() {
        }

        static /* synthetic */ qz jdl(qam r3) {
            return r3.jdl;
        }

        static /* synthetic */ com.bytedance.sdk.component.wc.sh lej(qam r3) {
            return r3.lej;
        }

        static /* synthetic */ ExecutorService nf(qam r3) {
            return r3.nf;
        }

        static /* synthetic */ boolean nih(qam r3) {
            return r3.nih;
        }

        static /* synthetic */ com.bytedance.sdk.component.wc.nf no(qam r3) {
            return r3.no;
        }

        static /* synthetic */ oe qam(qam r3) {
            return r3.qam;
        }

        static /* synthetic */ vpf qgq(qam r3) {
            return r3.qgq;
        }

        static /* synthetic */ xp sh(qam r3) {
            return r3.sh;
        }

        static /* synthetic */ com.bytedance.sdk.component.wc.lej wc(qam r3) {
            return r3.wc;
        }

        static /* synthetic */ jgs xi(qam r3) {
            return r3.xi;
        }

        public qam qam(com.bytedance.sdk.component.wc.nf r3) {
            this.no = r3;
            return this;
        }

        public qam qam(boolean r3) {
            this.nih = r3;
            return this;
        }

        public qam qam(jgs r3) {
            this.xi = r3;
            return this;
        }

        public qam qam(vpf r3) {
            this.qgq = r3;
            return this;
        }

        public qam qam(com.bytedance.sdk.component.wc.sh r3) {
            this.lej = r3;
            return this;
        }

        public jdl qam() {
            return new jdl(this, null);
        }
    }

    /* synthetic */ jdl(qam r3, AnonymousClass1 r4) {
        this(r3);
    }

    @Override // com.bytedance.sdk.component.wc.mug
    public com.bytedance.sdk.component.wc.nf jdl() {
        return this.no;
    }

    @Override // com.bytedance.sdk.component.wc.mug
    public com.bytedance.sdk.component.wc.sh lej() {
        return this.lej;
    }

    @Override // com.bytedance.sdk.component.wc.mug
    public vpf nf() {
        return this.qgq;
    }

    @Override // com.bytedance.sdk.component.wc.mug
    public boolean no() {
        return this.nih;
    }

    @Override // com.bytedance.sdk.component.wc.mug
    public ExecutorService qam() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.wc.mug
    public com.bytedance.sdk.component.wc.lej sh() {
        return this.wc;
    }

    @Override // com.bytedance.sdk.component.wc.mug
    public jgs wc() {
        return this.xi;
    }

    private jdl(qam r3) {
        this.qam = qam.qam(r3);
        this.nf = qam.nf(r3);
        this.lej = qam.lej(r3);
        this.sh = qam.sh(r3);
        this.jdl = qam.jdl(r3);
        this.wc = qam.wc(r3);
        this.no = qam.no(r3);
        this.qgq = qam.qgq(r3);
        this.xi = qam.xi(r3);
        this.nih = qam.nih(r3);
    }

    public static jdl qam(Context r3) {
        return new qam().qam();
    }
}
