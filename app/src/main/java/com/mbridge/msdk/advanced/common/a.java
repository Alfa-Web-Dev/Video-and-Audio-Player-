package com.mbridge.msdk.advanced.common;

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
    public String f51388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f51389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f51390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f51391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f51392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f51393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f51394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f51395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f51396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f51397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f51398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f51399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f51400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f51401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f51402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f51403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f51404q;

    public a(Context r3) {
        this.f51390c = "android";
        this.f51388a = m0.u();
        this.f51389b = m0.r();
        this.f51391d = g.d();
        int r4 = m0.s(r3);
        this.f51392e = String.valueOf(r4);
        this.f51393f = m0.a(r3, r4);
        this.f51394g = m0.l(r3);
        this.f51395h = com.mbridge.msdk.foundation.controller.c.n().c();
        this.f51396i = com.mbridge.msdk.foundation.controller.c.n().b();
        this.f51397j = String.valueOf(v0.g(r3));
        this.f51398k = String.valueOf(v0.f(r3));
        this.f51400m = String.valueOf(v0.d(r3));
        if (r3.getResources().getConfiguration().orientation != 2) goto L5;
        this.f51399l = "landscape";
    L6:
        this.f51401n = m0.w();
        this.f51402o = g.e();
        this.f51403p = g.a();
        this.f51404q = com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? 1 : 0;
        return;
    L5:
        this.f51399l = "portrait";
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
        r3.put("device", this.f51388a);     // Catch: JSONException -> L6
        r3.put("system_version", this.f51389b);     // Catch: JSONException -> L6
        r3.put("network_type", this.f51392e);     // Catch: JSONException -> L6
        r3.put("network_type_str", this.f51393f);     // Catch: JSONException -> L6
        r3.put("device_ua", this.f51394g);     // Catch: JSONException -> L6
        r3.put("has_wx", m0.E(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: JSONException -> L6
        r3.put("integrated_wx", m0.G());     // Catch: JSONException -> L6
        r3.put("opensdk_ver", m0.D() + "");     // Catch: JSONException -> L6
        r3.put("wx_api_ver", m0.e(com.mbridge.msdk.foundation.controller.c.n().j()) + "");     // Catch: JSONException -> L6
        r3.put("mnc", m0.r(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: JSONException -> L6
        r3.put("mcc", m0.q(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: JSONException -> L6
        r3.put("adid_limit", this.f51403p);     // Catch: JSONException -> L6
        r3.put("adid_limit_dev", this.f51404q);     // Catch: JSONException -> L6
    L8:
        r3.put("plantform", this.f51390c);     // Catch: JSONException -> L6
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == false) goto L11;
        r3.put("google_ad_id", this.f51391d);     // Catch: JSONException -> L6
        r3.put("az_aid_info", this.f51402o);     // Catch: JSONException -> L6
    L11:
        r3.put("appkey", this.f51395h);     // Catch: JSONException -> L6
        r3.put("appId", this.f51396i);     // Catch: JSONException -> L6
        r3.put("screen_width", this.f51397j);     // Catch: JSONException -> L6
        r3.put("screen_height", this.f51398k);     // Catch: JSONException -> L6
        r3.put("orientation", this.f51399l);     // Catch: JSONException -> L6
        r3.put("scale", this.f51400m);     // Catch: JSONException -> L6
        if (m0.A() == 0) goto L14;
        r3.put("tun", m0.A());     // Catch: JSONException -> L6
    L14:
        r3.put("f", this.f51401n);     // Catch: JSONException -> L6
        if (DomainNameUtils.getInstance().isExcludeCNDomain() == false) goto L17;
        r3.put("re_domain", "1");     // Catch: JSONException -> L6
    L17:
        return r3;
    }
}
