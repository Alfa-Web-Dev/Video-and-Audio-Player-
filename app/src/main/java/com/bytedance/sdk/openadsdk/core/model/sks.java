package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sks {
    private final int lej;
    private final int nf;
    private final int qam;
    private final int sh;

    public sks(JSONObject r3) {
        this.qam = r3.optInt("max_time", 0);
        this.nf = r3.optInt("auto_skip_time", -1);
        this.lej = r3.optInt("show_after_inactivity", 10);
        this.sh = r3.optInt("user_wait_time", 10);
    }

    public int lej() {
        return this.sh;
    }

    public int nf() {
        return this.lej;
    }

    public int qam() {
        return this.qam;
    }
}
