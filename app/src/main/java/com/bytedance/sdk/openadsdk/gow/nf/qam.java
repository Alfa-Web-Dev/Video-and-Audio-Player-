package com.bytedance.sdk.openadsdk.gow.nf;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private final float lej;
    private final int nf;
    private final int qam;

    public qam(int r3, int r4, float r5) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
    }

    public static JSONObject qam(qam r3) throws Throwable {
        JSONObject r4 = new JSONObject();
        r4.put("width", r3.qam);
        r4.put("height", r3.nf);
        r4.put("alpha", r3.lej);
        return r4;
    }
}
