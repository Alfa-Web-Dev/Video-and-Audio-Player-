package com.bytedance.sdk.openadsdk.core.settings;

import androidx.media3.muxer.WebmConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    public List<String> as;
    public int bb;
    public int cd;
    public int dvi;
    public int ev;
    public int fko;
    public int gow;
    public boolean hvj;
    public int jdl;
    public boolean jgs;
    public JSONObject kk;
    public int lej;
    public int mug;
    public int nf;
    public int nih;
    public int no;
    public int oe;
    public String qam;
    public int qgq;
    public int qi;
    public int qz;
    public int rmk;
    public int sh;
    public int sks;
    public boolean ssv;
    public int szh;
    public int vpf;
    public int wc;
    public int xb;
    public boolean xg;
    public int xi;
    public int xp;

    public nf(JSONObject r12) {
        this.nf = 1;
        this.lej = 1;
        this.sh = 2;
        this.jdl = 1;
        this.wc = 100;
        this.no = 0;
        this.qgq = 2;
        this.xi = 1;
        this.nih = 3;
        this.dvi = 30;
        this.oe = 30;
        this.mug = 1;
        this.cd = 1;
        this.qi = 2;
        this.rmk = 5000;
        this.xp = 2;
        this.qz = 3500;
        this.bb = 0;
        this.vpf = 5;
        this.jgs = false;
        this.ev = 0;
        this.sks = 2;
        this.gow = 0;
        this.szh = 0;
        this.xb = 5;
        this.hvj = true;
        this.xg = false;
        this.ssv = false;
        this.fko = -1;
        new JSONObject();
        this.kk = r12;
        if (r12 != null) goto L5;
        return;
    L5:
        this.qam = r12.optString("code_id");
        this.nf = r12.optInt("auto_play", 1);
        this.fko = r12.optInt("endcard_close_time", -1);
        this.lej = r12.optInt("voice_control", 1);
        this.sh = r12.optInt("rv_preload", 2);
        this.jdl = r12.optInt("nv_preload", 1);
        this.wc = Math.min(100, Math.max(0, r12.optInt("proportion_watching", 100)));
        this.no = r12.optInt("skip_time_displayed", 0);
        this.qgq = r12.optInt("video_skip_result", 2);
        this.xi = r12.optInt("reg_creative_control", 1);
        this.nih = r12.optInt("play_bar_show_time", 3);
        int r3 = r12.optInt("rv_skip_time", 30);
        this.dvi = r3;
        if (r3 >= 0) goto L8;
        this.dvi = 30;
    L8:
        this.mug = r12.optInt("voice_control", 1);
        this.cd = r12.optInt("if_show_win", 1);
        this.qi = r12.optInt("sp_preload", 2);
        this.rmk = r12.optInt("stop_time", 5000);
        this.xp = r12.optInt("native_playable_delay", 2);
        this.qz = r12.optInt("time_out_control", -1);
        this.bb = r12.optInt("playable_reward_type", 0);
        this.ev = r12.optInt("reward_is_callback", 0);
        int r4 = r12.optInt("iv_skip_time", 5);
        this.vpf = r4;
        if (r4 >= 0) goto L11;
        this.vpf = 5;
    L11:
        qam(r12.optJSONArray("parent_tpl_ids"));
        this.sks = r12.optInt("slot_type", 2);
        this.jgs = r12.optBoolean("close_on_click", false);
        this.gow = r12.optInt("allow_system_back", 0);
        this.szh = r12.optInt("splash_skip_time", 0);
        this.xb = r12.optInt("splash_image_count_down_time", 5);
        this.xg = r12.optBoolean("splash_count_down_time_off", false);
        this.ssv = r12.optBoolean("splash_close_on_click", false);
        this.hvj = r12.optBoolean("allow_mediaview_click", true);
        if (qam(this.lej) == true) goto L15;
        this.lej = 1;
    L15:
        if (qam(this.mug) == true) goto L17;
        this.mug = 1;
    L17:
        this.oe = r12.optInt("multi_rv_skip_time", 30);
    }

    private static boolean qam(int r3) {
        if (r3 != 1) goto L5;
    L9:
        return true;
    L5:
        if (r3 == 2) goto L9;
        return false;
    }

    public void qam(JSONArray r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.length() == 0) goto L18;
        this.as = new ArrayList();
        int r3 = 0;
    L14:
    L11:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "euoemQyoWsKUXtJP", "SOs5pQKubMmUfsdRpRWz", WebmConstants.MkvEbmlElement.PIXEL_WIDTH);
        return;
    L8:
        if (r3 >= r5.length()) goto L19;
        this.as.add(r5.get(r3).toString());     // Catch: Exception -> L11
        r3 = r3 + 1;
        goto L14
    L19:
        return;
    }

    public nf(String r5, int r6) {
        this.nf = 1;
        this.lej = 1;
        this.sh = 2;
        this.jdl = 1;
        this.wc = 100;
        this.no = 0;
        this.qgq = 2;
        this.xi = 1;
        this.nih = 3;
        this.dvi = 30;
        this.oe = 30;
        this.mug = 1;
        this.cd = 1;
        this.qi = 2;
        this.rmk = 5000;
        this.xp = 2;
        this.qz = 3500;
        this.bb = 0;
        this.vpf = 5;
        this.jgs = false;
        this.ev = 0;
        this.sks = 2;
        this.gow = 0;
        this.szh = 0;
        this.xb = 5;
        this.hvj = true;
        this.xg = false;
        this.ssv = false;
        this.fko = -1;
        this.kk = new JSONObject();
        this.qam = r5;
        this.lej = r6;
    }
}
