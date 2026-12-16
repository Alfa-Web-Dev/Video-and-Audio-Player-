package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ev {
    private int jdl;
    private int lej;
    private int nf;
    private int nih;
    private int no;
    private String qam;
    private int qgq;
    private int sh;
    private int wc;
    private int xi;

    public ev() {
        this.qam = "horizontal";
        this.nf = 1;
        this.lej = 1;
        this.sh = 0;
        this.jdl = 0;
        this.wc = 0;
        this.no = 0;
        this.qgq = 5000;
        this.xi = 500;
        this.nih = 0;
    }

    public int jdl() {
        return this.jdl;
    }

    public int lej() {
        return this.lej;
    }

    public int nf() {
        return this.nf;
    }

    public int nih() {
        return this.nih;
    }

    public int no() {
        return this.no;
    }

    public String qam() {
        return this.qam;
    }

    public int qgq() {
        return this.qgq;
    }

    public int sh() {
        return this.sh;
    }

    public int wc() {
        return this.wc;
    }

    public int xi() {
        return this.xi;
    }

    public static ev qam(JSONObject r4) {
        if (r4 == null) goto L4;
        ev r3 = new ev();
        r3.qam = r4.optString("direction", "horizontal");
        r3.nf = r4.optInt("auto_loop", 1);
        r3.lej = r4.optInt("allow_manual_loop", 1);
        r3.sh = r4.optInt("unlimited_loop", 0);
        r3.jdl = r4.optInt("left_margin", 0);
        r3.wc = r4.optInt("right_margin", 0);
        r3.no = r4.optInt("ad_margin", 0);
        r3.qgq = r4.optInt("loop_interval_time", 5000);
        r3.xi = r4.optInt("flip_speed", 500);
        r3.nih = r4.optInt("stop_auto_loop", 0);
        return r3;
    L4:
        return new ev();
    }
}
