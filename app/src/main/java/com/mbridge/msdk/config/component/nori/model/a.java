package com.mbridge.msdk.config.component.nori.model;

import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f52327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f52328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, String> f52330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Object> f52331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Object> f52334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f52335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f52336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f52337k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f52338l;

    public a(Map<String, Object> r3) {
        this.f52329c = "HTTP";
        this.f52332f = 3;
        this.f52333g = 10;
        this.f52335i = "GET";
        this.f52336j = 15;
        this.f52337k = 9377;
        a(r3);
    }

    public void a(Map<String, Object> r4) {
        if (r4 == null) goto L68;
        Object r3 = r4.get(c.b("165"));     // Catch: Exception -> L7
        if ((r3 instanceof List) == false) goto L10;
        b((List) r3);     // Catch: Exception -> L7
    L12:
        Object r5 = r4.get(c.b("151"));     // Catch: Exception -> L7
        if (r5 == null) goto L15;
        c(String.valueOf(r5));     // Catch: Exception -> L7
    L15:
        Object r6 = r4.get(c.b("170"));     // Catch: Exception -> L7
        if (r6 == null) goto L18;
        a(String.valueOf(r6));     // Catch: Exception -> L7
    L18:
        Object r7 = r4.get(c.b("168"));     // Catch: Exception -> L7
        if ((r7 instanceof Map) == false) goto L21;
        b((Map) r7);     // Catch: Exception -> L7
    L21:
        Object r8 = r4.get(c.b("172"));     // Catch: Exception -> L7
        if (r8 == null) goto L24;
        c(Integer.parseInt(String.valueOf(r8)));     // Catch: Exception -> L7
    L24:
        Object r9 = r4.get(c.b("171"));     // Catch: Exception -> L7
        if ((r9 instanceof Map) == false) goto L27;
        d((Map) r9);     // Catch: Exception -> L7
    L27:
        Object r10 = r4.get(c.b("174"));     // Catch: Exception -> L7
        if (r10 != null) goto L64;
    L33:
        Object r11 = r4.get(c.b("175"));     // Catch: Exception -> L7
        if (r11 != null) goto L62;
    L39:
        Object r12 = r4.get(c.b("162"));     // Catch: Exception -> L7
        if (r12 != null) goto L60;
    L45:
        Object r13 = r4.get(c.b("169"));     // Catch: Exception -> L7
        if ((r13 instanceof Map) == false) goto L48;
        c((Map) r13);     // Catch: Exception -> L7
    L48:
        Object r14 = r4.get(c.b("173"));     // Catch: Exception -> L7
        if ((r14 instanceof List) == false) goto L52;
        a((List) r14);     // Catch: Exception -> L7
    L54:
        Object r15 = r4.get(c.b("request_type"));     // Catch: Exception -> L7
        if (r15 == null) goto L69;
        b(String.valueOf(r15));     // Catch: Exception -> L7
        return;
    L69:
        return;
    L52:
        if ((r14 instanceof String) == false) goto L54;
        ArrayList r16 = new ArrayList();     // Catch: Exception -> L7
        r16.add(r14.toString());     // Catch: Exception -> L7
        a(r16);     // Catch: Exception -> L7
        goto L54
    L60:
        a(Long.parseLong(String.valueOf(r12)));     // Catch: Exception -> L43
    L43:
        e = move-exception;
        q0.b("NetworkRequestModel", e.getMessage());     // Catch: Exception -> L7
        goto L45
    L62:
        b(Integer.parseInt(String.valueOf(r11)));     // Catch: Exception -> L37
    L37:
        e = move-exception;
        q0.b("NetworkRequestModel", e.getMessage());     // Catch: Exception -> L7
        goto L39
    L64:
        a(Integer.parseInt(String.valueOf(r10)));     // Catch: Exception -> L31
    L31:
        e = move-exception;
        q0.b("NetworkRequestModel", e.getMessage());     // Catch: Exception -> L7
        goto L33
    L10:
        if ((r3 instanceof String) == false) goto L12;
        ArrayList r17 = new ArrayList();     // Catch: Exception -> L7
        r17.add(r3.toString());     // Catch: Exception -> L7
        b(r17);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        q0.b("NetworkRequestModel", e.getMessage(), e);
        return;
    }

    public void b(List<String> r3) {
        this.f52328b = r3;
    }

    public void c(String r3) {
        this.f52329c = r3;
    }

    public Map<String, String> d() {
        return this.f52330d;
    }

    public String e() {
        return this.f52335i;
    }

    public String f() {
        return this.f52338l;
    }

    public int g() {
        return this.f52332f;
    }

    public int h() {
        return this.f52333g;
    }

    public String i() {
        return this.f52329c;
    }

    public int j() {
        return this.f52337k;
    }

    public long k() {
        return this.f52336j;
    }

    public List<String> l() {
        return this.f52328b;
    }

    public Map<String, Object> b() {
        return this.f52331e;
    }

    public void c(Map<String, Object> r3) {
        this.f52331e = r3;
    }

    public void d(Map<String, String> r3) {
        this.f52330d = r3;
    }

    public void b(Map<String, Object> r3) {
        this.f52334h = r3;
    }

    public void c(int r3) {
        this.f52337k = r3;
    }

    public void b(int r3) {
        this.f52333g = r3;
    }

    public List<String> c() {
        return this.f52327a;
    }

    public void b(String r3) {
        this.f52338l = r3;
    }

    public void a(int r3) {
        this.f52332f = r3;
    }

    public Map<String, Object> a() {
        return this.f52334h;
    }

    public void a(String r3) {
        this.f52335i = r3;
    }

    public void a(long r3) {
        this.f52336j = r3;
    }

    public void a(List<String> r3) {
        this.f52327a = r3;
    }
}
