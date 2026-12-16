package com.mbridge.msdk.config.component.log.model;

import com.mbridge.msdk.config.component.common.util.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f52264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Object> f52271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Object> f52272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, Object> f52273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f52274k;

    public a() {
        this.f52264a = 0;
        this.f52265b = 0;
        this.f52266c = 0;
        this.f52267d = 0;
        this.f52268e = 0;
        this.f52269f = 0;
        this.f52270g = 0;
    }

    public void a(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.containsKey(c.b("181")) == false) goto L7;
        this.f52264a = ((Integer) r3.get(c.b("181"))).intValue();
    L7:
        if (r3.containsKey(c.b("162")) == false) goto L10;
        this.f52265b = ((Integer) r3.get(c.b("162"))).intValue();
    L10:
        if (r3.containsKey(c.b("182")) == false) goto L13;
        this.f52266c = ((Integer) r3.get(c.b("182"))).intValue();
    L13:
        if (r3.containsKey(c.b("183")) == false) goto L16;
        this.f52267d = ((Integer) r3.get(c.b("183"))).intValue();
    L16:
        if (r3.containsKey(c.b("174")) == false) goto L19;
        this.f52268e = ((Integer) r3.get(c.b("174"))).intValue();
    L19:
        if (r3.containsKey(c.b("184")) == false) goto L22;
        this.f52269f = ((Integer) r3.get(c.b("184"))).intValue();
    L22:
        if (r3.containsKey(c.b("185")) == false) goto L25;
        this.f52270g = ((Integer) r3.get(c.b("185"))).intValue();
    L25:
        if (r3.containsKey(c.b("180")) == false) goto L28;
        this.f52271h = (Map) r3.get(c.b("180"));
    L28:
        if (r3.containsKey(c.b("179")) == false) goto L31;
        this.f52272i = (Map) r3.get(c.b("179"));
    L31:
        if (r3.containsKey(c.b("186")) == false) goto L34;
        this.f52273j = (Map) r3.get(c.b("186"));
    L34:
        if (r3.containsKey(c.b("178")) == false) goto L36;
        int r4 = ((Integer) r3.get(c.b("178"))).intValue();
    L37:
        this.f52274k = r4;
        return;
    L36:
        r4 = 0;
        goto L37
    }

    public int b() {
        return this.f52265b;
    }

    public String c() {
        Map<String, Object> r3 = this.f52271h;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey(c.b("116")) == true) goto L7;
        return "";
    L7:
        return (String) this.f52271h.get(c.b("116"));
    }

    public int d() {
        return this.f52269f;
    }

    public int e() {
        return this.f52274k;
    }

    public int f() {
        Map<String, Object> r3 = this.f52271h;
        if (r3 != null) goto L5;
        return 1;
    L5:
        if (r3.isEmpty() == true) goto L10;
        return 0;
    L10:
        return 1;
    }

    public int g() {
        return this.f52268e;
    }

    public Map<String, Object> h() {
        return this.f52273j;
    }

    public String i() {
        Map<String, Object> r3 = this.f52272i;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey(c.b("114")) == true) goto L7;
        return "";
    L7:
        return (String) this.f52272i.get(c.b("114"));
    }

    public int j() {
        Map<String, Object> r3 = this.f52272i;
        if (r3 != null) goto L5;
        return 0;
    L5:
        if (r3.containsKey(c.b("172")) == true) goto L7;
        return 0;
    L7:
        return ((Integer) this.f52272i.get(c.b("172"))).intValue();
    }

    public int k() {
        return this.f52270g;
    }

    public int a() {
        return this.f52264a;
    }
}
