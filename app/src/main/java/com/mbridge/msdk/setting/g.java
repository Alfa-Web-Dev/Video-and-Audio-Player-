package com.mbridge.msdk.setting;

import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class g extends b {
    public g() {
    }

    public static g D(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return null;
    L12:
        return b.b(new JSONObject(r3));
    L7:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b("Setting", "parseSetting", e);
    L11:
        return null;
    }

    public String P0() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
        r3.put("cc", k());     // Catch: Throwable -> L4
        r3.put("cfc", m());     // Catch: Throwable -> L4
        r3.put("cfb", F0());     // Catch: Throwable -> L4
        r3.put(CampaignEx.JSON_KEY_PLCT, b0());     // Catch: Throwable -> L4
        r3.put("awct", i());     // Catch: Throwable -> L4
        r3.put("rurl", M0());     // Catch: Throwable -> L4
        r3.put("ujds", N0());     // Catch: Throwable -> L4
        r3.put(CampaignEx.JSON_KEY_PLCTB, c0());     // Catch: Throwable -> L4
        r3.put("tcto", s0());     // Catch: Throwable -> L4
        r3.put("mv_wildcard", Q());     // Catch: Throwable -> L4
        r3.put("is_startup_crashsystem", F());     // Catch: Throwable -> L4
        r3.put("sfct", p0());     // Catch: Throwable -> L4
        r3.put("pcrn", X());     // Catch: Throwable -> L4
        r3.put("adct", e());     // Catch: Throwable -> L4
        r3.put("atrqt", h());     // Catch: Throwable -> L4
        r3.put("omsdkjs_url", V());     // Catch: Throwable -> L4
        r3.put("mcs", O());     // Catch: Throwable -> L4
        r3.put("GDPR_area", I0());     // Catch: Throwable -> L4
        r3.put("alrbs", f());     // Catch: Throwable -> L4
        r3.put(UserDataStore.CITY, u());     // Catch: Throwable -> L4
        r3.put("isDefault", E());     // Catch: Throwable -> L4
        r3.put("st_net", r0());     // Catch: Throwable -> L4
        r3.put("vtag", z0());     // Catch: Throwable -> L4
        return r3.toString();
    L4:
        th = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L12;
        q0.b("Setting", "toJSON", th);
        return null;
    L12:
        return null;
    }
}
