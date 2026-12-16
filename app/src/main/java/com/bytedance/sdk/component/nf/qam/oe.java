package com.bytedance.sdk.component.nf.qam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oe {
    private List<String> lej;
    public com.bytedance.sdk.component.lej.qam.qam nf;
    public dvi qam;
    private long sh;

    public static class qam {
        Object jdl;
        no lej;
        Map<String, List<String>> nf;
        private long nih;
        int no;
        com.bytedance.sdk.component.nf.qam.qam qam;
        String qgq;
        String sh;
        mug wc;
        private List<String> xi;

        public qam() {
            this.nih = 30000;
            this.nf = new HashMap();
        }

        static /* synthetic */ long nf(qam r3) {
            return r3.nih;
        }

        static /* synthetic */ List qam(qam r3) {
            return r3.xi;
        }

        public qam nf(String r3) {
            return qam(no.lej(r3));
        }

        public qam qam(com.bytedance.sdk.component.nf.qam.qam r3) {
            this.qam = r3;
            return this;
        }

        public qam nf(String r3, String r4) {
            if (this.nf.containsKey(r3) == true) goto L5;
            this.nf.put(r3, new ArrayList());
        L5:
            this.nf.get(r3).add(r4);
            return this;
        }

        public qam qam(String r3) {
            this.qgq = r3;
            return this;
        }

        qam(oe r3) {
            this.nih = 30000;
            this.lej = r3.sh();
            this.sh = r3.jdl();
            this.nf = r3.wc();
            this.jdl = r3.lej();
            this.wc = r3.nih();
            this.qam = r3.no();
            this.no = r3.xi();
            this.qgq = r3.qgq();
            this.xi = r3.qam();
            this.nih = r3.nf();
        }

        public qam qam(int r3) {
            this.no = r3;
            return this;
        }

        public qam qam(Object r3) {
            this.jdl = r3;
            return this;
        }

        public oe nf() {
            return new AnonymousClass1(this);
        }

        public qam qam(no r3) {
            this.lej = r3;
            return this;
        }

        public qam qam(String r3, String r4) {
            return nf(r3, r4);
        }

        public qam qam() {
            return qam("GET", null);
        }

        private qam qam(String r3, mug r4) {
            this.sh = r3;
            this.wc = r4;
            return this;
        }

        public qam qam(mug r3) {
            return qam("POST", r3);
        }

        public qam qam(List<String> r3) {
            this.xi = r3;
            return this;
        }

        public qam qam(long r3) {
            this.nih = r3;
            return this;
        }
    }

    public oe() {
        this.sh = 30000;
        this.nf = new com.bytedance.sdk.component.lej.qam.qam();
    }

    public qam dvi() {
        return new qam(this);
    }

    public abstract String jdl();

    public abstract Object lej();

    public long nf() {
        return this.sh;
    }

    public mug nih() {
        return null;
    }

    public abstract com.bytedance.sdk.component.nf.qam.qam no();

    public List<String> qam() {
        return this.lej;
    }

    public abstract String qgq();

    public abstract no sh();

    public abstract Map<String, List<String>> wc();

    public abstract int xi();

    public void qam(dvi r3) {
        this.qam = r3;
    }
}
