package com.bytedance.sdk.openadsdk.component.jdl;

import java.util.Comparator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    public static final Comparator<nf> qam = null;
    private final long jdl;
    private final String lej;
    private final String nf;
    private final String no;
    private final long sh;
    private final long wc;

    static {
        qam = new AnonymousClass1();
    }

    public nf(String r3, String r4, long r5, long r6, long r7, String r9) {
        this.nf = r3;
        this.lej = r4;
        this.sh = r5;
        this.jdl = r6;
        this.wc = r7;
        this.no = r9;
    }

    public static nf qam(JSONObject r12) {
        if (r12 != null) goto L10;
        return null;
    L10:
        return new nf(r12.optString("rit"), r12.optString("material"), r12.optLong("expire_time"), r12.optLong("create_time"), r12.optLong("price"), r12.optString("req_id"));
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JkyIRP2w==", "b9oMhROTecKOa9N+jRKoLXXrOg==", "XfwimCmvZsk=", 54);
        return null;
    }

    public long jdl() {
        return this.wc;
    }

    public long lej() {
        return this.sh;
    }

    public String nf() {
        return this.lej;
    }

    public long sh() {
        return this.jdl;
    }

    public String toString() {
        return "AdCache{mRit=" + this.nf + ", mExpireTime=" + this.sh + ", mCreateTime=" + this.jdl + ", mPrice=" + this.wc + ", mReqId='" + this.no + '}';
    }

    public String wc() {
        return this.no;
    }

    public JSONObject qam() {
        JSONObject r3 = new JSONObject();
        r3.putOpt("rit", this.nf);     // Catch: Exception -> L5
        r3.putOpt("material", this.lej);     // Catch: Exception -> L5
        r3.putOpt("expire_time", Long.valueOf(this.sh));     // Catch: Exception -> L5
        r3.putOpt("create_time", Long.valueOf(this.jdl));     // Catch: Exception -> L5
        r3.putOpt("price", Long.valueOf(this.wc));     // Catch: Exception -> L5
        r3.putOpt("req_id", this.no);     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JkyIRP2w==", "b9oMhROTecKOa9N+jRKoLXXrOg==", "T+EHhgyy", 69);
        return r3;
    }
}
