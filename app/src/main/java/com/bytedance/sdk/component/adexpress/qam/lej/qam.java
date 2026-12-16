package com.bytedance.sdk.component.adexpress.qam.lej;

import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.cast.MediaTrack;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private nf jdl;
    private String lej;
    private String nf;
    private Map<String, qam> no;
    private String qam;
    private List<C0055qam> sh;
    private String wc;

    public static class nf {
        private List<Pair<String, String>> lej;
        private String nf;
        private String qam;

        public nf() {
        }

        static /* synthetic */ String nf(nf r3) {
            return r3.nf;
        }

        static /* synthetic */ String qam(nf r3) {
            return r3.qam;
        }

        public void nf(String r3) {
            this.nf = r3;
        }

        public String qam() {
            return this.qam;
        }

        public List<Pair<String, String>> nf() {
            return this.lej;
        }

        public void qam(String r3) {
            this.qam = r3;
        }

        public void qam(List<Pair<String, String>> r3) {
            this.lej = r3;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.qam.lej.qam$qam, reason: collision with other inner class name */
    public static class C0055qam {
        private int lej;
        private String nf;
        private String qam;

        public C0055qam() {
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof C0055qam) == false) goto L16;
            String r3 = this.qam;
            if (r3 == null) goto L14;
            C0055qam r5 = (C0055qam) r4;
            if (r3.equals(r5.qam()) == false) goto L14;
            String r6 = this.nf;
            if (r6 == null) goto L14;
            if (r6.equals(r5.nf()) == false) goto L14;
            return true;
        L14:
            return false;
        L16:
            return super.equals(r4);
        }

        public int lej() {
            return this.lej;
        }

        public String nf() {
            return this.nf;
        }

        public String qam() {
            return this.qam;
        }

        public void nf(String r3) {
            this.nf = r3;
        }

        public void qam(String r3) {
            this.qam = r3;
        }

        public void qam(int r3) {
            this.lej = r3;
        }
    }

    public qam() {
        this.no = new ConcurrentHashMap();
    }

    public nf jdl() {
        return this.jdl;
    }

    public String lej() {
        return this.nf;
    }

    public String nf() {
        return this.qam;
    }

    public String nih() {
        if (qgq() == false) goto L8;
        JSONObject r3 = xi();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.toString();
    L8:
        return null;
    }

    public String no() {
        return this.wc;
    }

    public Map<String, qam> qam() {
        return this.no;
    }

    public boolean qgq() {
        if (TextUtils.isEmpty(sh()) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(lej()) == false) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(nf()) == true) goto L13;
        return true;
    L13:
        return false;
    }

    public String sh() {
        return this.lej;
    }

    public List<C0055qam> wc() {
        if (this.sh != null) goto L6;
        this.sh = new ArrayList();
    L6:
        return this.sh;
    }

    public JSONObject xi() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L5
        r3.putOpt("name", nf());     // Catch: Throwable -> L5
        r3.putOpt("version", lej());     // Catch: Throwable -> L5
        r3.putOpt(MediaTrack.ROLE_MAIN, sh());     // Catch: Throwable -> L5
        if (TextUtils.isEmpty(this.wc) == true) goto L7;
        r3.put("template_fetch_url", this.wc);     // Catch: Throwable -> L5
    L7:
        JSONArray r4 = new JSONArray();     // Catch: Throwable -> L5
        if (wc() == null) goto L14;
        Iterator<C0055qam> r5 = wc().iterator();     // Catch: Throwable -> L5
    L12:
        if (r5.hasNext() == false) goto L14;
        C0055qam r6 = r5.next();     // Catch: Throwable -> L5
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L5
        r7.putOpt("url", r6.qam());     // Catch: Throwable -> L5
        r7.putOpt("md5", r6.nf());     // Catch: Throwable -> L5
        r7.putOpt("level", Integer.valueOf(r6.lej()));     // Catch: Throwable -> L5
        r4.put(r7);     // Catch: Throwable -> L5
    L14:
        r3.putOpt("resources", r4);     // Catch: Throwable -> L5
        if (this.no.isEmpty() == true) goto L24;
        JSONObject r8 = new JSONObject();     // Catch: Throwable -> L5
        Iterator<String> r9 = this.no.keySet().iterator();     // Catch: Throwable -> L5
        boolean r10 = false;
    L18:
        if (r9.hasNext() == false) goto L22;
        String r11 = r9.next();     // Catch: Throwable -> L5
        qam r12 = this.no.get(r11);     // Catch: Throwable -> L5
        if (r12 == null) goto L18;
        r8.put(r11, r12.xi());     // Catch: Throwable -> L5
        r10 = true;
        goto L18
    L22:
        if (r10 == false) goto L24;
        r3.put("engines", r8);     // Catch: Throwable -> L5
    L24:
        nf r13 = jdl();     // Catch: Throwable -> L5
        if (r13 == null) goto L33;
        JSONObject r14 = new JSONObject();     // Catch: Throwable -> L5
        r14.put("url", nf.qam(r13));     // Catch: Throwable -> L5
        r14.put("md5", nf.nf(r13));     // Catch: Throwable -> L5
        JSONObject r15 = new JSONObject();     // Catch: Throwable -> L5
        List<Pair<String, String>> r16 = r13.nf();     // Catch: Throwable -> L5
        if (r16 == null) goto L32;
        Iterator<Pair<String, String>> r17 = r16.iterator();     // Catch: Throwable -> L5
    L30:
        if (r17.hasNext() == false) goto L32;
        Pair<String, String> r18 = r17.next();     // Catch: Throwable -> L5
        r15.put((String) r18.first, r18.second);     // Catch: Throwable -> L5
    L32:
        r14.put("map", r15);     // Catch: Throwable -> L5
        r3.putOpt("resources_archive", r14);     // Catch: Throwable -> L5
    L33:
        return r3;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCHK8sXuI=", "b+sghTO3buqPTtJR", "T+EAmge5Ze2TRdk=", 233);
        return null;
    }

    public static qam jdl(String r5) {
        if (r5 != null) goto L10;
        return null;
    L10:
        return qam(new JSONObject(r5));
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCHK8sXuI=", "b+sghTO3buqPTtJR", "S+8/hgau", Sdk.SDKError.Reason.EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED_VALUE);
        return null;
    }

    public void lej(String r3) {
        this.lej = r3;
    }

    public void nf(String r3) {
        this.nf = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void sh(String r3) {
        this.wc = r3;
    }

    public void qam(nf r3) {
        this.jdl = r3;
    }

    public void qam(List<C0055qam> r3) {
        if (r3 != null) goto L4;
        r3 = new ArrayList();
    L4:
        this.sh = r3;
    }

    public static qam qam(JSONObject r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        qam r3 = new qam();
        r3.qam(r10.optString("name"));
        r3.nf(r10.optString("version"));
        r3.lej(r10.optString(MediaTrack.ROLE_MAIN));
        r3.sh(r10.optString("template_fetch_url", ""));
        JSONArray r4 = r10.optJSONArray("resources");
        ArrayList r5 = new ArrayList();
        if (r4 != null) goto L8;
    L13:
        r3.qam(r5);
        JSONObject r6 = r10.optJSONObject("engines");     // Catch: Exception -> L23
        if (r6 == null) goto L26;
        Iterator<String> r7 = r6.keys();     // Catch: Exception -> L23
    L18:
        if (r7.hasNext() == false) goto L26;
        String r8 = r7.next();     // Catch: Exception -> L23
        qam r9 = qam(r6.optJSONObject(r8));     // Catch: Exception -> L23
        if (r9 == null) goto L18;
        r3.qam().put(r8, r9);     // Catch: Exception -> L23
    L26:
        if (r10.has("resources_archive") == false) goto L38;
        JSONObject r11 = r10.optJSONObject("resources_archive");
        if (r11 == null) goto L38;
        nf r12 = new nf();
        r12.qam(r11.optString("url"));
        r12.nf(r11.optString("md5"));
        JSONObject r13 = r11.optJSONObject("map");
        if (r13 == null) goto L36;
        Iterator<String> r14 = r13.keys();
        ArrayList r15 = new ArrayList();
    L33:
        if (r14.hasNext() == false) goto L35;
        String r16 = r14.next();
        r15.add(new Pair(r16, r13.optString(r16)));
        goto L33
    L35:
        r12.qam(r15);
    L36:
        r3.qam(r12);
    L38:
        if (r3.qgq() == true) goto L41;
        return null;
    L41:
        return r3;
    L23:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCHK8sXuI=", "b+sghTO3buqPTtJR", "S+8/hgau", 373);
        e.getMessage();
        goto L26
    L8:
        if (r4.length() <= 0) goto L13;
        int r17 = 0;
    L11:
        if (r17 >= r4.length()) goto L13;
        JSONObject r18 = r4.optJSONObject(r17);
        C0055qam r19 = new C0055qam();
        r19.qam(r18.optString("url"));
        r19.nf(r18.optString("md5"));
        r19.qam(r18.optInt("level"));
        r5.add(r19);
        r17 = r17 + 1;
        goto L11
    }
}
