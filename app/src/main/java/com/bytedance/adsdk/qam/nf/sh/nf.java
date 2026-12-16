package com.bytedance.adsdk.qam.nf.sh;

/* JADX INFO: loaded from: classes2.dex */
public final enum nf extends Enum<nf> implements jdl {
    private static final /* synthetic */ nf[] nf = null;
    public static final nf qam = null;

    static {
        qam = new nf("METHOD", 0);
        nf = qam();
    }

    private nf(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ nf[] qam() {
        return new nf[]{qam};
    }

    public static nf valueOf(String r3) {
        return (nf) Enum.valueOf(nf.class, r3);
    }

    public static nf[] values() {
        return (nf[]) nf.clone();
    }
}
