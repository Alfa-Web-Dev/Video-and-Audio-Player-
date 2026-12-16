package com.bytedance.sdk.openadsdk.component.reward.lej.qam;

import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.utils.yfq;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sh {
    private int dvi;
    private float jdl;
    private String lej;
    private boolean nf;
    private String nih;
    private float no;
    private int qam;
    private String qgq;
    private float sh;
    private float wc;
    private JSONObject xi;

    public sh() {
        this.nf = true;
    }

    public String jdl() {
        return this.lej;
    }

    public int lej() {
        return this.qam;
    }

    public String nf() {
        return this.nih;
    }

    public String nih() {
        return this.qgq;
    }

    public float no() {
        return this.jdl;
    }

    public int qam() {
        return this.dvi;
    }

    public float qgq() {
        return this.wc;
    }

    public boolean sh() {
        return this.nf;
    }

    public float wc() {
        return this.sh;
    }

    public float xi() {
        return this.no;
    }

    public void lej(float r3) {
        this.wc = r3;
    }

    public void nf(int r3) {
        this.qam = r3;
    }

    public void qam(int r3) {
        this.dvi = r3;
    }

    public void sh(float r3) {
        this.no = r3;
    }

    public void lej(String r3) {
        this.qgq = r3;
    }

    public void nf(String r3) {
        this.lej = r3;
    }

    public void qam(String r3) {
        this.nih = r3;
    }

    public void nf(float r3) {
        this.jdl = r3;
    }

    public void qam(boolean r3) {
        this.nf = r3;
    }

    public static sh nf(JSONObject r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        sh r3 = new sh();
        r3.nf(r7.optString("url"));
        r3.qam(r7.optInt("materialPosition"));
        r3.nf(r7.optInt("showType"));
        r3.qam(r7.optBoolean("lpClickable", true));
        float r4 = yfq.nf(xp.qam(), (float) r7.optDouble("x"));
        float r5 = yfq.nf(xp.qam(), (float) r7.optDouble("y"));
        float r6 = yfq.nf(xp.qam(), (float) r7.optDouble("width"));
        float r8 = yfq.nf(xp.qam(), (float) r7.optDouble("height"));
        r3.qam(r4);
        r3.nf(r5);
        r3.lej(r6);
        r3.sh(r8);
        r3.lej(r7.optString(ViewHierarchyConstants.TAG_KEY));
        r3.qam(r7.optString("sessionID"));
        JSONObject r9 = r7.optJSONObject("materialDict");
        if (r9 == null) goto L8;
        r3.qam(r9);
    L8:
        return r3;
    }

    public void qam(float r3) {
        this.sh = r3;
    }

    public void qam(JSONObject r3) {
        this.xi = r3;
    }

    public boolean qam(float r3, float r4) {
        if (r3 >= wc()) goto L5;
        return false;
    L5:
        if (r3 <= (wc() + qgq())) goto L7;
        return false;
    L7:
        if (r4 >= no()) goto L9;
        return false;
    L9:
        if (r4 > (no() + xi())) goto L16;
        return true;
    L16:
        return false;
    }
}
