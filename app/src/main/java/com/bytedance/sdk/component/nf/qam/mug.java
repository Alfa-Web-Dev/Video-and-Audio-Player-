package com.bytedance.sdk.component.nf.qam;

/* JADX INFO: loaded from: classes2.dex */
public class mug {
    public byte[] jdl;
    public xi lej;
    public String sh;
    public qam wc;

    public static final enum qam extends Enum<qam> {
        private static final /* synthetic */ qam[] lej = null;
        public static final qam nf = null;
        public static final qam qam = null;

        static {
            qam r3 = new qam("STRING_TYPE", 0);
            qam = r3;
            qam r4 = new qam("BYTE_ARRAY_TYPE", 1);
            nf = r4;
            lej = new qam[]{r3, r4};
        }

        private qam(String r3, int r4) {
            super(r3, r4);
        }

        public static qam valueOf(String r3) {
            return (qam) Enum.valueOf(qam.class, r3);
        }

        public static qam[] values() {
            return (qam[]) lej.clone();
        }
    }

    public mug() {
    }

    public static mug qam(xi r3, String r4) {
        return new mug(r3, r4, qam.qam);
    }

    public mug(xi r3, String r4, qam r5) {
        this.lej = r3;
        this.sh = r4;
        this.wc = r5;
    }

    public static mug qam(xi r3, byte[] r4) {
        return new mug(r3, r4, qam.nf);
    }

    public mug(xi r3, byte[] r4, qam r5) {
        this.lej = r3;
        this.jdl = r4;
        this.wc = r5;
    }
}
