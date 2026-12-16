package com.bytedance.sdk.openadsdk.core.model;

import android.content.Intent;
import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class hvj {
    private int dvi;
    private String jdl;
    private int lej;
    private String nf;
    private String nih;
    private String no;
    private String qam;
    private int qgq;
    private int sh;
    private String wc;
    private String xi;

    public hvj() {
    }

    public JSONObject dvi() {
        JSONObject r3 = new JSONObject();
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dOsguAy4bMs=", "T+EHpiySRsWKT9RJ", Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE);
        com.bytedance.sdk.component.utils.vpf.lej("OemModel", th.getMessage());
        return null;
    L4:
        if (TextUtils.isEmpty(this.qam) == true) goto L9;
        r3.put("market_dpl", this.qam);     // Catch: Throwable -> L6
    L9:
        if (TextUtils.isEmpty(this.nf) == true) goto L12;
        r3.put("market_dpl_auto", this.nf);     // Catch: Throwable -> L6
    L12:
        if (TextUtils.isEmpty(this.jdl) == true) goto L15;
        r3.put("market_pkg", this.jdl);     // Catch: Throwable -> L6
    L15:
        if (TextUtils.isEmpty(this.no) == true) goto L18;
        r3.put("app_pkg", this.no);     // Catch: Throwable -> L6
    L18:
        if (TextUtils.isEmpty(this.wc) == true) goto L20;
        r3.put("regex", this.wc);     // Catch: Throwable -> L6
    L20:
        r3.put("exec_type", this.lej);     // Catch: Throwable -> L6
        r3.put("oem_vendor_type", this.sh);     // Catch: Throwable -> L6
        r3.put("overlay", this.qgq);     // Catch: Throwable -> L6
        r3.put("gp_card", this.dvi);     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(this.xi) == true) goto L24;
        r3.put("caller_id", this.xi);     // Catch: Throwable -> L6
    L24:
        if (TextUtils.isEmpty(this.nih) == true) goto L26;
        r3.put("ext_map", this.nih);     // Catch: Throwable -> L6
    L26:
        return r3;
    }

    public String jdl() {
        return this.wc;
    }

    public String lej() {
        return this.xi;
    }

    public int nf() {
        return this.qgq;
    }

    public String nih() {
        if (this.lej != 2) goto L7;
        return this.nf;
    L7:
        return this.qam;
    }

    public void no(String r3) {
        this.nf = r3;
    }

    public String qam() {
        return this.no;
    }

    public boolean qgq() {
        if (this.sh != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public String sh() {
        return this.jdl;
    }

    public void wc(String r3) {
        this.qam = r3;
    }

    public boolean xi() {
        if (this.dvi != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public void jdl(String r3) {
        this.wc = r3;
    }

    public void lej(String r3) {
        this.nih = r3;
    }

    public void nf(int r3) {
        this.qgq = r3;
    }

    public boolean no() {
        if (this.sh != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public void qam(String r3) {
        this.no = r3;
    }

    public void sh(String r3) {
        this.jdl = r3;
    }

    public int wc() {
        return this.sh;
    }

    public void lej(int r3) {
        this.lej = r3;
    }

    public void nf(String r3) {
        this.xi = r3;
    }

    public void qam(int r3) {
        this.dvi = r3;
    }

    public void sh(int r3) {
        this.sh = r3;
    }

    public static hvj qam(JSONObject r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        hvj r3 = new hvj();
        r3.wc(r6.optString("market_dpl", ""));     // Catch: Throwable -> L8
        r3.no(r6.optString("market_dpl_auto", ""));     // Catch: Throwable -> L8
        r3.lej(r6.optInt("exec_type", 0));     // Catch: Throwable -> L8
        r3.sh(r6.optInt("oem_vendor_type", 0));     // Catch: Throwable -> L8
        r3.sh(r6.optString("market_pkg", ""));     // Catch: Throwable -> L8
        r3.jdl(r6.optString("regex", ""));     // Catch: Throwable -> L8
        r3.nf(r6.optInt("overlay", 1));     // Catch: Throwable -> L8
        r3.nf(r6.optString("caller_id", ""));     // Catch: Throwable -> L8
        r3.lej(r6.optString("ext_map", null));     // Catch: Throwable -> L8
        r3.qam(r6.optInt("gp_card", 0));     // Catch: Throwable -> L8
        r3.qam(r6.optString("app_pkg", ""));     // Catch: Throwable -> L8
        return r3;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dOsguAy4bMs=", "WPwolBe5RuKtZ9hZiR2CMXH9Ips=", 175);
        com.bytedance.sdk.component.utils.vpf.lej("OemModel", th.getMessage());
        return r3;
    }

    public void qam(Intent r6) {
        if (TextUtils.isEmpty(this.nih) == true) goto L52;
        JSONObject r3 = new JSONObject(this.nih);     // Catch: Throwable -> L10
        Iterator<String> r4 = r3.keys();     // Catch: Throwable -> L10
    L5:
        if (r4.hasNext() == false) goto L53;
        String r5 = r4.next();     // Catch: Throwable -> L10
        Object r7 = r3.get(r5);     // Catch: Throwable -> L10
        if ((r7 instanceof String) == true) goto L9;
        if ((r7 instanceof Integer) == true) goto L14;
        if ((r7 instanceof Boolean) == true) goto L17;
        if ((r7 instanceof Long) == true) goto L20;
        if ((r7 instanceof Double) == true) goto L23;
        if ((r7 instanceof Float) == false) goto L5;
        r6.putExtra(r5, (Float) r7);     // Catch: Throwable -> L10
        goto L5
    L23:
        r6.putExtra(r5, (Double) r7);     // Catch: Throwable -> L10
        goto L5
    L20:
        r6.putExtra(r5, (Long) r7);     // Catch: Throwable -> L10
        goto L5
    L17:
        r6.putExtra(r5, (Boolean) r7);     // Catch: Throwable -> L10
        goto L5
    L14:
        r6.putExtra(r5, (Integer) r7);     // Catch: Throwable -> L10
        goto L5
    L9:
        r6.putExtra(r5, (String) r7);     // Catch: Throwable -> L10
        goto L5
    L53:
        return;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dOsguAy4bMs=", "XechmSqyfcKOXuBUmBmFME/DLIU=", MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3);
        return;
    }
}
