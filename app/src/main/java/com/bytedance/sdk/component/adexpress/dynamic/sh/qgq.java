package com.bytedance.sdk.component.adexpress.dynamic.sh;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    private boolean cd;
    private qgq dvi;
    private float jdl;
    private float lej;
    private String mug;
    private float nf;
    private List<qgq> nih;
    private float no;
    private List<List<qgq>> oe;
    private String qam;
    private float qgq;
    private Map<String, String> qi;
    private Map<Integer, String> rmk;
    private float sh;
    private float wc;
    private jdl xi;

    public qgq() {
        this.qi = new HashMap();
        this.rmk = new HashMap();
    }

    public String as() {
        return this.xi.jdl().as();
    }

    public boolean bb() {
        return this.cd;
    }

    public int cd() {
        wc r3 = this.xi.jdl();
        return r3.jyv() + r3.fx();
    }

    public List<qgq> dvi() {
        return this.nih;
    }

    public boolean ev() {
        return TextUtils.equals(this.xi.jdl().hvj(), "flex");
    }

    public float jdl() {
        return this.jdl;
    }

    public void jgs() {
        List<List<qgq>> r3 = this.oe;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.size() <= 0) goto L25;
        ArrayList r4 = new ArrayList();
        Iterator<List<qgq>> r5 = this.oe.iterator();
    L9:
        if (r5.hasNext() == false) goto L15;
        List<qgq> r6 = r5.next();
        if (r6 == null) goto L9;
        if (r6.size() <= 0) goto L9;
        r4.add(r6);
        goto L9
    L15:
        this.oe = r4;
        return;
    }

    public String lej() {
        return this.qam;
    }

    public int mug() {
        wc r3 = this.xi.jdl();
        return r3.mru() + r3.ge();
    }

    public Map<Integer, String> nf() {
        return this.rmk;
    }

    public jdl nih() {
        return this.xi;
    }

    public float no() {
        return this.lej;
    }

    public qgq oe() {
        return this.dvi;
    }

    public String qam() {
        return this.mug;
    }

    public float qgq() {
        return this.wc;
    }

    public float qi() {
        wc r3 = this.xi.jdl();
        return ((mug() + r3.qi()) + r3.rmk()) + (r3.oe() * 2.0f);
    }

    public boolean qz() {
        List<qgq> r3 = this.nih;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.size() <= 0) goto L11;
        return false;
    L11:
        return true;
    }

    public float rmk() {
        wc r3 = this.xi.jdl();
        return ((cd() + r3.xp()) + r3.cd()) + (r3.oe() * 2.0f);
    }

    public float sh() {
        return this.sh;
    }

    public boolean sks() {
        if (this.xi.jdl().bak() >= 0) goto L5;
        return true;
    L5:
        if (this.xi.jdl().hb() >= 0) goto L7;
        return true;
    L7:
        if (this.xi.jdl().gvh() >= 0) goto L9;
        return true;
    L9:
        if (this.xi.jdl().ri() < 0) goto L17;
        return false;
    L17:
        return true;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.qam + "', x=" + this.nf + ", y=" + this.lej + ", width=" + this.wc + ", height=" + this.no + ", remainWidth=" + this.qgq + ", rootBrick=" + this.xi + ", childrenBrickUnits=" + this.nih + '}';
    }

    public Map<String, String> vpf() {
        return this.qi;
    }

    public float wc() {
        return this.nf;
    }

    public float xi() {
        return this.no;
    }

    public List<List<qgq>> xp() {
        return this.oe;
    }

    public void jdl(float r3) {
        this.wc = r3;
    }

    public void lej(float r3) {
        this.nf = r3;
    }

    public void nf(String r3) {
        this.qam = r3;
    }

    public void no(float r3) {
        this.qgq = r3;
    }

    public void qam(String r3) {
        this.mug = r3;
    }

    public void sh(float r3) {
        this.lej = r3;
    }

    public void wc(float r3) {
        this.no = r3;
    }

    public void lej(String r3) {
        this.xi.jdl().wc(r3);
    }

    public void nf(float r3) {
        this.jdl = r3;
    }

    public void qam(JSONArray r6) {
        if (r6 == null) goto L17;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auuBU9hImCSuIU8=", "SOs5twSRaNOFWN5cgDKlJk/rP7YCsGrkj0bYTw==", 54);
        return;
    L4:
        if (r6.length() == 0) goto L18;
        int r3 = 0;
    L8:
        if (r3 >= r6.length()) goto L19;
        JSONObject r4 = r6.optJSONObject(r3);     // Catch: Throwable -> L11
        this.rmk.put(Integer.valueOf(r4.optInt("id")), r4.optString("value"));     // Catch: Throwable -> L11
        r3 = r3 + 1;
        goto L8
    L19:
        return;
    L18:
        return;
    }

    public void nf(List<List<qgq>> r3) {
        this.oe = r3;
    }

    public void qam(float r3) {
        this.sh = r3;
    }

    public void qam(jdl r3) {
        this.xi = r3;
    }

    public void qam(List<qgq> r3) {
        this.nih = r3;
    }

    public void qam(qgq r3) {
        this.dvi = r3;
    }

    public void qam(boolean r3) {
        this.cd = r3;
    }

    public void qam(String r3, String r4) {
        this.qi.put(r3, r4);
    }

    public String qam(int r4) {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.xi.nf());
        r3.append(":");
        r3.append(this.qam);
        if (this.xi.jdl() == null) goto L5;
        r3.append(":");
        r3.append(this.xi.jdl().qw());
    L5:
        r3.append(":");
        r3.append(r4);
        return r3.toString();
    }
}
