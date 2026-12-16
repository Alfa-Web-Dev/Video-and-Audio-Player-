package com.mbridge.msdk.config.component.wei.model;

import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.config.component.common.file.b;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f52496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f52497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AdSession f52498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f52499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f52500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<Map<String, Object>> f52501i;

    public a(Map<String, Object> r3) {
        a(r3);
    }

    public void a(String r3) {
        this.f52496d = r3;
    }

    public void b(String r3) {
        this.f52495c = r3;
    }

    public String c() {
        return this.f52500h;
    }

    public void d(String r3) {
        this.f52493a = r3;
    }

    public void e(String r3) {
        this.f52497e = r3;
    }

    public String f() {
        return this.f52494b;
    }

    public String g() {
        return this.f52493a;
    }

    public String h() {
        return this.f52497e;
    }

    public boolean i() {
        return this.f52499g;
    }

    public AdSession a() {
        return this.f52498f;
    }

    public String b() {
        return this.f52496d;
    }

    public void c(String r3) {
        this.f52494b = r3;
    }

    public String d() {
        return this.f52495c;
    }

    public List<Map<String, Object>> e() {
        return this.f52501i;
    }

    public void a(List<Map<String, Object>> r3) {
        this.f52501i = r3;
    }

    public void a(Map<String, Object> r4) {
        if (r4 == null) goto L26;
        Object r3 = r4.get(c.b("116"));
        if (r3 == null) goto L13;
        String r5 = String.valueOf(r3);
        if (r5.contains(".zip") == false) goto L12;
        b r6 = com.mbridge.msdk.config.component.common.file.a.a(r5, 1, null);
        if (r6 == null) goto L12;
        if (r6.e() == false) goto L12;
        c(com.mbridge.msdk.config.component.common.file.a.a(r5, r6.d()));
    L12:
        d(r5);
    L13:
        Object r7 = r4.get(c.b("125"));
        if (r7 == null) goto L16;
        b(String.valueOf(r7));
    L16:
        Object r8 = r4.get(c.b(StatisticData.ERROR_CODE_NOT_FOUND));
        if (r8 == null) goto L19;
        a(String.valueOf(r8));
    L19:
        Object r9 = r4.get(c.b("123"));
        if (r9 == null) goto L22;
        e(String.valueOf(r9));
    L22:
        Object r10 = r4.get(c.b("127"));
        if ((r10 instanceof List) == false) goto L27;
        a((List) r10);
        return;
    L27:
        return;
    }
}
