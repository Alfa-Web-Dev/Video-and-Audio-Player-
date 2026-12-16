package com.mbridge.msdk.config.component.inner.model;

import android.content.Context;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f52071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f52072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f52073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f52074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f52075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Map<String, Object> f52076f;

    public a(Map<String, Object> r3) {
        a(r3);
    }

    public void a(Map<String, Object> r3) {
        if (r3 == null) goto L18;
        Object r4 = r3.get(c.b("117"));
        if (r4 == null) goto L6;
        d(String.valueOf(r4));
    L6:
        Object r5 = r3.get(c.b("116"));
        if (r5 == null) goto L9;
        b(String.valueOf(r5));
    L9:
        Object r6 = r3.get(c.b("159"));
        if ((r6 instanceof Map) == false) goto L14;
        Map<String, Object> r7 = (Map) r6;
        b(r7);
        if (r7.isEmpty() == true) goto L14;
        c(String.valueOf(r7.get(c.b("160"))));
    L14:
        Object r8 = r3.get(c.b(StatisticData.ERROR_CODE_NOT_FOUND));
        if (r8 == null) goto L19;
        a(String.valueOf(r8));
        return;
    L19:
        return;
    }

    public void b(String r3) {
        this.f52073c = r3;
    }

    public void c(String r3) {
        this.f52074d = r3;
    }

    public void d(String r3) {
        this.f52072b = r3;
    }

    public String e() {
        return this.f52074d;
    }

    public String f() {
        return this.f52072b;
    }

    public Map<String, Object> b() {
        return this.f52076f;
    }

    public String c() {
        return this.f52075e;
    }

    public String d() {
        return this.f52073c;
    }

    public void b(Map<String, Object> r3) {
        this.f52076f = r3;
    }

    public Context a() {
        return this.f52071a;
    }

    public void a(Context r3) {
        this.f52071a = r3;
    }

    public void a(String r3) {
        this.f52075e = r3;
    }
}
