package com.bytedance.adsdk.nf.lej.nf;

/* JADX INFO: loaded from: classes2.dex */
public class xi implements lej {
    private final boolean lej;
    private final qam nf;
    private final String qam;

    public static final enum qam extends Enum<qam> {
        public static final qam jdl = null;
        public static final qam lej = null;
        public static final qam nf = null;
        public static final qam qam = null;
        public static final qam sh = null;
        private static final /* synthetic */ qam[] wc = null;

        static {
            qam r3 = new qam("MERGE", 0);
            qam = r3;
            qam r4 = new qam("ADD", 1);
            nf = r4;
            qam r5 = new qam("SUBTRACT", 2);
            lej = r5;
            qam r6 = new qam("INTERSECT", 3);
            sh = r6;
            qam r7 = new qam("EXCLUDE_INTERSECTIONS", 4);
            jdl = r7;
            wc = new qam[]{r3, r4, r5, r6, r7};
        }

        private qam(String r3, int r4) {
            super(r3, r4);
        }

        public static qam qam(int r3) {
            if (r3 == 1) goto L23;
            if (r3 == 2) goto L21;
            if (r3 == 3) goto L19;
            if (r3 == 4) goto L17;
            if (r3 == 5) goto L15;
            return qam;
        L15:
            return jdl;
        L17:
            return sh;
        L19:
            return lej;
        L21:
            return nf;
        L23:
            return qam;
        }

        public static qam valueOf(String r3) {
            return (qam) Enum.valueOf(qam.class, r3);
        }

        public static qam[] values() {
            return (qam[]) wc.clone();
        }
    }

    public xi(String r3, qam r4, boolean r5) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
    }

    public boolean lej() {
        return this.lej;
    }

    public qam nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    public String toString() {
        return "MergePaths{mode=" + this.nf + '}';
    }

    @Override // com.bytedance.adsdk.nf.lej.nf.lej
    public com.bytedance.adsdk.nf.qam.qam.lej qam(com.bytedance.adsdk.nf.xi r3, com.bytedance.adsdk.nf.no r4, com.bytedance.adsdk.nf.lej.lej.qam r5) {
        return new com.bytedance.adsdk.nf.qam.qam.oe(this);
    }
}
