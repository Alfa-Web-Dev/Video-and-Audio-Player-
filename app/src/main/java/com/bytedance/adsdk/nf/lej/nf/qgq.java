package com.bytedance.adsdk.nf.lej.nf;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    private final com.bytedance.adsdk.nf.lej.qam.sh lej;
    private final com.bytedance.adsdk.nf.lej.qam.qgq nf;
    private final qam qam;
    private final boolean sh;

    public static final enum qam extends Enum<qam> {
        private static final /* synthetic */ qam[] jdl = null;
        public static final qam lej = null;
        public static final qam nf = null;
        public static final qam qam = null;
        public static final qam sh = null;

        static {
            qam r3 = new qam("MASK_MODE_ADD", 0);
            qam = r3;
            qam r4 = new qam("MASK_MODE_SUBTRACT", 1);
            nf = r4;
            qam r5 = new qam("MASK_MODE_INTERSECT", 2);
            lej = r5;
            qam r6 = new qam("MASK_MODE_NONE", 3);
            sh = r6;
            jdl = new qam[]{r3, r4, r5, r6};
        }

        private qam(String r3, int r4) {
            super(r3, r4);
        }

        public static qam valueOf(String r3) {
            return (qam) Enum.valueOf(qam.class, r3);
        }

        public static qam[] values() {
            return (qam[]) jdl.clone();
        }
    }

    public qgq(qam r3, com.bytedance.adsdk.nf.lej.qam.qgq r4, com.bytedance.adsdk.nf.lej.qam.sh r5, boolean r6) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
    }

    public com.bytedance.adsdk.nf.lej.qam.sh lej() {
        return this.lej;
    }

    public com.bytedance.adsdk.nf.lej.qam.qgq nf() {
        return this.nf;
    }

    public qam qam() {
        return this.qam;
    }

    public boolean sh() {
        return this.sh;
    }
}
