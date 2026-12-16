package com.bytedance.sdk.component.qam;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class cd {
    public final String jdl;
    public final String lej;
    public final String nf;
    public final String no;
    public final int qam;
    public final String qgq;
    public final String sh;
    public final String wc;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qam.cd$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class qam {
        private String jdl;
        private String lej;
        private String nf;
        private String no;
        private String qam;
        private String sh;
        private String wc;

        /* synthetic */ qam(AnonymousClass1 r3) {
            this();
        }

        static /* synthetic */ String jdl(qam r3) {
            return r3.jdl;
        }

        static /* synthetic */ String lej(qam r3) {
            return r3.lej;
        }

        static /* synthetic */ String nf(qam r3) {
            return r3.nf;
        }

        static /* synthetic */ String no(qam r3) {
            return r3.no;
        }

        static /* synthetic */ String qam(qam r3) {
            return r3.qam;
        }

        static /* synthetic */ String sh(qam r3) {
            return r3.sh;
        }

        static /* synthetic */ String wc(qam r3) {
            return r3.wc;
        }

        private qam() {
        }

        public qam jdl(String r3) {
            this.jdl = r3;
            return this;
        }

        public qam lej(String r3) {
            this.lej = r3;
            return this;
        }

        public qam nf(String r3) {
            this.nf = r3;
            return this;
        }

        public qam no(String r3) {
            this.no = r3;
            return this;
        }

        public qam qam(String r3) {
            this.qam = r3;
            return this;
        }

        public qam sh(String r3) {
            this.sh = r3;
            return this;
        }

        public qam wc(String r3) {
            this.wc = r3;
            return this;
        }

        public cd qam() {
            return new cd(this, null);
        }
    }

    /* synthetic */ cd(qam r3, AnonymousClass1 r4) {
        this(r3);
    }

    public static qam qam() {
        return new qam(null);
    }

    public String toString() {
        return "methodName: " + this.sh + ", params: " + this.jdl + ", callbackId: " + this.wc + ", type: " + this.lej + ", version: " + this.nf + ", ";
    }

    private cd(String r3, int r4) {
        this.nf = null;
        this.lej = null;
        this.sh = null;
        this.jdl = null;
        this.wc = r3;
        this.no = null;
        this.qam = r4;
        this.qgq = null;
    }

    public static cd qam(String r3, int r4) {
        return new cd(r3, r4);
    }

    public static boolean qam(cd r3) {
        if (r3 != null) goto L5;
    L13:
        return true;
    L5:
        if (r3.qam != 1) goto L13;
        if (TextUtils.isEmpty(r3.sh) == true) goto L13;
        if (TextUtils.isEmpty(r3.jdl) == true) goto L13;
        return false;
    }

    private cd(qam r3) {
        this.nf = qam.qam(r3);
        this.lej = qam.nf(r3);
        this.sh = qam.lej(r3);
        this.jdl = qam.sh(r3);
        this.wc = qam.jdl(r3);
        this.no = qam.wc(r3);
        this.qam = 1;
        this.qgq = qam.no(r3);
    }
}
