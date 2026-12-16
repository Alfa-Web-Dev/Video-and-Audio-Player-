package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f53606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f53607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f53608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f53609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f53610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f53611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f53612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f53613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f53614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f53615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f53616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f53617q;

    public e() {
    }

    public String a() {
        return this.f53601a;
    }

    public String b() {
        return this.f53603c;
    }

    public int c() {
        return this.f53604d;
    }

    public String d() {
        return this.f53602b;
    }

    public void e(int r3) {
        this.f53613m = r3;
    }

    public void f(int r3) {
        this.f53616p = r3;
    }

    public String g() {
        return this.f53607g;
    }

    public void h(String r3) {
        this.f53612l = r3;
    }

    public void i(String r3) {
        this.f53614n = r3;
    }

    public String j() {
        return this.f53610j;
    }

    public void k(String r3) {
        this.f53617q = r3;
    }

    public String l() {
        return this.f53612l;
    }

    public int m() {
        return this.f53613m;
    }

    public String n() {
        return this.f53614n;
    }

    public String o() {
        return this.f53615o;
    }

    public int p() {
        return this.f53616p;
    }

    public String q() {
        return this.f53617q;
    }

    public String toString() {
        return "ClickTime [campaignId=" + this.f53601a + ", click_duration=" + this.f53602b + ", lastUrl=" + this.f53610j + ", code=" + this.f53605e + ", excepiton=" + this.f53607g + ", header=" + this.f53608h + ", content=" + this.f53606f + ", type=" + this.f53616p + ", click_type=" + this.f53604d + "]";
    }

    public void a(int r3) {
        this.f53604d = r3;
    }

    public void b(String r3) {
        this.f53603c = r3;
    }

    public void c(int r3) {
        this.f53609i = r3;
    }

    public void d(int r3) {
        this.f53611k = r3;
    }

    public int e() {
        return this.f53605e;
    }

    public String f() {
        return this.f53606f;
    }

    public void g(String r3) {
        this.f53610j = r3;
    }

    public String h() {
        return this.f53608h;
    }

    public int i() {
        return this.f53609i;
    }

    public void j(String r3) {
        this.f53615o = r3;
    }

    public int k() {
        return this.f53611k;
    }

    public void a(String r3) {
        this.f53601a = r3;
    }

    public void b(int r3) {
        this.f53605e = r3;
    }

    public void c(String r3) {
        this.f53602b = r3;
    }

    public void d(String r3) {
        this.f53606f = r3;
    }

    public void e(String r3) {
        this.f53607g = r3;
    }

    public void f(String r3) {
        this.f53608h = r3;
    }

    public static JSONObject a(e r4) {
        if (r4 == null) goto L14;
        String r3 = r4.j();
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L8
        r5.put("rid", r4.n());     // Catch: Throwable -> L8
        r5.put("rid_n", r4.o());     // Catch: Throwable -> L8
        r5.put("click_type", r4.c());     // Catch: Throwable -> L8
        r5.put("type", r4.p());     // Catch: Throwable -> L8
        r5.put("cid", r4.a());     // Catch: Throwable -> L8
        r5.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLICK_DURATION, r4.d());     // Catch: Throwable -> L8
        r5.put("key", "2000012");     // Catch: Throwable -> L8
        r5.put(MBridgeConstans.PROPERTIES_UNIT_ID, r4.q());     // Catch: Throwable -> L8
        r5.put("last_url", r3);     // Catch: Throwable -> L8
        r5.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, r4.e());     // Catch: Throwable -> L8
        r5.put("exception", r4.g());     // Catch: Throwable -> L8
        r5.put(CampaignEx.JSON_KEY_LANDING_TYPE, r4.i());     // Catch: Throwable -> L8
        r5.put(CampaignEx.JSON_KEY_LINK_TYPE, r4.k());     // Catch: Throwable -> L8
        r5.put("click_time", r4.b());     // Catch: Throwable -> L8
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L7;
        r5.put("network_type", r4.m());     // Catch: Throwable -> L8
        r5.put("network_str", r4.l());     // Catch: Throwable -> L8
    L7:
        return r5;
    L8:
        th = move-exception;
        q0.b("ClickTime", th.getMessage());
        return null;
    L14:
        return null;
    }

    public static ArrayList<JSONObject> a(List<e> r5) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (r5.isEmpty() == true) goto L34;
        ArrayList<JSONObject> r3 = new ArrayList();
        Iterator<e> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L24;
        e r4 = r6.next();
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L12
        r7.put("rid", r4.n());     // Catch: Throwable -> L12
        r7.put("rid_n", r4.o());     // Catch: Throwable -> L12
        r7.put("cid", r4.a());     // Catch: Throwable -> L12
        r7.put("click_type", r4.c());     // Catch: Throwable -> L12
        r7.put("type", r4.p());     // Catch: Throwable -> L12
        r7.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLICK_DURATION, r4.d());     // Catch: Throwable -> L12
        r7.put("key", "2000013");     // Catch: Throwable -> L12
        r7.put(MBridgeConstans.PROPERTIES_UNIT_ID, r4.q());     // Catch: Throwable -> L12
        r7.put("last_url", r4.j());     // Catch: Throwable -> L12
        r7.put(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, r4.f());     // Catch: Throwable -> L12
        r7.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, r4.e());     // Catch: Throwable -> L12
        r7.put("exception", r4.g());     // Catch: Throwable -> L12
        r7.put("header", r4.h());     // Catch: Throwable -> L12
        r7.put(CampaignEx.JSON_KEY_LANDING_TYPE, r4.i());     // Catch: Throwable -> L12
        r7.put(CampaignEx.JSON_KEY_LINK_TYPE, r4.k());     // Catch: Throwable -> L12
        r7.put("click_time", r4.b());     // Catch: Throwable -> L12
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L14;
        r7.put("network_type", r4.m());     // Catch: Throwable -> L12
        r7.put("network_str", r4.l());     // Catch: Throwable -> L12
    L14:
        String r8 = r4.q();     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r8) == true) goto L21;
        String r9 = com.mbridge.msdk.foundation.controller.a.f53421r.get(r8);     // Catch: Throwable -> L12
        if (r9 != null) goto L20;
        r9 = "";
    L20:
        r7.put("u_stid", r9);     // Catch: Throwable -> L12
    L21:
        r3.add(r7);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        q0.b("ClickTime", th.getMessage());
        goto L7
    L24:
        return r3;
    L34:
        return null;
    }
}
