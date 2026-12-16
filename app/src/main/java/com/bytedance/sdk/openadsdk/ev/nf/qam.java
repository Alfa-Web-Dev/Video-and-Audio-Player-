package com.bytedance.sdk.openadsdk.ev.nf;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.gow.lej;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private List<C0123qam> lej;
    private List<C0123qam> nf;
    private String qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.ev.nf.qam$qam, reason: collision with other inner class name */
    public static class C0123qam {
        private int lej;
        private String nf;
        private String qam;

        public C0123qam() {
        }

        static /* synthetic */ int qam(C0123qam r3) {
            return r3.lej;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof C0123qam) == false) goto L16;
            String r3 = this.qam;
            if (r3 == null) goto L14;
            C0123qam r5 = (C0123qam) r4;
            if (r3.equals(r5.qam) == false) goto L14;
            String r6 = this.nf;
            if (r6 == null) goto L14;
            if (r6.equals(r5.nf) == false) goto L14;
            return true;
        L14:
            return false;
        L16:
            return super.equals(r4);
        }

        public static C0123qam qam(JSONObject r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            C0123qam r4 = new C0123qam();
            r4.qam = r3.optString("url");
            r4.nf = r3.optString("md5");
            r4.lej = r3.optInt("type");
            return r4;
        }

        public String qam() {
            return this.qam;
        }
    }

    public qam() {
    }

    public List<C0123qam> lej() {
        return this.lej;
    }

    public void nf(List<C0123qam> r3) {
        this.lej = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public List<C0123qam> nf() {
        return this.nf;
    }

    public void qam(List<C0123qam> r3) {
        this.nf = r3;
    }

    public static qam nf(String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L29;
        return null;
    L29:
        JSONObject r3 = new JSONObject(r8);     // Catch: JSONException -> L17
        qam r9 = new qam();     // Catch: JSONException -> L17
        r9.qam(r3.optString("version"));     // Catch: JSONException -> L17
        JSONArray r4 = r3.optJSONArray("resources");     // Catch: JSONException -> L17
        ArrayList r5 = new ArrayList();     // Catch: JSONException -> L17
        ArrayList r6 = new ArrayList();     // Catch: JSONException -> L17
        if (r4 != null) goto L8;
    L25:
        r9.qam(r5);     // Catch: JSONException -> L17
        r9.nf(r6);     // Catch: JSONException -> L17
        return r9;
    L8:
        if (r4.length() <= 0) goto L25;
        int r7 = 0;
    L11:
        if (r7 >= r4.length()) goto L25;
        C0123qam r10 = C0123qam.qam(r4.optJSONObject(r7));     // Catch: JSONException -> L17
        if (r10 == null) goto L24;
        if (C0123qam.qam(r10) != 1) goto L20;
        r5.add(r10);     // Catch: JSONException -> L17
        goto L24
    L20:
        if (C0123qam.qam(r10) != 2) goto L24;
        if (r6.size() >= 10) goto L24;
        r6.add(r10);     // Catch: JSONException -> L17
    L24:
        r7 = r7 + 1;     // Catch: JSONException -> L17
    L17:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFmw4VG", "a+IsjAK+ZcKyT8RwgxWlJA==", "S+8/hgau", 74);
        return null;
    }

    public String qam() {
        return this.qam;
    }
}
