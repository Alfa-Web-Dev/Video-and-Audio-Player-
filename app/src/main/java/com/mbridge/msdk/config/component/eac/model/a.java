package com.mbridge.msdk.config.component.eac.model;

import com.mbridge.msdk.config.component.common.util.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f52018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52020c;

    public a(Map<String, Object> r3) {
        a(r3);
    }

    public void a(Map<String, Object> r3) {
        if (r3 == null) goto L13;
        Object r4 = r3.get(c.b("135"));
        if (r4 == null) goto L6;
        a(r4);
    L6:
        Object r5 = r3.get(c.b("136"));
        if (r5 == null) goto L9;
        b(String.valueOf(r5));
    L9:
        Object r6 = r3.get(c.b("137"));
        if (r6 == null) goto L14;
        a(String.valueOf(r6));
        return;
    L14:
        return;
    }

    public String b() {
        return this.f52019b;
    }

    public Object c() {
        return this.f52018a;
    }

    public void b(String r3) {
        this.f52019b = r3;
    }

    public void a(Object r3) {
        this.f52018a = r3;
    }

    public String a() {
        return this.f52020c;
    }

    public void a(String r3) {
        this.f52020c = r3;
    }
}
