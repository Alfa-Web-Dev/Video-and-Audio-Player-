package com.mbridge.msdk.config.component.load.model;

import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f52257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52261f;

    public a(Map<String, Object> r3) {
        this.f52257b = 1.0f;
        this.f52259d = 30;
        this.f52260e = 0;
        a(r3);
    }

    public void a(Map<String, Object> r4) {
        if (r4 == null) goto L30;
        Object r3 = r4.get(c.b("116"));
        if (r3 == null) goto L6;
        this.f52256a = String.valueOf(r3);
    L6:
        Object r5 = r4.get(c.b("191"));
        if (r5 == null) goto L14;
        float r6 = Float.parseFloat(String.valueOf(r5));
        if (r6 > 0.0f) goto L11;
    L12:
        r6 = 1.0f;
    L13:
        this.f52257b = r6;
        goto L14
    L11:
        if (r6 <= 1.0f) goto L13;
    L14:
        Object r7 = r4.get(c.b(StatisticData.ERROR_CODE_NOT_FOUND));
        if (r7 == null) goto L17;
        this.f52258c = String.valueOf(r7);
    L17:
        Object r8 = r4.get(c.b("162"));
        if (r8 == null) goto L23;
        int r9 = Integer.parseInt(String.valueOf(r8));
        if (r9 != 0) goto L22;
        r9 = 30;
    L22:
        this.f52259d = r9;
    L23:
        Object r10 = r4.get(c.b("174"));
        if (r10 == null) goto L26;
        this.f52260e = Integer.parseInt(String.valueOf(r10));
    L26:
        Object r11 = r4.get(c.b("192"));
        if (r11 == null) goto L31;
        this.f52261f = Integer.parseInt(String.valueOf(r11));
        return;
    L31:
        return;
    }

    public float b() {
        return this.f52257b;
    }

    public int c() {
        return this.f52261f;
    }

    public String d() {
        return this.f52256a;
    }

    public int e() {
        return this.f52260e;
    }

    public int f() {
        return this.f52259d * 1000;
    }

    public String a() {
        return this.f52258c;
    }
}
