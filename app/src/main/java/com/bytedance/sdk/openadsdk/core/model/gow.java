package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class gow {
    private nf bb;
    private int cd;
    private boolean dvi;
    private int jdl;
    private int lej;
    private int mug;
    private int nf;
    private qam nih;
    private JSONObject no;
    private JSONObject oe;
    private int qam;
    private int qgq;
    private int qi;
    private kk qz;
    private String rmk;
    private int sh;
    private int wc;
    private String xi;
    private String xp;

    public static class nf {
        private float jdl;
        private String lej;
        private String nf;
        private int qam;
        private float sh;

        public nf() {
        }

        public static nf qam(JSONObject r3) {
            nf r4 = new nf();
            if (r3 != null) goto L5;
            return r4;
        L5:
            r4.qam = r3.optInt("progress_type", 0);
            r4.nf = r3.optString("progress_color");
            r4.lej = r3.optString("progress_background_color");
            r4.sh = r3.optInt("progress_size", 0);
            r4.jdl = r3.optInt("bar_radius", 0);
            return r4;
        }

        public float jdl() {
            return this.jdl;
        }

        public String lej() {
            return this.lej;
        }

        public String nf() {
            return this.nf;
        }

        public float sh() {
            return this.sh;
        }

        public int qam() {
            return this.qam;
        }
    }

    public static class qam {
        private int jdl;
        private int lej;
        private int nf;
        private int qam;
        private int sh;

        public qam() {
        }

        public static qam qam(JSONObject r3) {
            qam r4 = new qam();
            if (r3 != null) goto L5;
            return r4;
        L5:
            r4.qam = Math.max(0, r3.optInt("padding_left", 0));
            r4.nf = Math.max(0, r3.optInt("padding_right", 0));
            r4.lej = Math.max(0, r3.optInt("padding_top", 0));
            r4.sh = Math.max(0, r3.optInt("padding_bottom", 0));
            r4.jdl = Math.max(0, r3.optInt("card_spacing", 0));
            return r4;
        }

        public int jdl() {
            return this.jdl;
        }

        public int lej() {
            return this.qam;
        }

        public int nf() {
            return this.lej;
        }

        public int sh() {
            return this.nf;
        }

        public int qam() {
            return this.sh;
        }
    }

    public gow() {
        this.nf = 10;
        this.qgq = 1;
        this.nih = new qam();
        this.qi = 1;
        this.rmk = "Next Ad";
        this.xp = "Next ad in %1$ds";
    }

    public static gow qam(String r5) {
        gow r3 = new gow();
        if (TextUtils.isEmpty(r5) == false) goto L24;
        return r3;
    L24:
        JSONObject r4 = new JSONObject(r5);     // Catch: JSONException -> L12
        r3.qam = r4.optInt("auto_switch");     // Catch: JSONException -> L12
        r3.nf = r4.optInt("playable_preload_count");     // Catch: JSONException -> L12
        r3.lej = r4.optInt("disable_on_interaction");     // Catch: JSONException -> L12
        r3.sh = r4.optInt("ceiling_type");     // Catch: JSONException -> L12
        r3.jdl = r4.optInt("can_loop");     // Catch: JSONException -> L12
        r3.wc = r4.optInt("multi_skip_time", -1);     // Catch: JSONException -> L12
        r3.qgq = r4.optInt("load_more_strategy");     // Catch: JSONException -> L12
        r3.qi = r4.optInt("report_show_by_percent", 1);     // Catch: JSONException -> L12
        JSONObject r6 = r4.optJSONObject("gesture_tpl_info");     // Catch: JSONException -> L12
        r3.no = r6;     // Catch: JSONException -> L12
        if (r6 == null) goto L20;
        kk r7 = kk.qam(r6);     // Catch: JSONException -> L12
        r3.qz = r7;     // Catch: JSONException -> L12
        if (r7 != null) goto L10;
    L14:
        int r8 = r3.no.optInt("delay_show_time", 5);     // Catch: JSONException -> L12
        r3.mug = r8;     // Catch: JSONException -> L12
        if (r8 >= 0) goto L17;
        r3.mug = 5;     // Catch: JSONException -> L12
    L17:
        int r9 = r3.no.optInt("dismiss_after_idle_time", 3);     // Catch: JSONException -> L12
        r3.cd = r9;     // Catch: JSONException -> L12
        if (r9 > 0) goto L20;
        r3.cd = 3;     // Catch: JSONException -> L12
        goto L20
    L10:
        if (TextUtils.isEmpty(r7.lej()) == true) goto L14;
        com.bytedance.sdk.openadsdk.core.oe.qgq.qam r10 = new com.bytedance.sdk.openadsdk.core.oe.qgq.qam().qam(r3.qz.qam()).nf(r3.qz.nf()).lej(r3.qz.lej()).sh(r3.qz.sh());     // Catch: JSONException -> L12
        com.bytedance.sdk.openadsdk.core.oe.qam.nf.qam().qam(r10, "guide");     // Catch: JSONException -> L12
    L20:
        r3.xi = r4.optString("agg_endcard_url");     // Catch: JSONException -> L12
        r3.dvi = r4.optBoolean("has_more");     // Catch: JSONException -> L12
        r3.oe = r4.optJSONObject("session_params");     // Catch: JSONException -> L12
        r3.nih = qam.qam(r4.optJSONObject("layout_config"));     // Catch: JSONException -> L12
        r3.bb = nf.qam(r4.optJSONObject("progress_config"));     // Catch: JSONException -> L12
        return r3;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dvshgQqdbeSPRNFUiw==", "XfwimCmPRuk=", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        return r3;
    }

    public boolean cd() {
        if (this.lej != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean dvi() {
        if (this.sh != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public int jdl() {
        return this.cd;
    }

    public JSONObject lej() {
        kk r3 = this.qz;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.jdl();
    }

    public boolean mug() {
        return this.dvi;
    }

    public JSONObject nf() {
        kk r3 = this.qz;
        if (r3 != null) goto L18;
        return null;
    L18:
        String r4 = r3.sh();     // Catch: JSONException -> L9
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r5 = com.bytedance.sdk.openadsdk.core.oe.qam.nf.qam().qam("guide", this.qz.qam(), this.qz.nf());     // Catch: JSONException -> L9
        if (TextUtils.isEmpty(r5) == false) goto L15;
        return null;
    L15:
        return new JSONObject(r5);
    L8:
        return new JSONObject(r4);
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dvshgQqdbeSPRNFUiw==", "XOs5sha1bcK0T9pNgBC0LQ==", 148);
        return null;
    }

    public boolean nih() {
        if (this.jdl != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public String no() {
        return this.xi;
    }

    public JSONObject oe() {
        return this.oe;
    }

    public int qgq() {
        return this.qgq;
    }

    public boolean qi() {
        if (this.qam != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public int rmk() {
        return this.nf;
    }

    public int sh() {
        return this.mug;
    }

    public qam wc() {
        return this.nih;
    }

    public int xi() {
        return this.wc;
    }

    public nf xp() {
        return this.bb;
    }

    public boolean qam() {
        if (this.qi != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
