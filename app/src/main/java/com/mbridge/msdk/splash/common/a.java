package com.mbridge.msdk.splash.common;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f55800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f55801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f55802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f55803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f55804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f55805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f55806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f55807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f55808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f55809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f55810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f55811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f55812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f55813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f55814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f55815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f55816q;

    public a(Context r3) {
        this.f55802c = "android";
        this.f55800a = m0.u();
        this.f55801b = m0.r();
        this.f55803d = g.d();
        int r4 = m0.s(r3);
        this.f55804e = String.valueOf(r4);
        this.f55805f = m0.a(r3, r4);
        this.f55806g = m0.l(r3);
        this.f55807h = com.mbridge.msdk.foundation.controller.c.n().c();
        this.f55808i = com.mbridge.msdk.foundation.controller.c.n().b();
        this.f55809j = String.valueOf(v0.g(r3));
        this.f55810k = String.valueOf(v0.f(r3));
        this.f55812m = String.valueOf(v0.d(r3));
        if (r3.getResources().getConfiguration().orientation != 2) goto L5;
        this.f55811l = "landscape";
    L6:
        this.f55813n = m0.w();
        this.f55814o = g.e();
        this.f55815p = g.a();
        this.f55816q = com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? 1 : 0;
        return;
    L5:
        this.f55811l = "portrait";
        goto L6
    }

    public JSONObject a() {
        JSONObject r3 = new JSONObject();
    L6:
        e = move-exception;
        q0.b("BaseDeviceInfo", e.getMessage());
        return r3;
    L4:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L8;
        r3.put("device", this.f55800a);     // Catch: JSONException -> L6
        r3.put("system_version", this.f55801b);     // Catch: JSONException -> L6
        r3.put("network_type", this.f55804e);     // Catch: JSONException -> L6
        r3.put("network_type_str", this.f55805f);     // Catch: JSONException -> L6
        r3.put("device_ua", this.f55806g);     // Catch: JSONException -> L6
        r3.put("has_wx", m0.E(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: JSONException -> L6
        r3.put("integrated_wx", m0.G());     // Catch: JSONException -> L6
        r3.put("mnc", m0.r(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: JSONException -> L6
        r3.put("mcc", m0.q(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: JSONException -> L6
        r3.put("adid_limit", this.f55815p);     // Catch: JSONException -> L6
        r3.put("adid_limit_dev", this.f55816q);     // Catch: JSONException -> L6
    L8:
        r3.put("plantform", this.f55802c);     // Catch: JSONException -> L6
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == false) goto L11;
        r3.put("google_ad_id", this.f55803d);     // Catch: JSONException -> L6
        r3.put("az_aid_info", this.f55814o);     // Catch: JSONException -> L6
    L11:
        r3.put("appkey", this.f55807h);     // Catch: JSONException -> L6
        r3.put("appId", this.f55808i);     // Catch: JSONException -> L6
        r3.put("screen_width", this.f55809j);     // Catch: JSONException -> L6
        r3.put("screen_height", this.f55810k);     // Catch: JSONException -> L6
        r3.put("orientation", this.f55811l);     // Catch: JSONException -> L6
        r3.put("scale", this.f55812m);     // Catch: JSONException -> L6
        if (m0.A() == 0) goto L14;
        r3.put("tun", m0.A());     // Catch: JSONException -> L6
    L14:
        r3.put("f", this.f55813n);     // Catch: JSONException -> L6
        if (DomainNameUtils.getInstance().isExcludeCNDomain() == false) goto L17;
        r3.put("re_domain", "1");     // Catch: JSONException -> L6
    L17:
        return r3;
    }
}
