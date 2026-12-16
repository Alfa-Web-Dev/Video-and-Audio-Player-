package com.bytedance.sdk.openadsdk.sh;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class no {
    private long jdl;
    private long lej;
    private long nf;
    private long qam;
    private long sh;

    public no() {
    }

    public void jdl(long r5) {
        if (this.jdl > 0) goto L6;
        this.jdl = r5;
        return;
    }

    public void lej(long r5) {
        if (this.lej > 0) goto L6;
        this.lej = r5;
        return;
    }

    public void nf(long r5) {
        if (this.nf > 0) goto L6;
        this.nf = r5;
        return;
    }

    public void qam(long r5) {
        if (this.qam > 0) goto L6;
        this.qam = r5;
        return;
    }

    public void sh(long r5) {
        if (this.sh > 0) goto L6;
        this.sh = r5;
        return;
    }

    public JSONObject nf() {
        return qam(null);
    }

    public boolean qam() {
        if (this.qam <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void qam(long r5, float r7) {
        if (r7 <= 0.0f) goto L5;
        qam(r5);
    L5:
        double r3 = r7;
        if (r3 < 0.25d) goto L9;
        qam(r5);
        nf(r5);
    L9:
        if (r3 < 0.5d) goto L12;
        qam(r5);
        nf(r5);
        lej(r5);
    L12:
        if (r3 < 0.75d) goto L15;
        qam(r5);
        nf(r5);
        lej(r5);
        sh(r5);
    L15:
        if (r7 < 1.0f) goto L18;
        qam(r5);
        nf(r5);
        lej(r5);
        sh(r5);
        jdl(r5);
        return;
    }

    public JSONObject qam(JSONObject r6) {
        if (r6 == null) goto L20;
    L6:
        long r3 = this.qam;     // Catch: Exception -> L4
        if (r3 <= 0) goto L17;
        r6.put("show_start", r3);     // Catch: Exception -> L4
        long r4 = this.nf;     // Catch: Exception -> L4
        if (r4 <= 0) goto L17;
        r6.put("show_firstQuartile", r4);     // Catch: Exception -> L4
        long r5 = this.lej;     // Catch: Exception -> L4
        if (r5 <= 0) goto L17;
        r6.put("show_mid", r5);     // Catch: Exception -> L4
        long r7 = this.sh;     // Catch: Exception -> L4
        if (r7 <= 0) goto L17;
        r6.put("show_thirdQuartile", r7);     // Catch: Exception -> L4
        long r8 = this.jdl;     // Catch: Exception -> L4
        if (r8 <= 0) goto L17;
        r6.put("show_full", r8);     // Catch: Exception -> L4
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoenQyrXc6NTw==", "XOs5tAePYciXft5QiQ==", 143);
        return r6;
    L17:
        return r6;
    L20:
        r6 = new JSONObject();     // Catch: Exception -> L4
        goto L6
    }
}
