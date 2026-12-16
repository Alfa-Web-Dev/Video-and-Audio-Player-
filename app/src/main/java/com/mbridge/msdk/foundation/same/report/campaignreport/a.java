package com.mbridge.msdk.foundation.same.report.campaignreport;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.tracker.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f53950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h f53951b;

    public a(h r3) {
        this.f53951b = r3;
        Context r4 = c.n().d();
        this.f53950a = r4;
        if (this.f53951b == null) goto L7;
        if (r4 == null) goto L8;
        int r5 = m0.s(r4);
        this.f53951b.c(r5);
        this.f53951b.a(m0.a(this.f53950a, r5));
        return;
    L8:
        return;
    }

    public void a() {
        if (this.f53951b == null) goto L12;
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L9
        r3.put("time", this.f53951b.f());     // Catch: Throwable -> L9
        r3.put(CampaignEx.JSON_KEY_HB, this.f53951b.i());     // Catch: Throwable -> L9
        r3.put("fb", this.f53951b.b());     // Catch: Throwable -> L9
        r3.put("num", this.f53951b.e());     // Catch: Throwable -> L9
        r3.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, this.f53951b.a());     // Catch: Throwable -> L9
        r3.put("timeout", this.f53951b.g());     // Catch: Throwable -> L9
        r3.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f53951b.h());     // Catch: Throwable -> L9
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L7;
        r3.put("network_type", this.f53951b.d());     // Catch: Throwable -> L9
        r3.put("network_str", this.f53951b.c());     // Catch: Throwable -> L9
    L7:
        e r4 = new e("2000006");     // Catch: Throwable -> L9
        r4.a(0);     // Catch: Throwable -> L9
        r4.b(0);     // Catch: Throwable -> L9
        r4.a(r3);     // Catch: Throwable -> L9
        r4.a(com.mbridge.msdk.foundation.same.report.c.d());     // Catch: Throwable -> L9
        d.b().d().d(r4);     // Catch: Throwable -> L9
        return;
    L13:
        return;
    }

    public void b(int r3) {
        h r4 = this.f53951b;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    public void c(int r3) {
        h r4 = this.f53951b;
        if (r4 == null) goto L6;
        r4.b(r3);
        return;
    }

    public void b(String r3) {
        h r4 = this.f53951b;
        if (r4 == null) goto L6;
        r4.c(r3);
        return;
    }

    public void a(int r3) {
        h r4 = this.f53951b;
        if (r4 == null) goto L6;
        r4.d(r3);
        return;
    }

    public void a(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        this.f53951b.b(r3);
        return;
    }
}
