package com.vungle.ads.internal.executor;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f80561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f80562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f80563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f80564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f80565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f80566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f80567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f80568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f80569i;

    public d() {
        int r3 = Runtime.getRuntime().availableProcessors();
        TimeUnit r8 = TimeUnit.SECONDS;
        this.f80563c = new j(r3, r3, 5, r8, new LinkedBlockingQueue(), new c("vng_jr"));
        this.f80561a = new j(1, 1, 5, r8, new LinkedBlockingQueue(), new c("vng_io"));
        this.f80569i = new j(1, 1, 10, r8, new LinkedBlockingQueue(), new c("vng_api"));
        this.f80564d = new j(1, 1, 10, r8, new LinkedBlockingQueue(), new c("vng_logger"));
        this.f80562b = new j(1, 1, 10, r8, new LinkedBlockingQueue(), new c("vng_background"));
        this.f80565e = new j(1, 1, 10, r8, new LinkedBlockingQueue(), new c("vng_ua"));
        this.f80566f = new j(4, 4, 1, r8, new PriorityBlockingQueue(), new c("vng_down"));
        this.f80567g = new j(2, 2, 1, r8, new PriorityBlockingQueue(), new c("vng_pre_down"));
        this.f80568h = new j(1, 1, 10, r8, new LinkedBlockingQueue(), new c("vng_ol"));
    }

    public final j a() {
        return this.f80569i;
    }

    public final j b() {
        return this.f80562b;
    }

    public final j c() {
        return this.f80561a;
    }

    public final j d() {
        return this.f80563c;
    }

    public final j e() {
        return this.f80564d;
    }

    public final j f() {
        return this.f80568h;
    }
}
