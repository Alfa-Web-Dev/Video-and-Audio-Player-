package com.mbridge.msdk.config.component.info.provider;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.config.component.info.provider.subprovider.b;
import com.mbridge.msdk.config.component.info.provider.subprovider.c;
import com.mbridge.msdk.config.component.info.provider.subprovider.d;
import com.mbridge.msdk.config.component.info.provider.subprovider.e;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Object> f52031g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<String, Object> f52032h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f52033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f52036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f52037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.info.provider.listener.a f52038f;

    static {
        f52031g = new HashMap();
        f52032h = new HashMap();
    }

    public a(int r3, int r4, int r5) {
        this.f52038f = new r0.a(this);
        this.f52033a = r3;
        this.f52034b = r4;
        this.f52035c = r5;
    }

    public static /* synthetic */ void a(a r3, Map r4) {
        r3.b(r4);
    }

    private /* synthetic */ void b(Map r3) {
        if (r3 == null) goto L5;
        a(r3);
        return;
    }

    public Map<String, Object> c() {
        String r3 = "";
        Context r4 = com.mbridge.msdk.foundation.controller.c.n().d();
        Map<String, Object> r5 = f52031g;
        if (r5.isEmpty() == true) goto L56;
        Map<String, Object> r6 = f52032h;
        if (r6.isEmpty() == true) goto L8;
        r5.putAll(r6);
        return r5;
    L8:
        a(com.mbridge.msdk.config.component.info.provider.subprovider.a.b().a(r4));
        return r5;
    L56:
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("524"), MBConfiguration.SDK_VERSION);     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("506"), "1");     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("567"), r4.getPackageName());     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("568"), this.f52036d.d(r4));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("569"), Integer.valueOf(this.f52036d.c(r4)));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("570"), "1");     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("571"), "1");     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("572"), this.f52036d.a(r4, r4.getPackageName()));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("573"), "2");     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("574"), Integer.valueOf(this.f52036d.j()));     // Catch: Throwable -> L16
        if (this.f52034b != 1) goto L38;
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("508"), this.f52036d.g());     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("579"), Integer.valueOf(this.f52036d.h()));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("503"), this.f52036d.f());     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("552"), this.f52036d.a());     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("551"), this.f52036d.d());     // Catch: Throwable -> L16
        if (e.d().f52060c.get() == true) goto L18;
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("522"), e.d().a());     // Catch: Throwable -> L16
    L19:
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("502"), this.f52036d.i());     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("532"), this.f52036d.h(r4) + "x" + this.f52036d.f(r4));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("631"), "");     // Catch: Throwable -> L16
        Map<String, Object> r7 = this.f52036d.e();     // Catch: Throwable -> L16
        if (r7 != null) goto L22;
    L24:
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("519"), Integer.valueOf(this.f52036d.o()));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("518"), Integer.valueOf(this.f52036d.n(r4)));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("520"), Integer.valueOf(this.f52036d.k()));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("566"), Integer.valueOf(this.f52036d.a(com.mbridge.msdk.foundation.controller.c.n().h())));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("515"), Long.valueOf(this.f52036d.b()));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("512"), Integer.valueOf(this.f52036d.l()));     // Catch: Throwable -> L16
        Map<String, String> r8 = this.f52036d.i(r4);     // Catch: Throwable -> L16
        if (r8 != null) goto L27;
    L36:
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("563"), this.f52036d.c());     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("562"), Integer.valueOf(this.f52036d.m(r4)));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("561"), this.f52036d.l(r4));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("560"), Integer.valueOf(this.f52036d.b(r4)));     // Catch: Throwable -> L16
        goto L38
    L27:
        if (r8.isEmpty() == true) goto L36;
        String r9 = r8.get("mnc");     // Catch: Throwable -> L16
        String r10 = r8.get("mcc");     // Catch: Throwable -> L16
        String r11 = com.mbridge.msdk.config.component.common.util.c.b("564");     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r9) == false) goto L31;
        r9 = "";
    L31:
        r5.put(r11, r9);     // Catch: Throwable -> L16
        String r12 = com.mbridge.msdk.config.component.common.util.c.b("565");     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r10) == true) goto L35;
        r3 = r10;
    L35:
        r5.put(r12, r3);     // Catch: Throwable -> L16
        goto L36
    L22:
        if (r7.isEmpty() == true) goto L24;
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("505"), r7.get("totalMem"));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("541"), r7.get("availMem"));     // Catch: Throwable -> L16
        goto L24
    L18:
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("522"), e.d().e());     // Catch: Throwable -> L16
    L38:
        if (this.f52035c != 1) goto L45;
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("516"), Float.valueOf(this.f52037e.c(r4)));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("510"), this.f52037e.b());     // Catch: Throwable -> L16
        Map<String, Object> r13 = this.f52037e.a();     // Catch: Throwable -> L16
        if (r13 == null) goto L45;
        if (r13.isEmpty() == true) goto L45;
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("555"), r13.get("totalSpace"));     // Catch: Throwable -> L16
        r5.put(com.mbridge.msdk.config.component.common.util.c.b("542"), r13.get("freeExternalSize"));     // Catch: Throwable -> L16
    L45:
        if (this.f52033a != 1) goto L55;
        Map<String, Object> r14 = f52032h;     // Catch: Throwable -> L16
        if (r14.isEmpty() == false) goto L50;
        a(com.mbridge.msdk.config.component.info.provider.subprovider.a.b().a(r4));     // Catch: Throwable -> L16
    L50:
        if (r14.isEmpty() == true) goto L55;
        r5.putAll(r14);     // Catch: Throwable -> L16
    L55:
        return f52031g;
    L16:
        th = move-exception;
        q0.b("DeviceInfoProvider", th.getMessage(), th);
        goto L55
    }

    public Map<String, Object> d() {
        HashMap r3 = new HashMap();
        Context r4 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Throwable -> L6
        if (this.f52034b != 1) goto L9;
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("513"), this.f52036d.e(r4));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("509"), this.f52036d.a(r4));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("531"), Integer.valueOf(this.f52036d.j(r4)));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("533"), this.f52036d.k(r4));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("557"), Integer.valueOf(this.f52036d.n()));     // Catch: Throwable -> L6
        HashMap<String, Object> r5 = this.f52036d.m();     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("553"), r5.get("available"));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("580"), r5.get("versionName"));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("581"), r5.get("versionCode"));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("538"), Integer.valueOf(m0.s(r4)));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("517"), b.e().f52051d);     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("559"), Integer.valueOf(b.e().f52052e));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("582"), Integer.valueOf(b.e().f52050c));     // Catch: Throwable -> L6
    L9:
        if (this.f52035c != 1) goto L11;
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("534"), Integer.valueOf(this.f52037e.d(r4)));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("535"), Integer.valueOf(this.f52037e.d(r4)));     // Catch: Throwable -> L6
        Map<String, Object> r6 = this.f52037e.a(r4);     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("536"), r6.get("charging"));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("535"), r6.get("batteryLevel"));     // Catch: Throwable -> L6
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("544"), this.f52037e.b(r4));     // Catch: Throwable -> L6
    L11:
        return r3;
    L6:
        th = move-exception;
        q0.b("DeviceInfoProvider", th.getMessage(), th);
        return r3;
    }

    public void e() {
        if (this.f52033a != 1) goto L6;
        a();
    L6:
        if (this.f52034b != 1) goto L8;
        b();
    L8:
        this.f52036d = new c();
        this.f52037e = new d();
        b.e().b();
    }

    private void b() {
        if (e.d().f52060c.get() == false) goto L8;
        Map<String, Object> r3 = f52031g;
        if (r3.containsKey(com.mbridge.msdk.config.component.common.util.c.b("522")) == true) goto L10;
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("522"), e.d().e());
        return;
    L10:
        return;
    L8:
        e.d().a(this.f52038f);
    }

    public String a(String r4) {
        Map<String, Object> r3 = f52031g;
        if (r3.isEmpty() == true) goto L8;
        Map<String, Object> r5 = f52032h;
        if (r5.isEmpty() == true) goto L8;
        r3.putAll(r5);
    L8:
        if (r3.containsKey(r4) == true) goto L10;
        Map<String, Object> r6 = f52032h;
        if (r6.containsKey(r4) == true) goto L14;
        Map<String, Object> r7 = d();
        if (r7.containsKey(r4) == true) goto L18;
        return "";
    L18:
        return String.valueOf(r7.get(r4));
    L14:
        return String.valueOf(r6.get(r4));
    L10:
        return String.valueOf(r3.get(r4));
    }

    private void a() {
        if (com.mbridge.msdk.config.component.info.provider.subprovider.a.b().f52046g.get() == true) goto L5;
        com.mbridge.msdk.config.component.info.provider.subprovider.a.b().a(this.f52038f);
        return;
    L5:
        if (f52032h.isEmpty() == false) goto L10;
        a(com.mbridge.msdk.config.component.info.provider.subprovider.a.b().a());
        return;
    }

    private void a(Map<String, Object> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.containsKey("adId") == false) goto L7;
        f52032h.put(com.mbridge.msdk.config.component.common.util.c.b("546"), r5.get("adId"));
    L7:
        if (r5.containsKey("adIdB64") == false) goto L10;
        f52032h.put(com.mbridge.msdk.config.component.common.util.c.b("547"), r5.get("adIdB64"));
    L10:
        if (r5.containsKey("adIdLimit") == false) goto L13;
        f52032h.put(com.mbridge.msdk.config.component.common.util.c.b("548"), r5.get("adIdLimit"));
    L13:
        if (r5.containsKey("amazonIdInfo") == false) goto L17;
        Map<String, Object> r3 = f52032h;
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("549"), r5.get("amazonIdInfoB64"));
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("550"), r5.get("amazonIdInfo"));
        return;
    }
}
