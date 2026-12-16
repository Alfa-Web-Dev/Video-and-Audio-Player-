package com.mbridge.msdk.config.component.common.network.connect.socket;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.config.component.nori.model.a f51950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.result.a f51951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.a f51952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.retry.a f51953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f51954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.config.component.nori.monitor.a f51955f;

    public a(com.mbridge.msdk.config.component.nori.model.a r3, com.mbridge.msdk.config.component.common.network.result.a r4, com.mbridge.msdk.config.component.common.network.a r5) {
        this.f51950a = r3;
        this.f51951b = r4;
        this.f51952c = r5;
        this.f51955f = r4.b();
    }

    public com.mbridge.msdk.config.component.common.network.result.a a(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L5;
        b r3 = new b(this.f51950a, this.f51951b, this.f51952c);
        this.f51954e = r3;
        r3.c(r5);
        this.f51954e.a(this.f51953d);
        c.a().a(this.f51954e, this.f51955f);
        return this.f51951b;
    L5:
        return a(1008, 1008, "URL cannot be empty");
    }

    public void a() {
        b r3 = this.f51954e;
        if (r3 == null) goto L6;
        r3.a();
        return;
    }

    public void a(com.mbridge.msdk.config.component.common.network.retry.a r3) {
        this.f51953d = r3;
    }

    private com.mbridge.msdk.config.component.common.network.result.a a(int r3, int r4, String r5) {
        this.f51951b.a(r5);
        this.f51951b.c(r3);
        this.f51951b.a(r4);
        this.f51951b.b(2);
        return this.f51951b;
    }
}
