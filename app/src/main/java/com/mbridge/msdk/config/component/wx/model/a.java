package com.mbridge.msdk.config.component.wx.model;

import android.content.Context;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f52508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f52511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f52512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f52513f;

    public a(Map<String, Object> r3) {
        a(r3);
    }

    public void a(Map<String, Object> r3) {
        if (r3 == null) goto L19;
        Object r4 = r3.get(c.b("145"));
        if (r4 == null) goto L6;
        e(String.valueOf(r4));
    L6:
        Object r5 = r3.get(c.b("147"));
        if (r5 == null) goto L9;
        c(String.valueOf(r5));
    L9:
        Object r6 = r3.get(c.b("148"));
        if (r6 == null) goto L12;
        d(String.valueOf(r6));
    L12:
        Object r7 = r3.get(c.b("193"));
        if (r7 == null) goto L15;
        a(String.valueOf(r7));
    L15:
        Object r8 = r3.get(c.b("146"));
        if (r8 == null) goto L20;
        b(String.valueOf(r8));
        return;
    L20:
        return;
    }

    public Context b() {
        return this.f52508a;
    }

    public String c() {
        return this.f52510c;
    }

    public String d() {
        return this.f52511d;
    }

    public String e() {
        return this.f52509b;
    }

    public void b(String r3) {
        this.f52513f = r3;
    }

    public void c(String r3) {
        this.f52510c = r3;
    }

    public void d(String r3) {
        this.f52511d = r3;
    }

    public void e(String r3) {
        this.f52509b = r3;
    }

    public void a(Context r3) {
        this.f52508a = r3;
    }

    public String a() {
        return this.f52512e;
    }

    public void a(String r3) {
        this.f52512e = r3;
    }
}
