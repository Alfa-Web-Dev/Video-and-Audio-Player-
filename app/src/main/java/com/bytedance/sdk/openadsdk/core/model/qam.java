package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private String dvi;
    private as jdl;
    private String lej;
    private int nf;
    private ev nih;
    private JSONObject no;
    private as oe;
    private String qam;
    private volatile boolean qgq;
    private List<as> sh;
    private gow wc;
    private int xi;

    public qam() {
        this.sh = new ArrayList();
        this.no = new JSONObject();
        this.qgq = false;
    }

    public gow dvi() {
        return this.wc;
    }

    public List<as> jdl() {
        return this.sh;
    }

    public String lej() {
        as r3 = no();
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.frd();
    }

    public as mug() {
        return this.jdl;
    }

    public String nf() {
        return this.qam;
    }

    public as nih() {
        return this.oe;
    }

    public as no() {
        if (this.sh.size() > 0) goto L5;
        return null;
    L5:
        return this.sh.get(0);
    }

    public String oe() {
        return this.dvi;
    }

    public JSONObject qam() {
        return this.no;
    }

    public ev qgq() {
        return this.nih;
    }

    public int sh() {
        return this.nf;
    }

    public boolean wc() {
        List<as> r3 = this.sh;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.size() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean xi() {
        if (this.xi != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public void nf(String r3) {
        this.lej = r3;
    }

    public void qam(JSONObject r3) {
        this.no = r3;
    }

    public void nf(int r3) {
        this.xi = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public static qam nf(JSONObject r6) {
        if (r6 != null) goto L23;
        return null;
    L23:
        qam r3 = new qam();     // Catch: Throwable -> L13
        r3.qam(ev.qam(r6.optJSONObject("loop_config")));     // Catch: Throwable -> L13
        int r4 = 0;
        r3.nf(r6.optInt("multi_ad_style", 0));     // Catch: Throwable -> L13
        JSONArray r5 = r6.optJSONArray("creatives");     // Catch: Throwable -> L13
        if (r5 == null) goto L17;
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L13
    L9:
        if (r4 >= r5.length()) goto L16;
        as r8 = com.bytedance.sdk.openadsdk.core.nf.qam(r5.optJSONObject(r4), null, null, r3, r4);     // Catch: Throwable -> L13
        if (r8 == null) goto L15;
        r7.add(r8);     // Catch: Throwable -> L13
    L15:
        r4 = r4 + 1;     // Catch: Throwable -> L13
        goto L9
    L16:
        r3.qam(r7);     // Catch: Throwable -> L13
    L17:
        r3.qam(r6.optString("request_id", ""));     // Catch: Throwable -> L13
        String r9 = r6.optString("multi_ad_config");     // Catch: Throwable -> L13
        if (TextUtils.isEmpty(r9) == true) goto L20;
        r3.qam(gow.qam(r9));     // Catch: Throwable -> L13
    L20:
        return r3;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "euoEmwWz", "XfwimCmvZsk=", 201);
        com.bytedance.sdk.component.utils.vpf.qam("AdInfo", "fromJson: ", th);
        return null;
    }

    public void lej(String r3) {
        this.dvi = r3;
    }

    public void qam(int r3) {
        this.nf = r3;
    }

    public void qam(as r3) {
        this.sh.add(r3);
        if (this.oe != null) goto L6;
        this.oe = r3;
        return;
    }

    public void qam(List<as> r3) {
        this.sh = r3;
        if (r3.isEmpty() == true) goto L6;
        this.oe = r3.get(0);
        return;
    }

    public static Map<String, as> qam(qam r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        HashMap r3 = new HashMap();
        Iterator<as> r5 = r4.jdl().iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        as r6 = r5.next();
        if (TextUtils.isEmpty(r6.ya()) == true) goto L7;
        r3.put(r6.ya(), r6);
        goto L7
    L12:
        if (r3.size() == 0) goto L14;
        return r3;
    L14:
        return null;
    }

    public void qam(ev r3) {
        this.nih = r3;
    }

    public void qam(gow r3) {
        this.wc = r3;
    }

    public void nf(as r3) {
        this.jdl = r3;
    }
}
