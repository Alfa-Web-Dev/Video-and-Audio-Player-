package com.bytedance.sdk.openadsdk.core.mug.qam;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum qam extends Enum<qam> {
    public static final qam jdl = null;
    public static final qam lej = null;
    public static final qam nf = null;
    public static final qam no = null;
    public static final qam qam = null;
    public static final qam sh = null;
    public static final qam wc = null;
    private static final /* synthetic */ qam[] xi = null;
    private final int qgq;

    static {
        qam r3 = new qam("XML_PARSING_ERROR", 0, 100);
        qam = r3;
        qam r4 = new qam("SCHEMA_VALIDATION_ERROR", 1, 101);
        nf = r4;
        qam r5 = new qam("WRAPPER_TIMEOUT", 2, 301);
        lej = r5;
        qam r6 = new qam("NO_ADS_VAST_RESPONSE", 3, 303);
        sh = r6;
        qam r7 = new qam("GENERAL_LINEAR_AD_ERROR", 4, 400);
        jdl = r7;
        qam r8 = new qam("GENERAL_COMPANION_AD_ERROR", 5, 600);
        wc = r8;
        qam r9 = new qam("UNDEFINED_ERROR", 6, 900);
        no = r9;
        xi = new qam[]{r3, r4, r5, r6, r7, r8, r9};
    }

    private qam(String r3, int r4, int r5) {
        super(r3, r4);
        this.qgq = r5;
    }

    public static qam valueOf(String r3) {
        return (qam) Enum.valueOf(qam.class, r3);
    }

    public static qam[] values() {
        return (qam[]) xi.clone();
    }

    @NonNull
    public String qam() {
        return String.valueOf(this.qgq);
    }
}
