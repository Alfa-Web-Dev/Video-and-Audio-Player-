package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.facebook.appevents.codeless.internal.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class no {
    private String jdl;
    private String lej;
    private JSONObject nf;
    private boolean nih;
    private boolean no;
    private JSONObject qam;
    private float qgq;
    private JSONObject sh;
    private JSONObject wc;
    private float xi;

    public static class qam {
        private boolean dvi;
        private LinkedList<qam> jdl;
        private JSONObject lej;
        private String nf;
        private boolean nih;
        private String no;
        private String qam;
        private String qgq;
        private JSONObject sh;
        private qam wc;
        private boolean xi;

        public qam() {
        }

        static /* synthetic */ String lej(qam r3, String r4) {
            r3.no = r4;
            return r4;
        }

        static /* synthetic */ String nf(qam r3, String r4) {
            r3.qam = r4;
            return r4;
        }

        static /* synthetic */ qam qam(qam r3, qam r4) {
            r3.wc = r4;
            return r4;
        }

        static /* synthetic */ String sh(qam r3, String r4) {
            r3.qgq = r4;
            return r4;
        }

        public JSONObject jdl() {
            return this.lej;
        }

        public JSONObject no() {
            return this.sh;
        }

        public String toString() {
            return "UGNode{id='" + this.qam + "', name='" + this.nf + "'}";
        }

        public List<qam> wc() {
            return this.jdl;
        }

        static /* synthetic */ JSONObject lej(qam r3) {
            return r3.lej;
        }

        static /* synthetic */ JSONObject nf(qam r3, JSONObject r4) {
            r3.sh = r4;
            return r4;
        }

        static /* synthetic */ String qam(qam r3, String r4) {
            r3.nf = r4;
            return r4;
        }

        public String sh() {
            return this.nf;
        }

        static /* synthetic */ JSONObject qam(qam r3, JSONObject r4) {
            r3.lej = r4;
            return r4;
        }

        public boolean lej() {
            return this.xi;
        }

        public String nf() {
            return this.no;
        }

        static /* synthetic */ boolean qam(qam r3, boolean r4) {
            r3.xi = r4;
            return r4;
        }

        public void nf(boolean r3) {
            this.dvi = r3;
        }

        public void nf(qam r3) {
            if (this.jdl != null) goto L5;
            this.jdl = new LinkedList();
        L5:
            this.jdl.addLast(r3);
        }

        public String qam() {
            return this.qam;
        }

        public void qam(String r3) {
            this.nf = r3;
        }

        public void qam(boolean r3) {
            this.nih = r3;
        }

        public void qam(qam r3) {
            if (this.jdl != null) goto L5;
            this.jdl = new LinkedList();
        L5:
            this.jdl.add(r3);
        }

        public void qam(int r3, qam r4) {
            if (this.jdl != null) goto L5;
            this.jdl = new LinkedList();
        L5:
            this.jdl.add(r3, r4);
        }
    }

    public no(JSONObject r3, JSONObject r4) {
        this(r3, r4, null);
    }

    private qam jdl() {
        if (sh() == false) goto L5;
        JSONObject r3 = new JSONObject();
        r3.put("flexDirection", "row");     // Catch: JSONException -> L25
        r3.put("justifyContent", "flex_start");     // Catch: JSONException -> L25
        r3.put("alignItems", "flex_start");     // Catch: JSONException -> L25
        r3.put("clickable", false);     // Catch: JSONException -> L25
        r3.put("width", "match_parent");     // Catch: JSONException -> L25
        r3.put("height", "wrap_content");     // Catch: JSONException -> L25
        float r4 = this.qgq;     // Catch: JSONException -> L25
        if (r4 <= 0.0f) goto L10;
        r3.put("width", r4);     // Catch: JSONException -> L25
    L10:
        float r5 = this.xi;     // Catch: JSONException -> L25
        if (r5 <= 0.0f) goto L13;
        r3.put("height", r5);     // Catch: JSONException -> L25
    L13:
        JSONObject r6 = this.sh;     // Catch: JSONException -> L25
        if (r6 == null) goto L23;
        String r7 = r6.optString("xSize");     // Catch: JSONException -> L25
        if (TextUtils.isEmpty(r7) == true) goto L23;
        JSONObject r8 = new JSONObject(r7);     // Catch: JSONException -> L25
        if (r8.optInt("width") <= 0) goto L21;
        r3.put("width", r8.optInt("width"));     // Catch: JSONException -> L25
    L21:
        if (r8.optInt("height") <= 0) goto L23;
        r3.put("height", r8.optInt("height"));     // Catch: JSONException -> L25
    L23:
        qam r9 = new qam();
        qam.qam(r9, "View");
        qam.nf(r9, "virtualNode");
        qam.qam(r9, r3);
        qam.qam(r9, null);
        qam.lej(r9, this.lej);
        qam.qam(r9, this.nih);
        qam.sh(r9, this.jdl);
        r9.qam(qam(this.qam, r9));
        return r9;
    L5:
        return qam(this.qam, null);
    }

    public List<qam> lej() {
        if (this.nf != null) goto L5;
        return null;
    L5:
        ArrayList r3 = new ArrayList();
        Iterator<String> r4 = this.nf.keys();
    L7:
        if (r4.hasNext() == false) goto L11;
        String r5 = r4.next();
        qam r6 = qam(this.nf.optJSONObject(r5), null);
        if (r6 == null) goto L7;
        r3.add(r6);
        goto L7
    L11:
        return r3;
    }

    public String nf() {
        return this.lej;
    }

    public qam qam() {
        return jdl();
    }

    public boolean sh() {
        return this.no;
    }

    public no(JSONObject r5, JSONObject r6, JSONObject r7) {
        this.nih = true;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.has("body") == false) goto L7;
        this.qam = r5.optJSONObject("body");
    L8:
        this.nf = r5.optJSONObject("sub_templates");
        if (r5.has("meta") == false) goto L11;
        JSONObject r3 = r5.optJSONObject("meta");
    L13:
        if (r3 == null) goto L27;
        if (r5.has("body") == false) goto L19;
        this.no = true;
        String r8 = r3.optString("version");
        this.lej = r8;
        if (TextUtils.isEmpty(r8) == false) goto L21;
        this.lej = "3.0";
    L21:
        if (r3.has("adType") == false) goto L24;
        this.jdl = r3.optString("adType");
    L24:
        if (r3.has("gestureThrough") == false) goto L29;
        this.nih = com.bytedance.adsdk.ugeno.qgq.lej.qam(r3.optString("gestureThrough"), true);
    L29:
        this.sh = r6;
        this.wc = r7;
        return;
    L19:
        this.lej = r3.optString("sdk_version");
        goto L21
    L27:
        if (r5.has("body") == false) goto L29;
        this.lej = "3.0";
        this.no = true;
        goto L29
    L11:
        r3 = r5.optJSONObject("template_info");
        goto L13
    L7:
        this.qam = r5.optJSONObject("main_template");
        goto L8
    }

    public static boolean sh(qam r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (qam.lej(r3) == null) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean nf(qam r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        JSONObject r4 = r3.jdl();
        if (r4 != null) goto L9;
        return false;
    L9:
        return TextUtils.equals(r4.optString("height"), "match_parent");
    }

    public void qam(float r3, float r4) {
        this.qgq = r3;
        this.xi = r4;
    }

    private qam qam(JSONObject r12, qam r13) {
        if (r12 != null) goto L6;
        return null;
    L6:
        if (r12.has("type") == false) goto L8;
        String r3 = r12.optString("type");
    L9:
        String r5 = r12.optString("id");
        JSONObject r6 = new JSONObject();
        Iterator<String> r7 = r12.keys();
    L11:
        if (r7.hasNext() == false) goto L16;
        String r8 = r7.next();
        if (TextUtils.equals(r8, "children") == true) goto L11;
        r6.put(r8, r12.opt(r8));     // Catch: JSONException -> L56
        goto L11
    L16:
        qam r9 = new qam();
        qam.nf(r9, r5);
        if (this.no == true) goto L19;
    L21:
        qam.qam(r9, r3);
    L22:
        qam.qam(r9, r6);
        qam.qam(r9, r13);
        qam.lej(r9, this.lej);
        qam.qam(r9, this.nih);
        qam.sh(r9, this.jdl);
        if (r6.has("i18n") == false) goto L26;
        qam.nf(r9, r6.optJSONObject("i18n"));
    L26:
        if (TextUtils.equals(r3, "CustomComponent") == false) goto L28;
        qam(r12, qam.lej(r9));
    L28:
        JSONArray r14 = r12.optJSONArray("children");
        if (r14 != null) goto L31;
    L55:
        return r9;
    L31:
        if (r14.length() <= 0) goto L55;
        int r4 = 0;
        int r10 = 0;
    L35:
        if (r4 >= r14.length()) goto L55;
        JSONObject r11 = r14.optJSONObject(r4);
        if (r12.has("type") == false) goto L39;
        String r15 = r12.optString("type");
    L40:
        String r16 = com.bytedance.adsdk.ugeno.sh.nf.qam(r11.optString("id"), this.sh);
        if (TextUtils.equals(r15, "Template") == false) goto L46;
        JSONObject r17 = this.nf;
        if (r17 == null) goto L45;
        r11 = r17.optJSONObject(r16);
        goto L46
    L45:
        qam r18 = null;
    L47:
        if (r18 == null) goto L50;
        r18.nf(nf(r18));
        r18.qam(qam(r18));
    L50:
        if (lej(r18) == false) goto L52;
        r10 = r10 + 1;
        r9.nf(r18);
    L54:
        r4 = r4 + 1;
        goto L35
    L52:
        if (r18 == null) goto L54;
        r9.qam(r4 - r10, r18);
    L46:
        r18 = qam(r11, r9);
        goto L47
    L39:
        r15 = r12.optString("name");
        goto L40
    L19:
        if (TextUtils.equals("Video", r3) == false) goto L21;
        qam.qam(r9, r3 + "V3");
        goto L22
    L8:
        r3 = r12.optString("name");
        goto L9
    }

    public boolean lej(qam r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        JSONObject r4 = r3.jdl();
        if (r4 != null) goto L9;
        return false;
    L9:
        return TextUtils.equals(r4.optString("position"), Constants.PATH_TYPE_ABSOLUTE);
    }

    public boolean qam(qam r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        JSONObject r4 = r3.jdl();
        if (r4 != null) goto L9;
        return false;
    L9:
        return TextUtils.equals(r4.optString("width"), "match_parent");
    }

    private void qam(JSONObject r8, JSONObject r9) {
        if (this.wc == null) goto L42;
        if (r9 == null) goto L46;
        String r3 = r9.optString("targetId");
        String r4 = this.wc.optString(r3);     // Catch: JSONException -> L30
        if (TextUtils.isEmpty(r4) == true) goto L43;
        JSONObject r5 = new JSONObject(r4);     // Catch: JSONException -> L30
        JSONObject r10 = r9.optJSONObject("targetProps");     // Catch: JSONException -> L30
        if (r10 == null) goto L44;
        Iterator<String> r6 = r10.keys();     // Catch: JSONException -> L30
    L14:
        if (r6.hasNext() == false) goto L23;
        String r7 = r6.next();     // Catch: JSONException -> L30
        Object r11 = r10.opt(r7);     // Catch: JSONException -> L30
        if (TextUtils.equals(r7, "events") == false) goto L22;
        if (r5.has("events") == false) goto L22;
        if ((r11 instanceof JSONArray) == false) goto L14;
        com.bytedance.adsdk.ugeno.qgq.nf.qam(r5.optJSONArray("events"), (JSONArray) r11);     // Catch: JSONException -> L30
    L22:
        r5.put(r7, r11);     // Catch: JSONException -> L30
        goto L14
    L23:
        JSONArray r12 = r8.optJSONArray("children");     // Catch: JSONException -> L30
        if (r12 != null) goto L26;
        r12 = new JSONArray();     // Catch: JSONException -> L30
    L26:
        r12.put(r5);     // Catch: JSONException -> L30
        if (r8.has("children") == true) goto L45;
        r8.put("children", r12);     // Catch: JSONException -> L30
        return;
    L45:
        return;
    L44:
        return;
    L43:
        return;
    L47:
        return;
    L46:
        return;
    }
}
