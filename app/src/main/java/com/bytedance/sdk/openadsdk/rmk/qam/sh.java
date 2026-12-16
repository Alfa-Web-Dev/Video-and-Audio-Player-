package com.bytedance.sdk.openadsdk.rmk.qam;

import android.os.Build;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.component.utils.qz;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.nih;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.rmk.qam.sh;
import com.bytedance.sdk.openadsdk.utils.wr;
import com.bytedance.sdk.openadsdk.utils.xb;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sh<T extends sh> implements lej {
    private String dvi;
    private long jdl;
    private String lej;
    private String mug;
    private String nf;
    private String nih;
    private String no;
    private String oe;
    private String qam;
    private int qgq;
    private final String sh;
    private int wc;
    private String xi;

    private sh() {
        this.sh = BuildConfig.VERSION_NAME;
        this.jdl = System.currentTimeMillis() / 1000;
        this.wc = 0;
        this.qgq = 0;
        this.mug = xb.qam();     // Catch: Throwable -> L5
        return;
    L5:
        this.mug = "default";
    }

    public static sh<sh> nf() {
        return new sh();
    }

    private JSONObject qi() {
        JSONObject r3 = new JSONObject();
        r3.put("os", 1);     // Catch: Throwable -> L5
        r3.put("model", Build.MODEL);     // Catch: Throwable -> L5
        r3.put("vendor", Build.MANUFACTURER);     // Catch: Throwable -> L5
        r3.put("package_name", wr.wc());     // Catch: Throwable -> L5
        r3.put("ua", wr.sh());     // Catch: Throwable -> L5
    L4:
        return r3;
    }

    private T rmk() {
        return this;
    }

    public String cd() {
        return this.oe;
    }

    public int dvi() {
        return this.qgq;
    }

    public String jdl() {
        return this.nf;
    }

    public String lej() {
        return this.qam;
    }

    public String mug() {
        return this.nih;
    }

    public String nih() {
        return this.no;
    }

    public String no() {
        if (TextUtils.isEmpty(BuildConfig.VERSION_NAME) == false) goto L6;
        return "";
    L6:
        return BuildConfig.VERSION_NAME;
    }

    public String oe() {
        return this.xi;
    }

    @Override // com.bytedance.sdk.openadsdk.rmk.qam.lej
    public JSONObject qam() {
        JSONObject r3 = new JSONObject();
        r3.put("ad_sdk_version", no());     // Catch: Throwable -> L6
        r3.put("app_version", wr.qgq());     // Catch: Throwable -> L6
        r3.put(CampaignEx.JSON_KEY_TIMESTAMP, qgq());     // Catch: Throwable -> L6
        r3.put("conn_type", qz.nf(xp.qam()));     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(nih.nf().sh()) == false) goto L8;
        String r4 = "";
    L9:
        r3.put("appid", r4);     // Catch: Throwable -> L6
        r3.put("device_info", qi());     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(lej()) == true) goto L12;
        r3.put("type", lej());     // Catch: Throwable -> L6
    L12:
        r3.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, dvi());     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(oe()) == true) goto L16;
        r3.put("error_msg", oe());     // Catch: Throwable -> L6
    L16:
        if (TextUtils.isEmpty(jdl()) == true) goto L19;
        r3.put("rit", jdl());     // Catch: Throwable -> L6
    L19:
        if (TextUtils.isEmpty(wc()) == true) goto L22;
        r3.put(CampaignEx.JSON_KEY_CREATIVE_ID, wc());     // Catch: Throwable -> L6
    L22:
        if (xi() <= 0) goto L25;
        r3.put("adtype", xi());     // Catch: Throwable -> L6
    L25:
        if (TextUtils.isEmpty(nih()) == true) goto L28;
        r3.put("req_id", nih());     // Catch: Throwable -> L6
    L28:
        if (TextUtils.isEmpty(mug()) == true) goto L30;
        r3.put("extra", mug());     // Catch: Throwable -> L6
    L30:
        String r5 = sh();     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r5) == false) goto L51;
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L6
    L38:
        if (r6 == null) goto L41;
        r6.put("os_version_int", Build.VERSION.SDK_INT);     // Catch: Throwable -> L6
        r6.put("pangle_client_unique_id", "pangle-" + this.mug + "-" + System.currentTimeMillis());     // Catch: Throwable -> L6
        r3.put("event_extra", r6.toString());     // Catch: Throwable -> L6
    L44:
        if (TextUtils.isEmpty(cd()) == true) goto L48;
        r3.put(TypedValues.TransitionType.S_DURATION, cd());     // Catch: Throwable -> L6
    L48:
        return r3;
    L41:
        if (TextUtils.isEmpty(r5) == true) goto L44;
        r3.put("event_extra", r5);     // Catch: Throwable -> L6
        goto L44
    L51:
        r6 = new JSONObject(r5);     // Catch: Throwable -> L36
    L36:
        r6 = null;
        goto L38
    L8:
        r4 = nih.nf().sh();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        vpf.lej("LogStatsBase", th.getMessage());
        goto L48
    }

    public long qgq() {
        return this.jdl;
    }

    public String sh() {
        return this.dvi;
    }

    public String wc() {
        return this.lej;
    }

    public int xi() {
        return this.wc;
    }

    public T jdl(String r3) {
        this.no = r3;
        return (T) rmk();
    }

    public T lej(String r3) {
        this.nf = r3;
        return (T) rmk();
    }

    public T nf(String r3) {
        this.dvi = r3;
        return (T) rmk();
    }

    public T no(String r3) {
        this.nih = r3;
        return (T) rmk();
    }

    public T qgq(String r3) {
        this.oe = r3;
        return (T) rmk();
    }

    public T sh(String r3) {
        this.lej = r3;
        return (T) rmk();
    }

    public T wc(String r3) {
        this.xi = r3;
        return (T) rmk();
    }

    public T nf(int r3) {
        this.qgq = r3;
        return (T) rmk();
    }

    public T qam(String r3) {
        this.qam = r3;
        return (T) rmk();
    }

    public T qam(int r3) {
        this.wc = r3;
        return (T) rmk();
    }
}
