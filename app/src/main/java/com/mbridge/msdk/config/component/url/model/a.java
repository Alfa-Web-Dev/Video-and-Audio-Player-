package com.mbridge.msdk.config.component.url.model;

import android.content.Context;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f52456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<Object, Object> f52459d;

    public a(Map<String, Object> r3) {
        a(r3);
    }

    public void a(Map<String, Object> r3) {
        if (r3 == null) goto L13;
        Object r4 = r3.get(c.b("160"));
        if (r4 == null) goto L6;
        a(String.valueOf(r4));
    L6:
        Object r5 = r3.get(c.b("151"));
        if (r5 == null) goto L9;
        b(String.valueOf(r5));
    L9:
        Object r6 = r3.get(c.b("109"));
        if ((r6 instanceof Map) == false) goto L14;
        b((Map) r6);
        return;
    L14:
        return;
    }

    public void b(String r3) {
        this.f52458c = r3;
    }

    public String c() {
        return this.f52457b;
    }

    public String d() {
        return this.f52458c;
    }

    public Map<Object, Object> b() {
        return this.f52459d;
    }

    public void b(Map<Object, Object> r3) {
        this.f52459d = r3;
    }

    public Context a() {
        return this.f52456a;
    }

    public void a(Context r3) {
        this.f52456a = r3;
    }

    public void a(String r3) {
        this.f52457b = r3;
    }
}
