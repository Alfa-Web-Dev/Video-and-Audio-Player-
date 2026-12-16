package com.bytedance.sdk.component.nf.qam;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dvi implements Cloneable {
    public TimeUnit jdl;
    public TimeUnit lej;
    public long nf;
    public TimeUnit no;
    public List<qgq> qam;
    public final com.bytedance.sdk.component.qgq.qam.nf qgq;
    public long sh;
    public long wc;

    public static final class qam {
        public long jdl;
        public long lej;
        com.bytedance.sdk.component.qgq.qam.nf nf;
        public long no;
        public final List<qgq> qam;
        public TimeUnit qgq;
        public TimeUnit sh;
        public TimeUnit wc;

        public qam() {
            this.qam = new ArrayList();
            this.lej = 10000;
            TimeUnit r3 = TimeUnit.MILLISECONDS;
            this.sh = r3;
            this.jdl = 10000;
            this.wc = r3;
            this.no = 10000;
            this.qgq = r3;
        }

        public qam lej(long r3, TimeUnit r4) {
            this.no = r3;
            this.qgq = r4;
            return this;
        }

        public qam nf(long r3, TimeUnit r4) {
            this.jdl = r3;
            this.wc = r4;
            return this;
        }

        public qam qam(long r3, TimeUnit r4) {
            this.lej = r3;
            this.sh = r4;
            return this;
        }

        public qam qam(qgq r3) {
            this.qam.add(r3);
            return this;
        }

        public qam qam(com.bytedance.sdk.component.qgq.qam.nf r3) {
            this.nf = r3;
            return this;
        }

        public dvi qam() {
            return com.bytedance.sdk.component.nf.qam.qam.qam.qam(this);
        }

        public qam(String r3) {
            this.qam = new ArrayList();
            this.lej = 10000;
            TimeUnit r4 = TimeUnit.MILLISECONDS;
            this.sh = r4;
            this.jdl = 10000;
            this.wc = r4;
            this.no = 10000;
            this.qgq = r4;
        }

        public qam(dvi r4) {
            this.qam = new ArrayList();
            this.lej = 10000;
            TimeUnit r3 = TimeUnit.MILLISECONDS;
            this.sh = r3;
            this.jdl = 10000;
            this.wc = r3;
            this.no = 10000;
            this.qgq = r3;
            this.lej = r4.nf;
            this.sh = r4.lej;
            this.jdl = r4.sh;
            this.wc = r4.jdl;
            this.no = r4.wc;
            this.qgq = r4.no;
        }
    }

    public dvi(qam r3) {
        this.nf = r3.lej;
        this.sh = r3.jdl;
        this.wc = r3.no;
        List<qgq> r4 = r3.qam;
        this.lej = r3.sh;
        this.jdl = r3.wc;
        this.no = r3.qgq;
        this.qam = r4;
        this.qgq = r3.nf;
    }

    public qam lej() {
        return new qam(this);
    }

    public abstract sh nf();

    public abstract nf qam(oe r3);

    public com.bytedance.sdk.component.qgq.qam.nf qam() {
        return this.qgq;
    }
}
