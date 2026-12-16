package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class kk {
    private JSONObject jdl;
    private String lej;
    private String nf;
    private String qam;
    private String sh;
    private qam wc;

    public static class qam {
        private JSONArray lej;
        private JSONArray nf;
        private JSONArray qam;

        public qam() {
        }

        public JSONArray lej() {
            return this.lej;
        }

        public JSONArray nf() {
            return this.nf;
        }

        public JSONArray qam() {
            return this.qam;
        }

        public void lej(JSONArray r3) {
            this.lej = r3;
        }

        public void nf(JSONArray r3) {
            this.nf = r3;
        }

        public void qam(JSONArray r3) {
            this.qam = r3;
        }

        public static qam qam(JSONObject r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            JSONArray r4 = r3.optJSONArray("image");
            qam r5 = new qam();
            r5.qam(r4);
            r5.nf(r3.optJSONArray("fetch"));
            r5.lej(r3.optJSONArray("script"));
            return r5;
        }
    }

    public kk() {
    }

    public JSONObject jdl() {
        return this.jdl;
    }

    public String lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    public String sh() {
        return this.sh;
    }

    public qam wc() {
        return this.wc;
    }

    public static kk qam(JSONObject r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        kk r4 = new kk();
        r4.qam = r3.optString("id");
        r4.sh = r3.optString("data");
        r4.lej = r3.optString("url");
        r4.nf = r3.optString("md5");
        r4.jdl = r3.optJSONObject("custom_components");
        JSONObject r5 = r3.optJSONObject("preload");
        if (r5 == null) goto L8;
        r4.wc = qam.qam(r5);
    L8:
        return r4;
    }
}
