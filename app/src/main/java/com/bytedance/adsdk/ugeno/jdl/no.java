package com.bytedance.adsdk.ugeno.jdl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class no {
    private boolean lej;
    private List<qam> nf;
    private qam qam;
    private int sh;

    public static class qam {
        private Map<String, Object> jdl;
        private String lej;
        private String nf;
        private String qam;
        private String sh;
        private Map<String, Object> wc;

        public qam() {
            this.lej = "global";
        }

        public String jdl() {
            return this.nf;
        }

        public Map<String, Object> lej() {
            return this.jdl;
        }

        public String nf() {
            return this.sh;
        }

        public String qam() {
            return this.lej;
        }

        public String sh() {
            return this.qam;
        }

        public String toString() {
            return "Action{scheme='" + this.lej + "', name='" + this.sh + "', params=" + this.jdl + ", host='" + this.nf + "', origin='" + this.qam + "', extra=" + this.wc + '}';
        }

        public void lej(String r3) {
            this.qam = r3;
        }

        public void nf(String r3) {
            this.sh = r3;
        }

        public void qam(String r3) {
            this.lej = r3;
        }

        public void sh(String r3) {
            this.nf = r3;
        }

        public void nf(Map<String, Object> r3) {
            this.wc = r3;
        }

        public void qam(Map<String, Object> r3) {
            this.jdl = r3;
        }
    }

    public no() {
        this.lej = false;
        this.sh = 0;
    }

    public boolean lej() {
        return this.lej;
    }

    public List<qam> nf() {
        return this.nf;
    }

    public qam qam() {
        return this.qam;
    }

    public int sh() {
        return this.sh;
    }

    public static no qam(JSONObject r7, JSONObject r8) {
        if (r7 != null) goto L5;
        return null;
    L5:
        no r3 = new no();
        Object r4 = r7.opt("on");
        JSONArray r5 = r7.optJSONArray("handlers");
        if ((r4 instanceof String) == false) goto L9;
        qam r6 = mug.qam((String) r4, r8);
    L12:
        if (r6 == null) goto L14;
        r3.qam = r6;
    L14:
        if (r5 != null) goto L16;
    L39:
        return null;
    L16:
        if (r5.length() <= 0) goto L39;
        ArrayList r9 = new ArrayList();
        int r10 = 0;
    L20:
        if (r10 >= r5.length()) goto L32;
        Object r11 = r5.opt(r10);
        if ((r11 instanceof String) == false) goto L27;
        qam r12 = mug.qam((String) r11, r8);
        if (r12 == null) goto L31;
        r9.add(r12);
    L31:
        r10 = r10 + 1;
        goto L20
    L27:
        if ((r11 instanceof JSONObject) == false) goto L31;
        qam r13 = mug.qam((JSONObject) r11, r8);
        if (r13 == null) goto L31;
        r9.add(r13);
        goto L31
    L32:
        r3.nf = r9;
        if (r7.has("delay") == false) goto L36;
        r3.sh = com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString("delay"), r8), 0);
    L36:
        if (r7.has("disable") == false) goto L38;
        r3.lej = com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString("disable"), r8), false);
    L38:
        return r3;
    L9:
        if ((r4 instanceof JSONObject) == false) goto L11;
        r6 = mug.qam((JSONObject) r4, r8);
        goto L12
    L11:
        r6 = null;
        goto L12
    }
}
