package com.mbridge.msdk.config.component.info.model;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f52023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f52024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f52025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f52026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f52029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.config.component.info.provider.a f52030i;

    public a(Map<String, Object> r3) {
        this.f52027f = 1;
        this.f52028g = 1;
        this.f52029h = 1;
        a(r3);
        g();
    }

    private void g() {
        com.mbridge.msdk.config.component.info.provider.a r3 = new com.mbridge.msdk.config.component.info.provider.a(this.f52027f, this.f52028g, this.f52029h);
        this.f52030i = r3;
        r3.e();
        this.f52030i.c();
        this.f52030i.d();
    }

    public List<String> a() {
        return this.f52026e;
    }

    public List<String> b() {
        return this.f52025d;
    }

    public Map<String, Object> c() {
        Map<String, Object> r3 = this.f52030i.c();
        Map<String, Object> r4 = this.f52030i.d();
        HashMap r5 = new HashMap();
        r5.putAll(r3);
        r5.putAll(r4);
        return r5;
    }

    public List<String> d() {
        return this.f52023b;
    }

    public List<String> e() {
        return this.f52024c;
    }

    public String f() {
        return this.f52022a;
    }

    public void a(Map<String, Object> r3) {
        if (r3 == null) goto L28;
        Object r4 = r3.get(c.b("138"));
        if (r4 == null) goto L6;
        this.f52022a = String.valueOf(r4);
    L6:
        Object r5 = r3.get(c.b("199"));
        if ((r4 instanceof List) == false) goto L9;
        this.f52023b = (List) r5;
    L9:
        Object r6 = r3.get(c.b("140"));
        if ((r6 instanceof List) == false) goto L12;
        this.f52024c = (List) r6;
    L12:
        Object r7 = r3.get(c.b("196"));
        if ((r7 instanceof List) == false) goto L15;
        this.f52025d = (List) r7;
    L15:
        Object r8 = r3.get(c.b("197"));
        if ((r8 instanceof List) == false) goto L18;
        this.f52026e = (List) r8;
    L18:
        Object r9 = r3.get(c.b("139"));
        if (r9 == null) goto L21;
        this.f52027f = Integer.parseInt(String.valueOf(r9));
    L21:
        Object r10 = r3.get(c.b("194"));
        if (r10 == null) goto L24;
        this.f52028g = Integer.parseInt(String.valueOf(r10));
    L24:
        Object r11 = r3.get(c.b("195"));
        if (r11 == null) goto L29;
        this.f52029h = Integer.parseInt(String.valueOf(r11));
        return;
    L29:
        return;
    }

    public Object b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return a(r3);
    }

    private String a(String r3) {
        return this.f52030i.a(r3);
    }
}
