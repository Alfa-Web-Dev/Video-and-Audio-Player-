package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class o {
    public static void a(List<com.mbridge.msdk.foundation.entity.n> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == true) goto L31;
        Iterator<com.mbridge.msdk.foundation.entity.n> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L32;
        com.mbridge.msdk.foundation.entity.n r3 = r6.next();
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L12
        if (r3.w() == null) goto L15;
        r4.put("resource_type", r3.w());     // Catch: Throwable -> L12
    L15:
        if (r3.e() == null) goto L17;
        r4.put("creative", r3.e());     // Catch: Throwable -> L12
    L17:
        r4.put("key", r3.n());     // Catch: Throwable -> L12
        r4.put("result", r3.x());     // Catch: Throwable -> L12
        r4.put(TypedValues.TransitionType.S_DURATION, r3.g());     // Catch: Throwable -> L12
        r4.put(CampaignEx.JSON_KEY_VIDEO_SIZE, r3.D());     // Catch: Throwable -> L12
        r4.put(CampaignEx.JSON_KEY_VIDEO_LENGTHL, r3.C());     // Catch: Throwable -> L12
        r4.put("reason", r3.t());     // Catch: Throwable -> L12
        r4.put("cid", r3.d());     // Catch: Throwable -> L12
        r4.put(CampaignEx.JSON_KEY_VIDEO_URL, r3.E());     // Catch: Throwable -> L12
        r4.put("rid", r3.u());     // Catch: Throwable -> L12
        r4.put("rid_n", r3.v());     // Catch: Throwable -> L12
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L12
        r4.put("offer_url", r3.s());     // Catch: Throwable -> L12
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L20;
        r4.put("network_type", r3.q());     // Catch: Throwable -> L12
        r4.put("network_str", r3.r());     // Catch: Throwable -> L12
    L20:
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        goto L7
    L32:
        return;
    }

    public static void b(List<com.mbridge.msdk.foundation.entity.n> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L20;
        Iterator<com.mbridge.msdk.foundation.entity.n> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L21;
        com.mbridge.msdk.foundation.entity.n r3 = r5.next();
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L11
        r6.put("key", r3.n());     // Catch: Throwable -> L11
        r6.put("result", r3.x());     // Catch: Throwable -> L11
        r6.put(TypedValues.TransitionType.S_DURATION, r3.g());     // Catch: Throwable -> L11
        r6.put(CampaignEx.ENDCARD_URL, r3.i());     // Catch: Throwable -> L11
        r6.put("cid", r3.d());     // Catch: Throwable -> L11
        r6.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L11
        r6.put("reason", r3.t());     // Catch: Throwable -> L11
        r6.put("ad_type", r3.a());     // Catch: Throwable -> L11
        r6.put("rid", r3.u());     // Catch: Throwable -> L11
        r6.put("rid_n", r3.v());     // Catch: Throwable -> L11
        r6.put("type", r3.h());     // Catch: Throwable -> L11
        r6.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, r3.b());     // Catch: Throwable -> L11
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r6);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        goto L7
    L21:
        return;
    }

    public static void c(List<com.mbridge.msdk.foundation.entity.n> r3) {
        if (r3 == null) goto L17;
    L10:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    L4:
        if (r3.isEmpty() == true) goto L18;
        Iterator<com.mbridge.msdk.foundation.entity.n> r4 = r3.iterator();     // Catch: Throwable -> L10
    L7:
        if (r4.hasNext() == false) goto L19;
        a(r4.next());     // Catch: Throwable -> L10
        goto L7
    L19:
        return;
    L18:
        return;
    }

    public static void d(List<com.mbridge.msdk.foundation.entity.n> r4) {
        if (r4 == null) goto L21;
    L13:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    L4:
        if (r4.isEmpty() == true) goto L22;
        Iterator<com.mbridge.msdk.foundation.entity.n> r5 = r4.iterator();     // Catch: Throwable -> L13
    L6:
        if (r5.hasNext() == false) goto L23;
        com.mbridge.msdk.foundation.entity.n r3 = r5.next();     // Catch: Throwable -> L13
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L13
        r6.put("key", r3.n());     // Catch: Throwable -> L13
        r6.put("cid", r3.d());     // Catch: Throwable -> L13
        r6.put(CampaignEx.JSON_KEY_IMAGE_URL, r3.l());     // Catch: Throwable -> L13
        r6.put("reason", r3.t());     // Catch: Throwable -> L13
        r6.put("rid", r3.u());     // Catch: Throwable -> L13
        r6.put("rid_n", r3.v());     // Catch: Throwable -> L13
        r6.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L13
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L11;
        r6.put("network_type", r3.q());     // Catch: Throwable -> L13
    L11:
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r6);     // Catch: Throwable -> L13
        goto L6
    L23:
        return;
    L22:
        return;
    }

    public static void e(List<com.mbridge.msdk.foundation.entity.n> r4) {
        if (r4 == null) goto L21;
    L13:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    L4:
        if (r4.isEmpty() == true) goto L22;
        Iterator<com.mbridge.msdk.foundation.entity.n> r5 = r4.iterator();     // Catch: Throwable -> L13
    L6:
        if (r5.hasNext() == false) goto L23;
        com.mbridge.msdk.foundation.entity.n r3 = r5.next();     // Catch: Throwable -> L13
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L13
        r6.put("key", r3.n());     // Catch: Throwable -> L13
        r6.put("reason", r3.t());     // Catch: Throwable -> L13
        r6.put("cid", r3.d());     // Catch: Throwable -> L13
        r6.put(CampaignEx.JSON_KEY_VIDEO_URL, r3.E());     // Catch: Throwable -> L13
        r6.put("rid", r3.u());     // Catch: Throwable -> L13
        r6.put("rid_n", r3.v());     // Catch: Throwable -> L13
        r6.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L13
        r6.put("offer_url", r3.s());     // Catch: Throwable -> L13
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L11;
        r6.put("network_type", r3.q());     // Catch: Throwable -> L13
        r6.put("network_str", r3.r());     // Catch: Throwable -> L13
    L11:
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r6);     // Catch: Throwable -> L13
        goto L6
    L23:
        return;
    L22:
        return;
    }

    public static void f(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L16;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L11
        r4.put("key", r3.n());     // Catch: Throwable -> L11
        r4.put("result", r3.x());     // Catch: Throwable -> L11
        r4.put(TypedValues.TransitionType.S_DURATION, r3.g());     // Catch: Throwable -> L11
        r4.put("cid", r3.d());     // Catch: Throwable -> L11
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L11
        r4.put("reason", r3.t());     // Catch: Throwable -> L11
        r4.put("ad_type", r3.a());     // Catch: Throwable -> L11
        r4.put("rid", r3.u());     // Catch: Throwable -> L11
        r4.put("rid_n", r3.v());     // Catch: Throwable -> L11
        r4.put("network_type", r3.q());     // Catch: Throwable -> L11
        r4.put("mraid_type", r3.p());     // Catch: Throwable -> L11
        r4.put("devid", r3.f());     // Catch: Throwable -> L11
        r4.put("type", r3.h());     // Catch: Throwable -> L11
        if (r3.w() == null) goto L7;
        r4.put("resource_type", r3.w());     // Catch: Throwable -> L11
    L7:
        if (TextUtils.isEmpty(r3.i()) == true) goto L9;
        r4.put(CampaignEx.ENDCARD_URL, r3.i());     // Catch: Throwable -> L11
    L9:
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    }

    public static void g(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L19;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L14
        r4.put("key", r3.n());     // Catch: Throwable -> L14
        r4.put("result", r3.x());     // Catch: Throwable -> L14
        r4.put(TypedValues.TransitionType.S_DURATION, r3.g());     // Catch: Throwable -> L14
        r4.put("cid", r3.d());     // Catch: Throwable -> L14
        r4.put("reason", r3.t());     // Catch: Throwable -> L14
        r4.put("ad_type", r3.a());     // Catch: Throwable -> L14
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L14
        r4.put("devid", r3.f());     // Catch: Throwable -> L14
        r4.put("mraid_type", r3.p());     // Catch: Throwable -> L14
        r4.put("network_type", r3.q());     // Catch: Throwable -> L14
        r4.put("rid_n", r3.v());     // Catch: Throwable -> L14
        r4.put("rid", r3.u());     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r3.i()) == true) goto L7;
        r4.put(CampaignEx.ENDCARD_URL, r3.i());     // Catch: Throwable -> L14
    L7:
        if (TextUtils.isEmpty(r3.h()) == true) goto L10;
        r4.put("type", r3.h());     // Catch: Throwable -> L14
    L10:
        if (r3.w() == null) goto L12;
        r4.put("resource_type", r3.w());     // Catch: Throwable -> L14
    L12:
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    }

    public static void h(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L5
        r4.put("key", r3.n());     // Catch: Throwable -> L5
        r4.put("cid", r3.d());     // Catch: Throwable -> L5
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L5
        r4.put("network_type", r3.q());     // Catch: Throwable -> L5
        r4.put("mraid_type", r3.p());     // Catch: Throwable -> L5
        r4.put("rid_n", r3.v());     // Catch: Throwable -> L5
        r4.put("rid", r3.u());     // Catch: Throwable -> L5
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    }

    public static void i(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L13;
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L8
        r4.put("key", r3.n());     // Catch: Exception -> L8
        r4.put("error", v0.a(r3.j()));     // Catch: Exception -> L8
        r4.put("template_url", v0.a(r3.z()));     // Catch: Exception -> L8
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, v0.a(r3.B()));     // Catch: Exception -> L8
        r4.put("cid", v0.a(r3.d()));     // Catch: Exception -> L8
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L6;
        r4.put("network_str", r3.r());     // Catch: Exception -> L8
        r4.put("network_type", r3.q());     // Catch: Exception -> L8
    L6:
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        q0.b("VideoDataReport", e.getMessage());
        return;
    }

    public static void c(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L5
        r4.put("key", r3.n());     // Catch: Throwable -> L5
        r4.put("cid", r3.d());     // Catch: Throwable -> L5
        r4.put("rid", r3.u());     // Catch: Throwable -> L5
        r4.put("rid_n", r3.v());     // Catch: Throwable -> L5
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L5
        r4.put("network_type", r3.q());     // Catch: Throwable -> L5
        r4.put("mraid_type", r3.p());     // Catch: Throwable -> L5
        r4.put("platform", "1");     // Catch: Throwable -> L5
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    }

    public static void d(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L5
        r4.put("key", r3.n());     // Catch: Throwable -> L5
        r4.put("cid", r3.d());     // Catch: Throwable -> L5
        r4.put("rid", r3.u());     // Catch: Throwable -> L5
        r4.put("rid_n", r3.v());     // Catch: Throwable -> L5
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L5
        r4.put("reason", r3.t());     // Catch: Throwable -> L5
        r4.put("case", r3.c());     // Catch: Throwable -> L5
        r4.put("network_type", r3.q());     // Catch: Throwable -> L5
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    }

    public static void e(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L5
        r4.put("key", r3.n());     // Catch: Throwable -> L5
        r4.put("cid", r3.d());     // Catch: Throwable -> L5
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L5
        r4.put("network_type", r3.q());     // Catch: Throwable -> L5
        r4.put("rid", r3.u());     // Catch: Throwable -> L5
        r4.put("rid_n", r3.v());     // Catch: Throwable -> L5
        r4.put("reason", r3.t());     // Catch: Throwable -> L5
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return;
    }

    public static String b(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L14;
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L8
        r4.put("key", r3.n());     // Catch: Exception -> L8
        r4.put(NotificationCompat.CATEGORY_EVENT, v0.a(r3.k()));     // Catch: Exception -> L8
        r4.put("template", v0.a(r3.A()));     // Catch: Exception -> L8
        r4.put("layout", v0.a(r3.o()));     // Catch: Exception -> L8
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, v0.a(r3.B()));     // Catch: Exception -> L8
        r4.put("cid", v0.a(r3.d()));     // Catch: Exception -> L8
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L6;
        r4.put("network_str", r3.r());     // Catch: Exception -> L8
        r4.put("network_type", r3.q());     // Catch: Exception -> L8
    L6:
        return r4.toString();
    L8:
        e = move-exception;
        q0.b("VideoDataReport", e.getMessage());
        return "";
    L14:
        return "";
    }

    public static String f(List<com.mbridge.msdk.foundation.entity.n> r4) {
        if (r4 == null) goto L22;
    L13:
        th = move-exception;
        q0.b("VideoDataReport", th.getMessage());
        return null;
    L4:
        if (r4.isEmpty() == true) goto L23;
        Iterator<com.mbridge.msdk.foundation.entity.n> r5 = r4.iterator();     // Catch: Throwable -> L13
    L6:
        if (r5.hasNext() == false) goto L24;
        com.mbridge.msdk.foundation.entity.n r3 = r5.next();     // Catch: Throwable -> L13
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L13
        r6.put("key", r3.n());     // Catch: Throwable -> L13
        r6.put("cid", r3.d());     // Catch: Throwable -> L13
        r6.put("template_url", r3.z());     // Catch: Throwable -> L13
        r6.put("reason", r3.t());     // Catch: Throwable -> L13
        r6.put("rid", r3.u());     // Catch: Throwable -> L13
        r6.put("rid_n", r3.v());     // Catch: Throwable -> L13
        r6.put(MBridgeConstans.PROPERTIES_UNIT_ID, r3.B());     // Catch: Throwable -> L13
        r6.put("result", r3.x());     // Catch: Throwable -> L13
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L11;
        r6.put("network_type", r3.q());     // Catch: Throwable -> L13
    L11:
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r6);     // Catch: Throwable -> L13
        goto L6
    L24:
        return null;
    L23:
        return null;
    L22:
        return null;
    }

    public static void a(com.mbridge.msdk.foundation.entity.n r3) {
        if (r3 == null) goto L13;
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L8
        r4.put("key", r3.n());     // Catch: Exception -> L8
        r4.put(NotificationCompat.CATEGORY_EVENT, v0.a(r3.k()));     // Catch: Exception -> L8
        r4.put("template", v0.a(r3.A()));     // Catch: Exception -> L8
        r4.put("layout", v0.a(r3.o()));     // Catch: Exception -> L8
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, v0.a(r3.B()));     // Catch: Exception -> L8
        r4.put("cid", v0.a(r3.d()));     // Catch: Exception -> L8
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L6;
        r4.put("network_str", r3.r());     // Catch: Exception -> L8
        r4.put("network_type", r3.q());     // Catch: Exception -> L8
    L6:
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(r4);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        q0.b("VideoDataReport", e.getMessage());
        return;
    }
}
