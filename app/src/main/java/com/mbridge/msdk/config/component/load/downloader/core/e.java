package com.mbridge.msdk.config.component.load.downloader.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class e<T> implements p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f52139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.mbridge.msdk.config.component.load.downloader.b<T> f52140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.mbridge.msdk.config.component.load.downloader.c f52141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.mbridge.msdk.config.component.load.downloader.h f52142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Map<String, String> f52143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    HashMap<String, List<String>> f52144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f52145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f52146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f52147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f52148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f52149k;

    public e(com.mbridge.msdk.config.component.load.downloader.b<T> r3) {
        this.f52141c = com.mbridge.msdk.config.component.load.downloader.c.f52100b;
        this.f52140b = r3;
    }

    public e<T> a(long r3) {
        this.f52139a = r3;
        return this;
    }

    public e<T> b(long r3) {
        this.f52145g = r3;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public d<T> build() {
        return d.a(this);
    }

    public p<T> c(long r3) {
        this.f52149k = r3;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public /* bridge */ /* synthetic */ p withHttpRetryCounter(int r3) {
        return a(r3);
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p<T> withTimeout(long r3) {
        this.f52147i = r3;
        return this;
    }

    public e<T> a(int r3) {
        this.f52146h = r3;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p<T> a(com.mbridge.msdk.config.component.load.downloader.h r3) {
        this.f52142d = r3;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p<T> a(com.mbridge.msdk.config.component.load.downloader.c r3) {
        this.f52141c = r3;
        return this;
    }
}
