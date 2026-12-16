package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53949a = "c";

    class a implements com.mbridge.msdk.tracker.h {
        a() {
        }

        @Override // com.mbridge.msdk.tracker.h
        public JSONObject a(com.mbridge.msdk.tracker.e r9) {
            String r3 = "";
            if (r9 != null) goto L6;
            return null;
        L6:
            JSONObject r5 = r9.i();
            if (r5 != null) goto L36;
            r5 = new JSONObject();
        L36:
            r5.put("key", r9.g());     // Catch: Exception -> L12
            Context r10 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Exception -> L12
            int r6 = m0.s(r10);     // Catch: Exception -> L12
            if (r5.has("network_type") == true) goto L15;
            r5.put("network_type", r6);     // Catch: Exception -> L12
            r5.put("network_str", m0.a(r10, r6));     // Catch: Exception -> L12
        L15:
            if (r5.has("st") == true) goto L17;
            r5.put("st", System.currentTimeMillis());     // Catch: Exception -> L12
        L17:
            String r11 = r5.optString(MBridgeConstans.PROPERTIES_UNIT_ID, "");     // Catch: Exception -> L12
            if (TextUtils.isEmpty(r11) == true) goto L24;
            String r12 = com.mbridge.msdk.foundation.controller.a.f53421r.get(r11);     // Catch: Exception -> L12
            if (r12 == null) goto L22;
            r3 = r12;
        L22:
            r5.put("u_stid", r3);     // Catch: Exception -> L12
        L24:
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V) == true) goto L29;
            if (r5.has(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B) == true) goto L29;
            r5.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, com.mbridge.msdk.foundation.same.a.V);     // Catch: Exception -> L12
        L29:
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f53763g) == false) goto L31;
        L33:
            return r5;
        L31:
            if (r5.has("c") == true) goto L33;
            r5.put("c", com.mbridge.msdk.foundation.same.a.f53763g);     // Catch: Exception -> L12
        L12:
            e = move-exception;
            q0.b(c.a(), e.getMessage());
            return r5;
        }
    }

    static {
    }

    static /* synthetic */ String a() {
        return f53949a;
    }

    public static JSONObject b() {
        return com.mbridge.msdk.foundation.same.report.a.a();
    }

    public static com.mbridge.msdk.tracker.f c() {
        return new com.mbridge.msdk.tracker.n();
    }

    public static com.mbridge.msdk.tracker.h d() {
        return new a();
    }

    public static boolean a(String r3) {
        com.mbridge.msdk.setting.g r4 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        if (r4 != null) goto L7;
        return true;
    L7:
        return b.a(r4, r3);
    }

    public static void a(JSONObject r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L8;
        r3.remove("model");
        r3.remove("brand");
        r3.remove("screen_size");
        r3.remove("sub_ip");
        r3.remove("network_type");
        r3.remove("useragent");
        r3.remove("ua");
        r3.remove(IjkMediaMeta.IJKM_KEY_LANGUAGE);
        r3.remove("network_str");
        r3.remove("mnc");
        r3.remove("mcc");
        r3.remove("os_version");
        r3.remove("gp_version");
        r3.remove("country_code");
    L8:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) == true) goto L11;
        r3.remove(com.mbridge.msdk.foundation.same.net.wrapper.e.f53925d);
        r3.remove(com.mbridge.msdk.foundation.same.net.wrapper.e.f53926e);
        r3.remove("power_rate");
        r3.remove("charging");
        r3.remove("timezone");
    L11:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == true) goto L14;
        r3.remove("gaid");
        r3.remove("gaid2");
        r3.remove("oaid");
        r3.remove("az_aid_info");
        return;
    }
}
