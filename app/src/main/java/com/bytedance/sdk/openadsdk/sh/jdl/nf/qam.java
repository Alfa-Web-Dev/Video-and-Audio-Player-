package com.bytedance.sdk.openadsdk.sh.jdl.nf;

import com.bytedance.sdk.openadsdk.core.model.as;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private lej jdl;
    private JSONObject lej;
    private String nf;
    private as qam;
    private JSONObject sh;
    private boolean wc;

    public qam(as r3, String r4, JSONObject r5, JSONObject r6) {
        this.wc = false;
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
    }

    public lej jdl() {
        return this.jdl;
    }

    public JSONObject lej() {
        if (this.lej != null) goto L6;
        this.lej = new JSONObject();
    L6:
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public void no() {
        lej r3 = this.jdl;
        if (r3 == null) goto L6;
        r3.qam(this);
        return;
    }

    public as qam() {
        return this.qam;
    }

    public JSONObject sh() {
        if (this.sh != null) goto L6;
        this.sh = new JSONObject();
    L6:
        return this.sh;
    }

    public boolean wc() {
        return this.wc;
    }

    public void qam(lej r3) {
        this.jdl = r3;
    }

    public void qam(boolean r3) {
        this.wc = r3;
    }
}
