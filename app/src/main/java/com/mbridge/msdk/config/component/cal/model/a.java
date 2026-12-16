package com.mbridge.msdk.config.component.cal.model;

import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f51824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f51826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f51827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f51830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f51831h;

    public a(Map<String, Object> r3) {
        a(r3);
    }

    public void a(Map<String, Object> r3) {
        if (r3 == null) goto L33;
        Object r4 = r3.get(c.b(StatisticData.ERROR_CODE_NOT_FOUND));
        if (r4 == null) goto L6;
        this.f51824a = String.valueOf(r4);
    L6:
        Object r5 = r3.get(c.b("106"));
        if (r5 == null) goto L9;
        this.f51825b = String.valueOf(r5);
    L9:
        Object r6 = r3.get(c.b("103"));
        if ((r6 instanceof Map) == false) goto L12;
        this.f51826c = (Map) r6;
    L12:
        Object r7 = r3.get(c.b(StatisticData.ERROR_CODE_IO_ERROR));
        if (r7 == null) goto L15;
        this.f51827d = String.valueOf(r7);
    L15:
        Object r8 = r3.get(c.b("102"));
        if (r8 == null) goto L18;
        this.f51828e = String.valueOf(r8);
    L18:
        Object r9 = r3.get(c.b("104"));
        if ((r9 instanceof String) == false) goto L22;
        this.f51829f = Integer.parseInt(String.valueOf(r9));
    L22:
        if ((r9 instanceof Integer) == false) goto L24;
        this.f51829f = ((Integer) r9).intValue();
    L24:
        Object r10 = r3.get(c.b("115"));
        if ((r10 instanceof String) == false) goto L27;
        this.f51830g = String.valueOf(r10);
    L27:
        String r11 = String.valueOf(r3.get(c.b("init_status")));
        if (r11.equalsIgnoreCase("null") == true) goto L31;
        a(Integer.parseInt(r11));
        return;
    L31:
        a(1);
        return;
    }

    public String b() {
        return this.f51824a;
    }

    public String c() {
        return this.f51828e;
    }

    public int d() {
        return this.f51831h;
    }

    public int e() {
        return this.f51829f;
    }

    public Map<String, Object> f() {
        return this.f51826c;
    }

    public String g() {
        return this.f51825b;
    }

    public String a() {
        return this.f51830g;
    }

    public void a(int r3) {
        this.f51831h = r3;
    }
}
